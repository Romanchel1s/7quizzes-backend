package it.sevenbits.sixthpractice.core.model.games;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PlayerScore {
    String playerId;
    int score;
    public PlayerScore(@JsonProperty("playerId") final String playerId, @JsonProperty("score") final int score) {
        this.playerId = playerId;
        this.score = score;
    }
}
