package it.sevenbits.sixthpractice.core.model.players;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * Player represents a player in the context of a game.
 */
public class Player {
    private String playerId;
    /**
     * Constructs a Player with the specified player ID.
     * @param playerId the unique identifier for the player
     */
    public Player(@JsonProperty("playerId") final String playerId) {
        this.playerId = playerId;
    }
    public String getPlayerId() {
        return playerId;
    }
}
