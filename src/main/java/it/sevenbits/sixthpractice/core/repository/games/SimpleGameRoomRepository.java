package it.sevenbits.sixthpractice.core.repository.games;

import it.sevenbits.sixthpractice.core.model.rooms.GameRoom;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementation of the GameRoomRepository interface using a simple in-memory storage mechanism.
 */
public class SimpleGameRoomRepository implements  GameRoomRepository {
    private final Map<String, GameRoom> rooms = new HashMap<>();
    @Override
    public List<GameRoom> getAllGameRooms() {
        return new ArrayList<>(rooms.values());
    }

    @Override
    public GameRoom getRoomById(final String id) {
        return  rooms.get(id);
    }

    @Override
    public GameRoom createRoom() {
        String id = getNextID();
        GameRoom newGR = new GameRoom();
        rooms.put(id, newGR);
        newGR.startGame();
        return newGR;
    }
    private String getNextID() {
        return UUID.randomUUID().toString();
    }
}
