package it.sevenbits.sixthpractice.config;

import it.sevenbits.sixthpractice.core.repository.games.GameRoomRepository;
import it.sevenbits.sixthpractice.core.repository.games.SimpleGameRoomRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.repository.questions.SimpleQuestionRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
    public QuestionRepository questionRepository() {
        return new SimpleQuestionRepository();
    }
    /**
     * Defines a bean for the GameRoomRepository.
     *
     * @return An instance of SimpleGameRoomRepository as the GameRoomRepository bean.
     */

    @Bean
    public GameRoomRepository gameRoomRepository() {
        return new SimpleGameRoomRepository();
    }
}
