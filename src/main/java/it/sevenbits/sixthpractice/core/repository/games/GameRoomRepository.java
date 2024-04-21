package it.sevenbits.sixthpractice.core.repository.games;

import it.sevenbits.sixthpractice.core.model.games.GameRoom;

import java.util.List;
/**
 * Interface defining operations to manage game rooms.
 */
public interface GameRoomRepository {
    /**
     * Retrieves a list of all game rooms.
     *
     * @return List of GameRoom objects representing all game rooms.
     */
    List<GameRoom> getAllGameRooms();
    /**
     * Retrieves a game room by its unique identifier.
     *
     * @param id The unique identifier of the game room.
     * @return The GameRoom object corresponding to the provided ID, or null if not found.
     */
    GameRoom getRoomById(String id);
    /**
     * Creates a new game room.
     *
     * @return The newly created GameRoom object.
     */
    GameRoom createRoom();
}
