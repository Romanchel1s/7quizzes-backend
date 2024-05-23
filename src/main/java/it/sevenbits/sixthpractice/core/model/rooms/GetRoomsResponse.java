package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
/**
 * GetRoomsResponse represents the response returned when retrieving a list of rooms.
 */
public class GetRoomsResponse {
    private List<Room> rooms;
    /**
     * Constructs a GetRoomsResponse with the specified list of rooms.
     * @param rooms a list of `Room` objects representing the rooms to be returned in the response
     */
    public GetRoomsResponse(@JsonProperty("rooms") final List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Room> getRooms() {
        return rooms;
    }
}
