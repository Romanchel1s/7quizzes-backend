package it.sevenbits.sixthpractice.core.model.games;

import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * StartGameRequest represents a request to start a game in a specific room.
 */
public class StartGameRequest {
    private String roomId;
    /**
     * Constructs a StartGameRequest with the specified room ID.
     * @param roomId the ID of the room where the game is to be started
     */
    public StartGameRequest(@JsonProperty("roomId") final String roomId) {
        this.roomId = roomId;
    }
    public String getRoomId() {
        return roomId;
    }
}