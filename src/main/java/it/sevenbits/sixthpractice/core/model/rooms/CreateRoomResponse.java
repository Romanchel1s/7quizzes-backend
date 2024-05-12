package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;
import it.sevenbits.sixthpractice.core.model.players.Player;

import java.util.List;
/**
 * CreateRoomResponse represents the response returned after a room is created.
 */
public class CreateRoomResponse {
    private String roomId;
    private String ownerId;
    private String roomName;
    private List<Player> players;
    /**
     * Constructs a CreateRoomResponse with the specified room ID, room name, and players list.
     * @param roomId the unique identifier for the created room
     * @param roomName the name of the created room
     * @param ownerId the owner of the created room
     * @param players the list of players associated with the created room
     */
    public CreateRoomResponse(@JsonProperty("roomId") final String roomId,
                              @JsonProperty("ownerId") final String ownerId,
                              @JsonProperty("roomName") final String roomName,
                              @JsonProperty("players") final List<Player> players) {
        this.ownerId = ownerId;
        this.roomId = roomId;
        this.roomName = roomName;
        this.players = players;
    }
    public String getOwnerId() {
        return ownerId;
    }
    public String getRoomId() {
        return roomId;
    }
    public String getRoomName() {
        return roomName;
    }
    public List<Player> getPlayers() {
        return players;
    }
}
