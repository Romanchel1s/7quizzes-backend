package it.sevenbits.sixthpractice.config;

import it.sevenbits.sixthpractice.core.repository.games.DataBaseGameRepository;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.DataBasePlayerRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.DataBaseRoomRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
import it.sevenbits.sixthpractice.core.repository.questions.DataBaseQuestionRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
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
     *
     * @return An instance of SimpleQuestionRepository as the QuestionRepository bean.
     */
    @Bean
    public QuestionRepository questionRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBaseQuestionRepository(jdbcOperations);
    }
    /**
     * Defines a bean for the GameRoomRepository.
     *
     * @return An instance of SimpleGameRoomRepository as the GameRoomRepository bean.
     */

    @Bean
    public RoomRepository roomRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBaseRoomRepository(jdbcOperations);
    }
    @Bean
    public PlayerRepository playerRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBasePlayerRepository(jdbcOperations);
    }
    @Bean
    public GameRepository gameRepository(@Qualifier("quizzJdbcOperations") final JdbcOperations jdbcOperations) {
        return new DataBaseGameRepository(jdbcOperations);
    }
}
