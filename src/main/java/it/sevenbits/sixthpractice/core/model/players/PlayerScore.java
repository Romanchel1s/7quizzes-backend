package it.sevenbits.sixthpractice.core.model.players;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PlayerScore {
    private String playerId;
    private int score;
    public PlayerScore(@JsonProperty("playerId") final String playerId, @JsonProperty("score") final int score) {
        this.playerId = playerId;
        this.score = score;
    }
    public String getPlayerId() {
        return playerId;
    }
    public int getScore() {
        return score;
    }
}
