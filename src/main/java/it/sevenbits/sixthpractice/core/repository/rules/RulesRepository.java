package it.sevenbits.sixthpractice.core.repository.rules;

import it.sevenbits.sixthpractice.core.model.rules.GetRules;
import org.springframework.jdbc.core.JdbcOperations;

/**
 * Implementation of IRulesRepository providing access to rules data via JDBC.
 */
public class RulesRepository implements IRulesRepository {
    private final JdbcOperations jdbcOperations;

    /**
     * Constructs a new RulesRepository with the specified JdbcOperations.
     *
     * @param jdbcOperations The JdbcOperations for database access.
     */
    public RulesRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public GetRules getRules() {
        String sql = "SELECT rules FROM rules LIMIT 1;";
        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String rules = resultSet.getString("rules");
            return new GetRules(rules);
        });
    }
}
