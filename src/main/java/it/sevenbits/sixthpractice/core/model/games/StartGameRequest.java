package it.sevenbits.sixthpractice.core.model.games;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StartGameRequest {
    String roomId;
    public StartGameRequest(@JsonProperty("roomId") final String roomId) {
        this.roomId = roomId;
    }
    public String getRoomId() {
        return roomId;
    }
}