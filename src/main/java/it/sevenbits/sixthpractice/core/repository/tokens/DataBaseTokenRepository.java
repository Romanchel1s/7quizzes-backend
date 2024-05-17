package it.sevenbits.sixthpractice.core.repository.tokens;
import org.springframework.jdbc.core.JdbcOperations;



public class DataBaseTokenRepository implements TokenRepository {
    private final JdbcOperations jdbcOperations;

    public DataBaseTokenRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }
    @Override
    public String getCurrentRefreshToken(String email) {
        String sql = "SELECT refresh_token " +
                "FROM refresh_tokens " +
                "WHERE email = ?";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String refreshToken = resultSet.getString("refresh_token");

            return refreshToken;
        }, email);
    }

    @Override
    public String createRefreshToken(String email, String refreshToken) {
        String sql = "INSERT INTO refresh_tokens (email, refresh_token) VALUES (?, ?)";
        jdbcOperations.update(sql, email, refreshToken);
        return refreshToken;
    }

    @Override
    public String updateRefreshToken(String email, String refreshToken) {
        String sql = "UPDATE refresh_tokens SET refresh_token = ? WHERE email = ?";
        jdbcOperations.update(sql, refreshToken, email);
        return refreshToken;
    }
}
