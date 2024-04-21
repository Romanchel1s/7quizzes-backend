package it.sevenbits.sixthpractice.core.model.rooms;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class GetRoomsResponse {
    private List<Room> rooms;
    public GetRoomsResponse(@JsonProperty("rooms") final List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Room> getRooms() {
        return rooms;
    }
}
