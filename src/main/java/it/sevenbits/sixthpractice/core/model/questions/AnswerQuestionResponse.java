package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * Represents a response to an answer submitted during a game session.
 */
public class AnswerQuestionResponse {
    private String correctAnswerId;
    private String nextQuestionId;
    private int totalScore;
    private int questionScore;
    /**
     * Constructs an AnswerQuestionResponse object with the provided parameters.
     *
     * @param correctAnswerId The ID of the correct answer for the question.
     * @param nextQuestionId  The ID of the next question in the game sequence.
     * @param totalScore      The total score accumulated so far in the game.
     * @param questionScore   The score earned for the answered question.
     */
    public AnswerQuestionResponse(
            @JsonProperty("correctAnswerId") final String correctAnswerId,
            @JsonProperty("nextQuestionId") final String nextQuestionId,
            @JsonProperty("totalScore") final int totalScore,
            @JsonProperty("questionScore") final int questionScore
    ) {
        this.correctAnswerId = correctAnswerId;
        this.nextQuestionId = nextQuestionId;
        this.totalScore = totalScore;
        this.questionScore = questionScore;
    }
    public String getCorrectAnswerId() {
        return correctAnswerId;
    }
    public String getNextQuestionId() {
        return nextQuestionId;
    }
    public int getTotalScore() {
        return totalScore;
    }
    public int getQuestionScore() {
        return questionScore;
    }
}
