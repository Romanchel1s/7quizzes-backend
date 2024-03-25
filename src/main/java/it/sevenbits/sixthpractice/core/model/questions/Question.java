package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
/**
 * Represents a question in a game session.
 */
public class Question {
    private String  questionId;
    /**
     * Constructs a Question object with the provided question ID.
     *
     * @param questionId The ID of the question.
     */
    public Question(@JsonProperty("questionId") final String questionId) {
        this.questionId = questionId;
    }
    public String getQuestionId() {
        return questionId;
    }
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Question that = (Question) o;
        return Objects.equals(questionId, that.questionId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(questionId);
    }
}
