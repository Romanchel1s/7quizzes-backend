package it.sevenbits.sixthpractice.core.repository.tokens;
import org.springframework.jdbc.core.JdbcOperations;


/**
 * Implementation of the TokenRepository interface using JDBC for database operations.
 */
public class DataBaseTokenRepository implements TokenRepository {
    private final JdbcOperations jdbcOperations;

    /**
     * Constructs a DataBaseTokenRepository with the specified JdbcOperations.
     *
     * @param jdbcOperations the JdbcOperations to use for database access
     */
    public DataBaseTokenRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }
    @Override
    public String getCurrentRefreshToken(final String email) {
        String sql = "SELECT refresh_token " +
                "FROM refresh_tokens " +
                "WHERE email = ?";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String refreshToken = resultSet.getString("refresh_token");

            return refreshToken;
        }, email);
    }

    @Override
    public String createRefreshToken(final String email, final String refreshToken) {
        String sql = "INSERT INTO refresh_tokens (email, refresh_token) VALUES (?, ?)";
        jdbcOperations.update(sql, email, refreshToken);
        return refreshToken;
    }

    @Override
    public String updateRefreshToken(final String email, final String refreshToken) {
        String sql = "UPDATE refresh_tokens SET refresh_token = ? WHERE email = ?";
        jdbcOperations.update(sql, refreshToken, email);
        return refreshToken;
    }
}
