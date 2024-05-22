package it.sevenbits.sixthpractice.core.repository.questions;

import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;

import java.util.List;
/**
 * Interface defining operations to manage questions in a quiz or game.
 */
public interface QuestionRepository {
    /**
     * Retrieves a list of all questions with their options.
     *
     * @return List of QuestionWithOptions objects representing all questions.
     */
    List<QuestionWithOptions> getAllQuestions();
    /**
     * Retrieves a question with its options by its unique identifier.
     *
     * @param id The unique identifier of the question.
     * @return The QuestionWithOptions object corresponding to the provided ID, or null if not found.
     */
    QuestionWithOptions getQuestionById(String id);
    /**
     * Creates a new question with options.
     *
     * @param question The QuestionWithOptions object representing the question to create.
     * @return The ID of the newly created question.
     */
    QuestionWithOptions createQuestion(QuestionWithOptions question);
    /**
     * Return the ID for the next question.
     * @param roomId The ID of the room.
     * @param questionNumber The number of the question@
     * @return A unique identifier string for the next question.
     */
    String getNextQuestionId(String roomId, final int questionNumber);
    /**
     * Retrieves the ID of the correct answer for a given question.
     *
     * @param questionId The ID of the question.
     * @return The ID of the correct answer for the specified question.
     */
    String getCorrectAnswerId(String questionId);
    /**
     * Retrieves the score associated with a question.
     *
     * @param questionId The ID of the question.
     * @return The score value associated with the specified question.
     */
    Integer getQuestionScore(String questionId);
    /**
     * Selects questions for a given room.
     * @param roomId the ID of the room for which questions are being selected
     * @return a string representing the selected questions for the given room ID. The exact format
     *         of the string depends on the implementation.
     */
    String selectQuestions(String roomId);
}
