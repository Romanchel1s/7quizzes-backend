package it.sevenbits.sixthpractice.core.repository.rooms;

import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.Room;

import java.util.List;
/**
 * Interface defining operations to manage game rooms.
 */
public interface RoomRepository {
    /**
     * Retrieves a list of all game rooms.
     *
     * @return List of GameRoom objects representing all game rooms.
     */
    List<Room> getRooms();
    /**
     * Retrieves a game room by its unique identifier.
     *
     * @param id The unique identifier of the game room.
     * @return The GameRoom object corresponding to the provided ID, or null if not found.
     */
    GetRoomResponse getRoom(String id);
    /**
     * Creates a new game room.
     *
     * @return The newly created GameRoom object.
     */
    Room createRoom(Room room, String playerId);
    void leaveRoom();
}
