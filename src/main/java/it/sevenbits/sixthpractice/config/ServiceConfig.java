package it.sevenbits.sixthpractice.config;

import com.github.jknack.handlebars.Handlebars;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.core.service.games.GameService;
import it.sevenbits.sixthpractice.core.service.games.TimeGameService;
import it.sevenbits.sixthpractice.core.service.questions.QuestionService;
import it.sevenbits.sixthpractice.core.service.questions.SimpleQuestionService;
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
     * @param gameRepository The repository for managing games
     * @param userRepository The repository for managing users
     * @return An instance of SimpleGameService as the GameService bean.
     */
    @Bean
    public GameService gameService(final RoomRepository roomRepository, final QuestionRepository questionRepository,
                                   final GameRepository gameRepository, final UserRepository userRepository) {
        return new TimeGameService(questionRepository, gameRepository, roomRepository, userRepository);
    }
    /**
     * Creates a `RoomService` bean with the specified `RoomRepository` and `GameRepository`.
     * @param roomRepository the `RoomRepository` instance used to manage room-related operations
     * @param gameRepository the `GameRepository` instance used for game-related operations within rooms
     * @param userRepository the `UserRepository` instance used to manage user-related operations
     * @param playerRepository the `PlayerRepository` instance used to manage player-related operations
     * @return a `RoomService` bean for managing room-related operations
     */
    @Bean
    public RoomService roomService(final RoomRepository roomRepository, final GameRepository gameRepository,
                                   final UserRepository userRepository, final PlayerRepository playerRepository) {
        return new SimpleRoomService(roomRepository, gameRepository, userRepository, playerRepository);
    }
    /**
     * Provides a bean for QuestionService.
     *
     * @param questionRepository The QuestionRepository for managing questions.
     * @param playerRepository   The PlayerRepository for managing players.
     * @param gameRepository     The GameRepository for managing games.
     * @param userRepository     The UserRepository for managing users.
     * @return The QuestionService bean.
     */
    @Bean
    public QuestionService questionService(final QuestionRepository questionRepository,
                                           final PlayerRepository playerRepository, final GameRepository gameRepository,
                                           final UserRepository userRepository) {
        return new SimpleQuestionService(questionRepository, gameRepository, playerRepository, userRepository);
    }

    /**
     * Provides a bean for HandleBars
     * @return the handlebars bean.
     */
    @Bean
    public Handlebars handlebars() {
        return new Handlebars();
    }
}
