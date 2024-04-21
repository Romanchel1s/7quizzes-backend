package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Room {
    String roomId;
    String roomName;
    public Room(@JsonProperty("roomId") final String roomId, @JsonProperty("roomName") final String roomName) {
        this.roomId = roomId;
        this.roomName = roomName;
    }
    public String getRoomId() {
        return roomId;
    }
    public String getRoomName() {
        return roomName;
    }
}
