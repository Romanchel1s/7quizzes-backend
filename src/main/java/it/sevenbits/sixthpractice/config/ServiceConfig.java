package it.sevenbits.sixthpractice.config;

import it.sevenbits.sixthpractice.core.repository.games.GameRoomRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.service.games.GameService;
import it.sevenbits.sixthpractice.core.service.games.SimpleGameService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * Configuration class for defining service beans.
 * This class defines a bean for the GameService used in the application.
 */
@Configuration
public class ServiceConfig {
    /**
     * Defines a bean for the GameService.
     *
     * @param gameRoomRepository The repository for managing game rooms.
     * @param questionRepository The repository for managing questions.
     * @return An instance of SimpleGameService as the GameService bean.
     */
    @Bean
    public GameService gameService(final GameRoomRepository gameRoomRepository, final QuestionRepository questionRepository) {
        return new SimpleGameService(gameRoomRepository, questionRepository);
    }
}
