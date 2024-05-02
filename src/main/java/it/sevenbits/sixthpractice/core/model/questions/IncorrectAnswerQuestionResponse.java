package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * IncorrectAnswerQuestionResponse represents a response when an answer to a question is incorrect.
 */
public class IncorrectAnswerQuestionResponse {
    private String questionId;
    private int totalScore;
    /**
     * Constructs an IncorrectAnswerQuestionResponse with the specified question ID and total score.
     * @param questionId the ID of the question that was answered incorrectly
     * @param totalScore the updated total score after the incorrect answer
     */
    public IncorrectAnswerQuestionResponse(@JsonProperty("questionId") final String questionId,
                                           @JsonProperty("totalScore") final int totalScore) {
        this.questionId = questionId;
        this.totalScore = totalScore;
    }
}
