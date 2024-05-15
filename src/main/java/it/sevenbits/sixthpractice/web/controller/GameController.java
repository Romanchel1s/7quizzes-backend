package it.sevenbits.sixthpractice.web.controller;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.questions.Question;
import it.sevenbits.sixthpractice.core.service.games.GameService;
import it.sevenbits.sixthpractice.web.controller.security.AuthRoleRequired;
import it.sevenbits.sixthpractice.web.controller.security.UserCredentials;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controller class for managing game-related endpoints within a room.
 * Handles starting a game, retrieving questions, and submitting answers.
 */
@RestController
@RequestMapping("/rooms/{roomId}")
public class GameController {

    private final GameService gameService;
    private static final Logger logger = LoggerFactory.getLogger(GameController.class);


    /**
     * Constructs a new instance of the GameController with the provided GameService.
     *
     * @param gameService The GameService instance to be used by the controller.
     */
    public GameController(final GameService gameService) {
        this.gameService = gameService;
    }
    /**
     * Get the status of the game for a specific room.
     *
     * @param roomId the ID of the room to get the game status for. It is extracted from the URL path.
     * @return a ResponseEntity containing the GameStatus if successful, or an HTTP error response in case of an exception.
     *
     * @throws RuntimeException if an internal error occurs.
     */

    @GetMapping("/game")
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<GameStatus> getStatus(@PathVariable final String roomId) {
        try {
            logger.info(" I'm here ");
            GameStatus q = gameService.getGameStatus(roomId);
            return ResponseEntity.ok().body(q);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    /**
     * Starts a new game within the specified room.
     *
     * @param roomId The ID of the room where the game will be started.
     * @param userCredentials The credentials of the user who started the game.
     * @return ResponseEntity containing the first question of the game.
     */
    @PostMapping("/game/start")
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<Question> startGame(@PathVariable final String roomId, final UserCredentials userCredentials) {
        try {
            String email = userCredentials.getEmail();
            Question q = gameService.startGame(roomId, email);
            return ResponseEntity.ok().body(q);
        } catch (HttpMessageNotReadableException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }  catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }
}
