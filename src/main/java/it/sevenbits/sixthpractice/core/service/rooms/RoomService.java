package it.sevenbits.sixthpractice.core.service.rooms;

import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomRequest;
import it.sevenbits.sixthpractice.core.model.rooms.Room;
import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.web.controller.security.UserCredentials;

import java.util.List;

/**
 * The RoomService interface defines operations for managing rooms in the application.
 *
 * This interface provides a set of methods for interacting with room-related data, including
 * retrieving a list of rooms, creating a new room, getting details of a specific room,
 * and allowing a user to leave a room.
 */

public interface RoomService {
    /**
     * Gets a list of all rooms.
     *
     * This method retrieves a list of all rooms in the system. It might query a data store or
     * perform other operations to gather the information. The returned response typically contains
     * a list of rooms with their basic details.
     *
     * @return a GetRoomsResponse object containing a list of all rooms
     */
    List<Room> getRooms();
    /**
     * Creates a new room.
     *
     * This method creates a new room in the system based on the provided request. It might interact
     * with a database or other data store to create the room and return the details of the newly
     * created room.
     *
     * @param createRoomRequest the request containing details to create the room
     * @param email the email of the user
     * @return a CreateRoomResponse object with the details of the newly created room
     */
    CreateRoomResponse createRoom(CreateRoomRequest createRoomRequest, String email);
    /**
     * Gets information about a specific room by its ID.
     *
     * This method retrieves the details of a specific room based on its ID. The returned response
     * might include information such as the room's name, associated players, and other details.
     *
     * @param roomId the ID of the room to retrieve
     * @return a GetRoomResponse object with the room's details
     */
    GetRoomResponse getRoom(String roomId);
    /**
     * Allows a user to leave a room.
     *
     * This method allows a user to leave a room based on the provided request. It might interact
     * with a data store to update the room's state or perform other cleanup operations.
     * @param userCredentials the credentials of the user
     */
    void leaveRoom(UserCredentials userCredentials);
    /**
     * Allows a user to join a specified room using their credentials.
     *
     * @param userCredentials the credentials of the user attempting to join the room
     * @param roomId the ID of the room the user is attempting to join
     */
    void joinRoom(UserCredentials userCredentials, String roomId);
}
