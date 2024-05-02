package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * QuestionLocation represents the location or identifier for a question.
 */
public class QuestionLocation {
    private String questionId;
    /**
     * Constructs a QuestionLocation with the specified question ID.
     * @param questionId the unique identifier for the question
     */
    public QuestionLocation(@JsonProperty("questionId") final String questionId) {
        this.questionId = questionId;
    }
    public String getQuestionId() {
        return questionId;
    }
}
