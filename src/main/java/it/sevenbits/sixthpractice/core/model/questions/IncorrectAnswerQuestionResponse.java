package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IncorrectAnswerQuestionResponse {
    private String questionId;
    private int totalScore;
    public IncorrectAnswerQuestionResponse(@JsonProperty("questionId") final String questionId,
                                           @JsonProperty("totalScore") final int totalScore) {
        this.questionId = questionId;
        this.totalScore = totalScore;
    }
}
