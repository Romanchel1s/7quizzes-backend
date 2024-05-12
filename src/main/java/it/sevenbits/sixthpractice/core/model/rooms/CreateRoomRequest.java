package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * CreateRoomRequest represents a request to create a new room.
 */
public class CreateRoomRequest {
    private String roomName;
    /**
     * Constructs a CreateRoomRequest with the specified player ID and room name.
     * @param roomName the name of the room to be created
     */
    public CreateRoomRequest(@JsonProperty("roomName") final String roomName) {
        this.roomName = roomName;
    }
    public String getRoomName() {
        return roomName;
    }
}
