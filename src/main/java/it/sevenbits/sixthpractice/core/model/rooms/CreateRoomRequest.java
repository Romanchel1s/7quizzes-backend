package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateRoomRequest {
    private String playerId;
    private String roomName;
    public CreateRoomRequest(@JsonProperty("playerId") final String playerId, @JsonProperty("roomName") final String roomName) {
        this.playerId = playerId;
        this.roomName = roomName;
    }
    public String getPlayerId() {
        return playerId;
    }
    public String getRoomName() {
        return roomName;
    }
}
