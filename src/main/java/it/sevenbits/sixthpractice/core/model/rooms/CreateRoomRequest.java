package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * CreateRoomRequest represents a request to create a new room.
 */
public class CreateRoomRequest {
    private String playerId;
    private String roomName;
    /**
     * Constructs a CreateRoomRequest with the specified player ID and room name.
     * @param playerId the ID of the player requesting the creation of the room
     * @param roomName the name of the room to be created
     */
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
