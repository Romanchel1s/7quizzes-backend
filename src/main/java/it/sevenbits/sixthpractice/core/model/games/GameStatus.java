package it.sevenbits.sixthpractice.core.model.games;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class GameStatus {
    private String status;
    private String questionId;
    private int questionNumber;
    private int questionsCount;
    private List<PlayerScore> playersScore;
    public GameStatus(@JsonProperty("status") final String status,
                      @JsonProperty("questionId") final String questionId,
                      @JsonProperty("questionNumber") final int questionNumber,
                      @JsonProperty("questionsCount") final int questionsCount,
                      @JsonProperty("playersScore") final List<PlayerScore> playersScore) {
        this.status = status;
        this.questionId = questionId;
        this.questionNumber = questionNumber;
        this.questionsCount = questionsCount;
        this.playersScore = playersScore;
    }
}
