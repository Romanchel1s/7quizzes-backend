package it.sevenbits.sixthpractice.web.controller;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.players.Player;
import it.sevenbits.sixthpractice.core.model.players.PlayerScore;
import it.sevenbits.sixthpractice.core.model.games.StartGameRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.Question;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.core.service.games.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller class for managing game-related endpoints within a room.
 * Handles starting a game, retrieving questions, and submitting answers.
 */
@RestController
@RequestMapping("/rooms/{roomId}")
public class GameController {

    private final GameService gameService;

    /**
     * Constructs a new instance of the GameController with the provided GameService.
     *
     * @param gameService The GameService instance to be used by the controller.
     */
    public GameController(final GameService gameService) {
        this.gameService = gameService;
    }
    @GetMapping("/game")
    public ResponseEntity<GameStatus> getStatus(@PathVariable final String roomId) {
        try {
            GameStatus q = gameService.getGameStatus(roomId);
            return ResponseEntity.ok().body(q);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    /**
     * Starts a new game within the specified room.
     *
     * @param roomId The ID of the room where the game will be started.
     * @return ResponseEntity containing the first question of the game.
     */
    @PostMapping("/game/start")
    public ResponseEntity<Question> startGame(@PathVariable final String roomId,
                                              @RequestBody final StartGameRequest startGameRequest) {
        try {
            Question q = gameService.startGame(roomId, startGameRequest);
            return ResponseEntity.ok().body(q);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    /**
     * Retrieves a specific question within the game for the specified room.
     *
     * @param roomId     The ID of the room where the game is being played.
     * @param questionId The ID of the question to retrieve.
     * @return ResponseEntity containing the question and its options.
     */
    @GetMapping("/game/question/{questionId}")
    public ResponseEntity<QuestionWithOptions> getQuestion(@PathVariable final String roomId, @PathVariable final String questionId) {
        try {
            QuestionWithOptions q = gameService.getQuestion(roomId, questionId);
            return ResponseEntity.ok().body(q);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    /**
     * Submits an answer to a specific question within the game.
     *
     * @param roomId      The ID of the room where the game is being played.
     * @param questionId  The ID of the question being answered.
     * @param answer      The answer submitted by the player.
     * @return ResponseEntity containing the response to the answer submission.
     */
    @PostMapping("/game/question/{questionId}/answer")
    public ResponseEntity<AnswerQuestionResponse> answerQuestion(@PathVariable final String roomId,
                                                                 @PathVariable final String questionId,
                                                                 @RequestBody final AnswerQuestionRequest answer) {
        try {
            AnswerQuestionResponse q = gameService.answerQuestion(roomId, questionId, answer);
            return ResponseEntity.ok().body(q);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/game/question/all")
    public ResponseEntity<List<QuestionWithOptions>> getAllQuestion(@PathVariable final String roomId) {
        try {
            List<QuestionWithOptions> q = gameService.getAllQuestion(roomId);
            return ResponseEntity.ok().body(q);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
