package it.sevenbits.sixthpractice.core.model.players;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Player {
    private String playerId;
    public Player(@JsonProperty("playerId") final String playerId) {
        this.playerId = playerId;
    }
    public String getPlayerId() {
        return playerId;
    }
}
