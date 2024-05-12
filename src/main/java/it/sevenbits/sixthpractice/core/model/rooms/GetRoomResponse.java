package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;
import it.sevenbits.sixthpractice.core.model.players.Player;

import java.util.List;
/**
 * GetRoomResponse represents the response returned when retrieving information about a room.
 */
public class GetRoomResponse {
    private String roomId;
    private String ownerId;
    private String roomName;
    private List<Player> players;
    /**
     * Constructs a GetRoomResponse with the specified room ID, room name, and list of players.
     * @param roomId the unique identifier for the room
     * @param roomName the name of the room
     * @param ownerId the owner of the room
     * @param players the list of players in the room
     */
    public GetRoomResponse(@JsonProperty("roomId") final String roomId,
                              @JsonProperty("ownerId") final String ownerId,
                              @JsonProperty("roomName") final String roomName,
                              @JsonProperty("players") final List<Player> players) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.players = players;
        this.ownerId = ownerId;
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
