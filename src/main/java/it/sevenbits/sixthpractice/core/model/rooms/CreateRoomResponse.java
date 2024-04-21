package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;
import it.sevenbits.sixthpractice.core.model.players.Player;

import java.util.List;

public class CreateRoomResponse {
    private String roomId;
    private String roomName;
    private List<Player> players;
    public CreateRoomResponse(@JsonProperty("roomId") final String roomId,
                              @JsonProperty("roomName") final String roomName,
                              @JsonProperty("players") final List<Player> players) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.players = players;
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
