package it.sevenbits.sixthpractice.web.controller;

import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.core.service.questions.QuestionService;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controller class for managing game-related endpoints within a room.
 * Handles starting a game, retrieving questions, and submitting answers.
 */
@RestController
@RequestMapping("/rooms/{roomId}")
public class QuestionController {
    private final QuestionService questionService;

    /**
     * Constructor of the class.
     * @param questionService question service
     */
    public QuestionController(final QuestionService questionService) {
        this.questionService = questionService;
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
            QuestionWithOptions q = questionService.getQuestion(roomId, questionId);
            return ResponseEntity.ok().body(q);
        } catch (HttpMessageNotReadableException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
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
    public ResponseEntity<?> answerQuestion(@PathVariable final String roomId,
                                            @PathVariable final String questionId,
                                            @RequestBody final AnswerQuestionRequest answer) {
        try {
            AnswerQuestionResponse q = questionService.answerQuestion(roomId, questionId, answer);
            return ResponseEntity.ok().body(q);
        } catch (IllegalArgumentException e) {
            IncorrectAnswerQuestionResponse incorrectAnswerQuestionResponse = questionService.incorrectAnswerQuestion(
                    roomId);
            return new ResponseEntity<>(incorrectAnswerQuestionResponse, HttpStatus.CONFLICT);
        }
    }
}
