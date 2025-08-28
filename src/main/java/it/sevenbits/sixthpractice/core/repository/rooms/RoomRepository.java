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
     * @param roomId the room to be created, containing information about the new room
     * @param roomName the name of the room
     * @param playerId the ID of the player who is creating or will be associated with the room
     * @return The newly created GameRoom object.
     */
    Room createRoom(String roomId, String roomName, String playerId);

    /**
     * Method for a player to leave the current room.
     * @param playerId the ID of the player
     */
    void leaveRoom(String playerId);

    /**
     * Method for a player to join a room.
     * @param roomId the ID of the room
     * @param playerId the ID of the player
     */
    void joinRoom(String roomId, String playerId);

    /**
     * Method to delete a room.
     * @param roomId the ID of the room
     */
    void deleteRoom(String roomId);
}
