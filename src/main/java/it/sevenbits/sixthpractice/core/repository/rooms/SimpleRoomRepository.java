package it.sevenbits.sixthpractice.core.repository.rooms;

import it.sevenbits.sixthpractice.core.model.games.GameRoom;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.Room;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementation of the GameRoomRepository interface using a simple in-memory storage mechanism.
 */
public class SimpleRoomRepository implements RoomRepository {
    private final Map<String, GameRoom> rooms = new HashMap<>();

    @Override
    public List<Room> getRooms() {
        return List.of();
    }

    @Override
    public GetRoomResponse getRoom(final String id) {
        return null;
    }

    @Override
    public Room createRoom(final String roomName, final String roomId, final String playerId) {
        return null;
    }

    @Override
    public void leaveRoom(final String playerId) {

    }

    @Override
    public void joinRoom(final String roomId, final String playerId) {

    }

    @Override
    public void deleteRoom(final String roomId) {

    }

    private String getNextID() {
        return UUID.randomUUID().toString();
    }
}
