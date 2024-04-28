package it.sevenbits.sixthpractice.core.repository.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.players.PlayerScore;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataBaseGameRepository implements GameRepository {
    private final JdbcOperations jdbcOperations;
    public DataBaseGameRepository(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }
    @Override
    public void createGame(String roomId, String questionId) {
        String status = "READY_TO_START";
        int questionNumber = 0;
        int questionCount = 4;
        int rows = jdbcOperations.update(
                "INSERT INTO game (status, roomid, questionid, questionnumber, questioncount) " +
                        "VALUES (?, ?, ?, ?, ?)",
                status, roomId, questionId, questionNumber, questionCount
        );
    }

    @Override
    public GameStatus getGameStatus(String roomId) {
        String sql = "SELECT g.status, g.questionid, g.questionnumber, g.questioncount, array_agg(p.playerid) as playerid, array_agg(p.score) AS playerscore " +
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
            // Если данных нет, обрабатываем исключение и возвращаем null или значение по умолчанию
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        } catch (Exception e) {
            // Обработка других исключений
            throw new RuntimeException("Ошибка при получении статуса игры", e);
        }
    }

    @Override
    public void changeGameStatus(String roomId, String status) {
        String sql = "UPDATE game SET status = ? WHERE roomid = ?";

        int rowsUpdated = jdbcOperations.update(sql, status, roomId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }

    @Override
    public void updateQuestionNumber(String roomId) {
        String sql = "UPDATE game SET questionnumber = questionnumber + 1 WHERE roomid = ?";

        int rowsUpdated = jdbcOperations.update(sql, roomId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Game with roomId " + roomId + " not found.");
        }
    }
}
