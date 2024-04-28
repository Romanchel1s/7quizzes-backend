package it.sevenbits.sixthpractice.core.repository.players;

import org.springframework.jdbc.core.JdbcOperations;

public class DataBasePlayerRepository implements PlayerRepository {
    private final JdbcOperations jdbcOperations;

    public DataBasePlayerRepository(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }
    @Override
    public void updatePlayerScore(String playerId, int score) {
        String sql = "UPDATE player SET score = ? WHERE playerid = ?";

        int rowsUpdated = jdbcOperations.update(sql, score, playerId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Player with playerId " + playerId + " not found.");
        }
    }
    @Override
    public int getPlayerScore(String playerId) {
        String sql = "SELECT score FROM player WHERE playerid = ?";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            return resultSet.getInt("score");
        }, playerId);
    }
}
