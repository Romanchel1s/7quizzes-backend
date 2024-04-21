package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LeaveRoomRequest {
    String roomId;
    public LeaveRoomRequest(@JsonProperty("roomId") final String roomId) {
        this.roomId = roomId;
    }
    public String getRoomId() {
        return roomId;
    }
}
