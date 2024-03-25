package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
/**
 * Represents an answer option for a question in a game session.
 */
public class QuestionAnswer {
    private String answerId;
    private String answerText;
    /**
     * Constructs a QuestionAnswer object with the provided answer ID and text.
     *
     * @param answerId   The ID of the answer.
     * @param answerText The text of the answer.
     */
    public QuestionAnswer(
            @JsonProperty("answerId") final String answerId,
            @JsonProperty("answerText") final String answerText
    ) {
        this.answerId = answerId;
        this.answerText = answerText;
    }
    public String getAnswerId() {
        return answerId;
    }
    public String getAnswerText() {
        return answerText;
    }
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        QuestionAnswer that = (QuestionAnswer) o;
        return Objects.equals(answerId, that.answerText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(answerId);
    }

}
