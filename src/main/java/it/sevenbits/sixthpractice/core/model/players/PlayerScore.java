package it.sevenbits.sixthpractice.core.model.players;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * PlayerScore represents the score or points associated with a specific player.
 */
public class PlayerScore {
    private String playerId;
    private int score;
    /**
     * Constructs a PlayerScore with the specified player ID and score.
     * @param playerId the unique identifier for the player
     * @param score the score or points associated with the player
     */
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
