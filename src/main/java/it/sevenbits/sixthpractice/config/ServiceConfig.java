package it.sevenbits.sixthpractice.config;

import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.service.games.GameService;
import it.sevenbits.sixthpractice.core.service.games.SimpleGameService;
import it.sevenbits.sixthpractice.core.service.games.TimeGameService;
import it.sevenbits.sixthpractice.core.service.rooms.RoomService;
import it.sevenbits.sixthpractice.core.service.rooms.SimpleRoomService;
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
     * @param roomRepository The repository for managing game rooms.
     * @param questionRepository The repository for managing questions.
     * @return An instance of SimpleGameService as the GameService bean.
     */
    @Bean
    public GameService gameService(final RoomRepository roomRepository, final QuestionRepository questionRepository,
                                   final GameRepository gameRepository, final PlayerRepository playerRepository) {
        return new TimeGameService(roomRepository, questionRepository, gameRepository, playerRepository);
    }
    @Bean
    public RoomService roomService(final RoomRepository roomRepository, final GameRepository gameRepository) {
        return new SimpleRoomService(roomRepository, gameRepository);
    }
}
