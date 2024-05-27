package it.sevenbits.sixthpractice.core.repository.users;


import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.web.controller.model.GetUserResponse;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementation of UserRepository using a database.
 */
public class DataBaseUserRepository implements UserRepository {
    private final JdbcOperations jdbcOperations;

    /**
     * Constructs a new DataBaseUserRepository with the provided JdbcOperations.
     *
     * @param jdbcOperations The JdbcOperations to perform database operations.
     */
    public DataBaseUserRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public User findByUserEmail(final String email) {
        Map<String, Object> rawUser;

        try {
            rawUser = jdbcOperations.queryForMap(
                    "SELECT email, password FROM users u" +
                            " WHERE u.enabled = true AND u.email = ?",
                    email
            );
        } catch (IncorrectResultSizeDataAccessException e) {
            return null;
        }

        List<String> roles = new ArrayList<>();
        jdbcOperations.query(
                "SELECT email, role FROM user_roles" +
                        " WHERE email = ?",
                resultSet -> {
                    String role = resultSet.getString("role");
                    roles.add(role);
                },
                email
        );

        String password = String.valueOf(rawUser.get("password"));
        return new User(email, password, roles);
    }

    @Override
    public List<GetUserResponse> findAll() {

        String sql = "SELECT u.player_id AS playerId, " +
                "u.username AS name, " +
                "ARRAY_AGG(ur.role) AS roles " +
                "FROM users u " +
                "JOIN user_roles ur ON u.email = ur.email " +
                "GROUP BY u.player_id, u.username;";

        List<GetUserResponse> result = jdbcOperations.query(
                sql,
                (resultSet, i) -> {
                    String playerId = resultSet.getString("playerId");
                    String name = resultSet.getString("name");
                    String[] roles = (String[]) resultSet.getArray("roles").getArray();
                    List<String> rolesList = new ArrayList<>();
                    for (int j = 0; j < roles.length; j++) {
                        rolesList.add(roles[j]);
                    }
                    return new GetUserResponse(playerId, name, rolesList);
                });

        return result;
    }

    @Override
    public User addUser(final String username, final String hashPassword,
                        final List<String> roles, final String email) {
        String playerId = UUID.randomUUID().toString();

        int playerRows = jdbcOperations.update(
                "INSERT INTO player (player_id, room_id, is_owner, score, question_id, question_number) VALUES (?, ?, ?, ?, ?, ?);",
                playerId, null, false, 0, null, 1
        );

        int rows = jdbcOperations.update(
                "INSERT INTO users (player_id, username, password, email, enabled) values (?, ?, ?, ?, ?);",
                playerId, username, hashPassword, email, true
        );

        for (String role : roles) {
            jdbcOperations.update(
                    "INSERT INTO user_roles (email, role) values (?, ?);",
                    email, role
            );
        }
        return findByUserEmail(username);

    }

    @Override
    public GetUserResponse getUserInfoByEmail(final String email) {
        String sql = "SELECT u.player_id AS playerId, " +
                "u.username AS name, " +
                "ARRAY_AGG(ur.role) AS roles " +
                "FROM users u " +
                "JOIN user_roles ur ON u.email = ur.email " +
                "WHERE u.email = ?" +
                "GROUP BY u.player_id, u.username;";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String playerId = resultSet.getString("playerId");
            String name = resultSet.getString("name");
            String[] roles = (String[]) resultSet.getArray("roles").getArray();
            List<String> rolesList = new ArrayList<>();
            for (int j = 0; j < roles.length; j++) {
                rolesList.add(roles[j]);
            }
            return new GetUserResponse(playerId, name, rolesList);
        }, email);
    }

    @Override
    public GetUserResponse getUserInfoById(final String id) {
        String sql = "SELECT u.player_id AS playerId, " +
                "u.username AS name, " +
                "ARRAY_AGG(ur.role) AS roles " +
                "FROM users u " +
                "JOIN user_roles ur ON u.email = ur.email " +
                "WHERE u.player_id = ?" +
                "GROUP BY u.player_id, u.username;";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String playerId = resultSet.getString("playerId");
            String name = resultSet.getString("name");
            String[] roles = (String[]) resultSet.getArray("roles").getArray();
            List<String> rolesList = new ArrayList<>();
            for (int j = 0; j < roles.length; j++) {
                rolesList.add(roles[j]);
            }
            return new GetUserResponse(playerId, name, rolesList);
        }, id);
    }
}
