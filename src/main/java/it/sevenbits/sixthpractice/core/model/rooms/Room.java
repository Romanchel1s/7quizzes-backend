package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * Room represents a room entity with a unique ID and a name.
 */
public class Room {
    private String roomId;
    private String roomName;
    /**
     * Constructs a Room with the specified room ID and room name.
     * @param roomId the unique identifier for the room
     * @param roomName the name of the room
     */
    public Room(@JsonProperty("roomId") final String roomId, @JsonProperty("roomName") final String roomName) {
        this.roomId = roomId;
        this.roomName = roomName;
    }
    /**
     * Gets the ID of the room.
     * @return the room ID
     */
    public String getRoomId() {
        return roomId;
    }
    /**
     * Gets the name of the room.
     * @return the room name
     */
    public String getRoomName() {
        return roomName;
    }
}
