package it.sevenbits.sixthpractice.core.repository.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.players.PlayerScore;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;

import java.sql.Array;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
/**
 * DataBaseGameRepository is an implementation of the GameRepository interface that uses
 * JdbcOperations to interact with a database.
 */
public class DataBaseGameRepository implements GameRepository {
    private final JdbcOperations jdbcOperations;
    private static final int NUMBER_OF_QUESTIONS = 4;
    private static final int QUESTION_NUMBER = 1;
    private static final int TIME_LIMIT = 30 * NUMBER_OF_QUESTIONS;

    /**
     * Enum that contains all possible statuses of a game.
     */
    private enum GameStatuses {
        READY_TO_START,
        IN_PROGRESS,
        FINISHED
    }
    /**
     * Constructs a DataBaseGameRepository with a specific JdbcOperations instance.
     *
     * This constructor initializes the repository with a given JdbcOperations object,
     * which is used for database operations such as querying and updating game data.
     *
     * @param jdbcOperations the JdbcOperations instance to use for database interactions
     *                       This parameter is required to perform database operations
     *                       such as executing SQL queries and updates.
     */
    public DataBaseGameRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }
    @Override
    public void createGame(final String roomId) {
        String status = GameStatuses.READY_TO_START.toString();
        int rows = jdbcOperations.update(
                "INSERT INTO game (status, room_id, question_id, question_number, question_count, start_date_time) " +
                        "VALUES (?, ?, ?, ?, ?, ?)",
                status, roomId, 0, QUESTION_NUMBER, NUMBER_OF_QUESTIONS, null
        );
    }

    @Override
    public GameStatus getGameStatus(final String roomId) {
        String sql = "SELECT g.status, g.question_id, g.question_number, g.question_count, g.start_date_time, " +
                "array_agg(p.player_id) as player_id, array_agg(p.score) AS player_score " +
        "FROM game g JOIN player p on g.room_id = p.room_id " +
        "WHERE g.room_id = ? " +
        "GROUP BY g.room_id";
        Instant now = Instant.now();
        try {
            return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
                String status = resultSet.getString("status");
                String questionId = resultSet.getString("question_id");
                int questionNumber = resultSet.getInt("question_number");
                int questionCount = resultSet.getInt("question_count");
                String startDate = resultSet.getString("start_date_time");

                Array players = resultSet.getArray("player_id");
                Array scores = resultSet.getArray("player_score");

                if (players == null || scores == null) {
                    return null;
                }

                String[] playerIds = (String[]) players.getArray();
                Integer[] playerScoresWrapper = (Integer[]) scores.getArray();


                int[] playerScores = Arrays.stream(playerScoresWrapper)
                        .mapToInt(Integer::intValue)
                        .toArray();

                List<PlayerScore> playersList = new ArrayList<>();
                for (int j = 0; j < playerIds.length; j++) {
                    String userSql = "SELECT username FROM users WHERE player_id = ?";
                    String username = jdbcOperations.queryForObject(userSql, String.class, playerIds[j]);
                    PlayerScore ps = new PlayerScore(playerIds[j], username, playerScores[j]);
                    playersList.add(ps);
                }


                return new GameStatus(status, questionId, questionNumber, questionCount, playersList, startDate, TIME_LIMIT);
            }, roomId);
        } catch (EmptyResultDataAccessException e) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        } catch (Exception e) {
            throw new RuntimeException("Error getting game status", e);
        }
    }

    @Override
    public void changeGameStatus(final String roomId, final String status) {
        String sql = "UPDATE game SET status = ? WHERE room_id = ?";

        int rowsUpdated = jdbcOperations.update(sql, status, roomId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }

    @Override
    public void changeGameQuestion(final String roomId, final String questionId) {
        String sql = "UPDATE game SET question_id = ? WHERE room_id = ?";

        int rowsUpdated = jdbcOperations.update(sql, questionId, roomId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }

    @Override
    public String getCurrentQuestionId(final String roomId) {
        String sql = "SELECT question_id FROM game WHERE roomid = ?";
        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String questionId = resultSet.getString("questionid");
            return questionId;
        }, roomId);
    }

    @Override
    public IncorrectAnswerQuestionResponse incorrectAnswerQuestion(final String roomId) {
        String sql = "SELECT g.question_id, p.score FROM game g JOIN player p ON g.room_id = p.room_id WHERE g.room_id = ?";
        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String questionId = resultSet.getString("question_id");
            int score = resultSet.getInt("score");
            return new IncorrectAnswerQuestionResponse(questionId, score);
        }, roomId);
    }

    @Override
    public void setCurrentTime(final String roomId) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss+hh:mm");
        String sql = "UPDATE game SET start_date_time = ? WHERE room_id = ?";
        Instant now = Instant.now();
        Date date = Date.from(now);
        jdbcOperations.update(sql, formatter.format(date).toString(), roomId);
    }

    @Override
    public void finishGame(final String roomId) {
        String sql = "UPDATE game SET status = 'FINISHED', question_number = 0 WHERE room_id = ?";
        int row = jdbcOperations.update(sql, roomId);

        if (row == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }

    @Override
    public void startGame(final String roomId) {
        String updatePlayerSql = "UPDATE player SET question_id = NULL, question_number = 0, score = 0 WHERE room_id = ?";
        jdbcOperations.update(updatePlayerSql, roomId);
        changeGameStatus(roomId, "IN_PROGRESS");
        setCurrentTime(roomId);
    }

    @Override
    public void updateQuestionNumber(final String roomId) {
        String selectSql = "SELECT MIN(question_number) FROM player WHERE room_id = ?";

        Integer minQuestionNumber = jdbcOperations.queryForObject(selectSql, new Object[]{roomId}, Integer.class);

        if (minQuestionNumber == null) {
            throw new IllegalArgumentException("No players found in room with roomId " + roomId);
        }

        String updateSql = "UPDATE game SET question_number = ? WHERE room_id = ?";

        int rowsUpdated = jdbcOperations.update(updateSql, minQuestionNumber, roomId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }
}
