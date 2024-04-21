package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;

public class QuestionLocation {
    String questionId;
    public QuestionLocation(@JsonProperty("questionId") final String questionId) {
        this.questionId = questionId;
    }
    public String getQuestionId() {
        return questionId;
    }
}
