package it.sevenbits.sixthpractice.core.repository.players;

import it.sevenbits.sixthpractice.core.model.players.PlayerRoomInfo;
import org.springframework.jdbc.core.JdbcOperations;
/**
 * DataBasePlayerRepository is an implementation of the PlayerRepository interface
 * that uses JdbcOperations to interact with a database for player-related operations.
 */
public class DataBasePlayerRepository implements PlayerRepository {
    private final JdbcOperations jdbcOperations;
    /**
     * Constructs a DataBasePlayerRepository with the specified JdbcOperations instance.
     * @param jdbcOperations the JdbcOperations instance for database interactions
     *                       This parameter is required for performing operations on player data.
     */
    public DataBasePlayerRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }
    @Override
    public void updatePlayerScore(final String playerId, final int score) {
        String sql = "UPDATE player SET score = ? WHERE player_id = ?";

        int rowsUpdated = jdbcOperations.update(sql, score, playerId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Player with playerId " + playerId + " not found.");
        }
    }
    @Override
    public int getPlayerScore(final String playerId) {
        String sql = "SELECT score FROM player WHERE player_id = ?";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            return resultSet.getInt("score");
        }, playerId);
    }

    @Override
    public int getPlayerQuestionNumber(final String playerId) {
        String sql = "SELECT question_number FROM player WHERE player_id = ?";
        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            return resultSet.getInt("question_number");
        }, playerId);
    }

    @Override
    public void updatePlayerQuestionNumber(final String playerId, final int questionNumber) {
        String sql = "UPDATE player SET question_number = ? WHERE player_id = ?";
        int row = jdbcOperations.update(sql, questionNumber, playerId);
        if (row == 0) {
            throw new IllegalArgumentException("Player with playerId " + playerId + " not found.");
        }
    }
    @Override
    public PlayerRoomInfo getPlayerRoomInfo(final String playerId) {
        String sql = "SELECT room_id, is_owner FROM player WHERE player_id = ?";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String roomId = resultSet.getString("room_id");
            boolean isOwner = resultSet.getBoolean("is_owner");
            return new PlayerRoomInfo(roomId, isOwner);
        }, playerId);
    }
}
