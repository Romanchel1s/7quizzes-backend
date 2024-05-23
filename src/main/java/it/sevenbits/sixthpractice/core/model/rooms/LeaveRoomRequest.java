package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * LeaveRoomRequest represents a request for a user to leave a room.
 */
public class LeaveRoomRequest {
    private String roomId;
    /**
     * Constructs a LeaveRoomRequest with the specified room ID.
     * @param roomId the ID of the room from which a user wants to leave
     *
     */
    public LeaveRoomRequest(@JsonProperty("roomId") final String roomId) {
        this.roomId = roomId;
    }
    /**
     * Gets the room ID from the request.
     * @return the room ID from the request
     */
    public String getRoomId() {
        return roomId;
    }
}
