package it.sevenbits.sixthpractice.core.service.questions;

import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;

import java.sql.SQLException;
import java.util.List;

/**
 * Question service
 */
public interface QuestionService {
    /**
     * Retrieves a specific question with options for the specified room and question ID.
     *
     * @param roomId     The ID of the room where the game is being played.
     * @param questionId The ID of the question to retrieve.
     * @return The question along with its options for the specified ID.
     */
    QuestionWithOptions getQuestion(String roomId, String questionId);
    /**
     * Processes the player's answer to a specific question within the game.
     *
     * @param roomId     The ID of the room where the game is being played.
     * @param questionId The ID of the question being answered.
     * @param answer     The player's answer to the question.
     * @param email      The email of the player who is answering the question.
     * @return The response indicating whether the answer was correct and additional information.
     */
    AnswerQuestionResponse answerQuestion(String roomId, String questionId, AnswerQuestionRequest answer,
                                          final String email);
    /**
     * Retrieves all questions with options for a given room.
     * @param roomId the ID of the room for which to retrieve questions
     * @return a list of QuestionWithOptions objects representing all questions for the given room
     * @throws SQLException if an error occurs while accessing the database
     */
    List<QuestionWithOptions> getAllQuestion(String roomId) throws SQLException;

    /**
     * Incorrect answer for Question
     * @param roomId roomId
     * @return the response
     */
    IncorrectAnswerQuestionResponse incorrectAnswerQuestion(String roomId);
}
