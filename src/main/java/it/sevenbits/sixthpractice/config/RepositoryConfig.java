package it.sevenbits.sixthpractice.config;

import it.sevenbits.sixthpractice.core.repository.games.DataBaseGameRepository;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.DataBasePlayerRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.DataBaseRoomRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
import it.sevenbits.sixthpractice.core.repository.questions.DataBaseQuestionRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.repository.rules.IRulesRepository;
import it.sevenbits.sixthpractice.core.repository.rules.RulesRepository;
import it.sevenbits.sixthpractice.core.repository.tokens.DataBaseTokenRepository;
import it.sevenbits.sixthpractice.core.repository.tokens.TokenRepository;
import it.sevenbits.sixthpractice.core.repository.users.DataBaseUserRepository;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcOperations;

/**
 * Configuration class for defining repository beans.
 * This class defines beans for repositories used in the application.
 */
@Configuration
public class RepositoryConfig {
    /**
     * Defines a bean for the QuestionRepository.
     * @param jdbcOperations The JDBC operations object.
     * @return An instance of SimpleQuestionRepository as the QuestionRepository bean.
     */
    @Bean
    public QuestionRepository questionRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBaseQuestionRepository(jdbcOperations);
    }
    /**
     * Defines a bean for the GameRoomRepository.
     * @param jdbcOperations The JDBC operations object.
     * @return An instance of SimpleGameRoomRepository as the GameRoomRepository bean.
     */

    @Bean
    public RoomRepository roomRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBaseRoomRepository(jdbcOperations);
    }
    /**
     * Creates a `PlayerRepository` bean with the specified `JdbcOperations` instance.
     * @param jdbcOperations the `JdbcOperations` instance to use for database interactions
     * @return a `PlayerRepository` bean
     */
    @Bean
    public PlayerRepository playerRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBasePlayerRepository(jdbcOperations);
    }
    /**
     * Creates a `GameRepository` bean with the specified `JdbcOperations` instance.
     * @param jdbcOperations the `JdbcOperations` instance to use for database interactions
     * @return a `GameRepository` bean
     */
    @Bean
    public GameRepository gameRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBaseGameRepository(jdbcOperations);
    }
    /**
     * The method creates instance of users repository
     * @param jdbcOperations the `JdbcOperations` instance to use for database interactions
     * @return instance of the books repository
     */
    @Bean
    public UserRepository userRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBaseUserRepository(jdbcOperations);
    }

    /**
     * Defines the RulesRepository bean using the provided JdbcOperations.
     *
     * @param jdbcOperations the JdbcOperations bean qualified as "quizzJdbcOperations"
     * @return the IRulesRepository implementation
     */
    @Bean
    public IRulesRepository rulesRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new RulesRepository(jdbcOperations);
    }
    /**
     * Defines the TokenRepository bean using the provided JdbcOperations.
     *
     * @param jdbcOperations the JdbcOperations bean qualified as "quizzJdbcOperations"
     * @return the TokenRepository implementation
     */
    @Bean
    public TokenRepository tokenRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBaseTokenRepository(jdbcOperations);
    }

}
