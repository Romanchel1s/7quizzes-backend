package it.sevenbits.sixthpractice.core.repository.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.players.PlayerScore;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/**
 * DataBaseGameRepository is an implementation of the GameRepository interface that uses
 * JdbcOperations to interact with a database.
 */
public class DataBaseGameRepository implements GameRepository {
    private final JdbcOperations jdbcOperations;
    private static final int NUMBER_OF_QUESTIONS = 4;
    private static final int QUESTION_NUMBER = 0;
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
    public void createGame(final String roomId, final String questionId) {
        String status = "READY_TO_START";
        int rows = jdbcOperations.update(
                "INSERT INTO game (status, roomid, questionid, questionnumber, questioncount) " +
                        "VALUES (?, ?, ?, ?, ?)",
                status, roomId, questionId, QUESTION_NUMBER, NUMBER_OF_QUESTIONS
        );
    }

    @Override
    public GameStatus getGameStatus(final String roomId) {
        String sql = "SELECT g.status, g.questionid, g.questionnumber, g.questioncount, " +
                "array_agg(p.playerid) as playerid, array_agg(p.score) AS playerscore " +
        "FROM game g JOIN player p on g.roomid = p.roomid " +
        "WHERE g.roomid = ? " +
        "GROUP BY g.roomid";

        try {
            return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
                String status = resultSet.getString("status");
                String questionId = resultSet.getString("questionid");
                int questionNumber = resultSet.getInt("questionnumber");
                int questionCount = resultSet.getInt("questioncount");

                // Проверяем массивы перед их использованием
                Array players = resultSet.getArray("playerid");
                Array scores = resultSet.getArray("playerscore");

                if (players == null || scores == null) {
                    return null; // Если данные отсутствуют, возвращаем null
                }

                String[] playerIds = (String[]) players.getArray();
                Integer[] playerScoresWrapper = (Integer[]) scores.getArray();

                // Преобразуем Integer[] в int[]
                int[] playerScores = Arrays.stream(playerScoresWrapper)
                        .mapToInt(Integer::intValue) // Распаковка Integer в int
                        .toArray();

                List<PlayerScore> playersList = new ArrayList<>();
                for (int j = 0; j < playerIds.length; j++) {
                    PlayerScore ps = new PlayerScore(playerIds[j], playerScores[j]);
                    playersList.add(ps);
                }

                return new GameStatus(status, questionId, questionNumber, questionCount, playersList);
            }, roomId);
        } catch (EmptyResultDataAccessException e) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при получении статуса игры", e);
        }
    }

    @Override
    public void changeGameStatus(final String roomId, final String status) {
        String sql = "UPDATE game SET status = ? WHERE roomid = ?";

        int rowsUpdated = jdbcOperations.update(sql, status, roomId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }

    @Override
    public void changeGameQuestion(final String roomId, final String questionId) {
        String sql = "UPDATE game SET questionid = ? WHERE roomid = ?";

        int rowsUpdated = jdbcOperations.update(sql, questionId, roomId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }

    @Override
    public String getCurrentQuestionId(final String roomId) {
        String sql = "SELECT questionid FROM game WHERE roomid = ?";
        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String questionId = resultSet.getString("questionid");
            return questionId;
        }, roomId);
    }

    @Override
    public IncorrectAnswerQuestionResponse incorrectAnswerQuestion(final String roomId) {
        String sql = "SELECT g.questionid, p.score FROM game g JOIN player p ON g.roomid = p.roomid WHERE g.roomid = ?";
        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String questionId = resultSet.getString("questionid");
            int score = resultSet.getInt("score");
            return new IncorrectAnswerQuestionResponse(questionId, score);
        }, roomId);
    }

    @Override
    public void updateQuestionNumber(final String roomId) {
        String sql = "UPDATE game SET questionnumber = questionnumber + 1 WHERE roomid = ?";

        int rowsUpdated = jdbcOperations.update(sql, roomId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }
}
