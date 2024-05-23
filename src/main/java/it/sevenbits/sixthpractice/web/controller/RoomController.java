package it.sevenbits.sixthpractice.web.controller;

import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomRequest;
import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.Room;
import it.sevenbits.sixthpractice.core.service.rooms.RoomService;
import it.sevenbits.sixthpractice.web.controller.security.AuthRoleRequired;
import it.sevenbits.sixthpractice.web.controller.security.UserCredentials;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;


import java.util.List;

/**
 * RoomController handles RESTful endpoints for room-related operations such as retrieving all rooms,
 * creating a new room, and fetching information about a specific room.
 */
@RestController
@RequestMapping("/")
public class RoomController {
    private final RoomService roomService;

    /**
     * Constructs a RoomController with a given RoomService.
     *
     * @param roomService the RoomService to be used by this controller
     */
    public RoomController(final RoomService roomService) {
        this.roomService = roomService;
    }

    /**
     * Gets a list of all rooms.
     *
     * @return a ResponseEntity containing a GetRoomsResponse with the list of all rooms,
     * or an HTTP status of 500 (Internal Server Error) if an exception occurs
     */
    @GetMapping("/rooms")
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<List<Room>> getRooms() {
        List<Room> response = roomService.getRooms();
        return ResponseEntity.ok().body(response);
    }

    /**
     * Creates a new room.
     *
     * @param createRoomRequest a request body containing the information needed to create a room
     * @param userCredentials a UserCredentials object containing the user's email
     * @return a ResponseEntity containing a CreateRoomResponse with the newly created room's details,
     * or an HTTP status of 500 (Internal Server Error) if an exception occurs
     */
    @PostMapping("/rooms")
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<CreateRoomResponse> createRoom(final UserCredentials userCredentials,
                                                         @RequestBody final CreateRoomRequest createRoomRequest) {
            CreateRoomResponse createRoomResponse = roomService.createRoom(createRoomRequest, userCredentials.getEmail());
            return ResponseEntity.ok().body(createRoomResponse);
    }

    /**
     * Gets information about a specific room by its ID.
     *
     * @param id the ID of the room to retrieve
     * @return a ResponseEntity containing a GetRoomResponse with the room's information,
     * or an HTTP status of 500 (Internal Server Error) if an exception occurs
     */
    @GetMapping("/rooms/{id}")
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<GetRoomResponse> getRoom(@PathVariable final String id) {
        try {
            GetRoomResponse getRoomResponse = roomService.getRoom(id);
            return ResponseEntity.ok().body(getRoomResponse);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Leave Room
     * @param userCredentials a UserCredentials object containing the user's email
     * @return response
     */
    @PostMapping("/rooms/leave")
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<?> leaveRoom(final UserCredentials userCredentials) {
        try {
            roomService.leaveRoom(userCredentials);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Join Room
     * @param userCredentials a UserCredentials object containing the user's email
     * @param id the ID of the room
     * @return response
     */
    @PostMapping("/rooms/{id}/join")
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<?> joinRoom(final UserCredentials userCredentials, @PathVariable final String id) {
        try {
            roomService.joinRoom(userCredentials, id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
