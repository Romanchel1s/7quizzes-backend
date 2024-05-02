package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
/**
 * Represents a request to answer a question in a game session.
 */
public class AnswerQuestionRequest {
    private String answerId;
    private String playerId;
    /**
     * Constructs an AnswerQuestionRequest object with the provided answer ID.
     *
     * @param answerId The ID of the selected answer.
     * @param playerId The ID of the player.
     */
    public AnswerQuestionRequest(@JsonProperty("answerId") final String answerId, @JsonProperty("playerId") final String playerId) {
        this.answerId = answerId;
        this.playerId = playerId;
    }
    /**
     * Retrieves the ID of the selected answer.
     *
     * @return The ID of the selected answer.
     */
    public String getAnswerId() {
        return answerId;
    }
    public String getPlayerId() {
        return playerId;
    }
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AnswerQuestionRequest that = (AnswerQuestionRequest) o;
        return Objects.equals(answerId, that.answerId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(answerId);
    }
}
