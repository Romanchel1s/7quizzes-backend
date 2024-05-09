package it.sevenbits.sixthpractice.web.controller;

import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomRequest;
import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.LeaveRoomRequest;
import it.sevenbits.sixthpractice.core.model.rooms.Room;
import it.sevenbits.sixthpractice.core.service.rooms.RoomService;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
    public ResponseEntity<List<Room>> getRooms() {
        List<Room> response = roomService.getRooms();
        return ResponseEntity.ok().body(response);
    }

    /**
     * Creates a new room.
     *
     * @param createRoomRequest a request body containing the information needed to create a room
     * @return a ResponseEntity containing a CreateRoomResponse with the newly created room's details,
     * or an HTTP status of 500 (Internal Server Error) if an exception occurs
     */
    @PostMapping("/rooms")
    public ResponseEntity<CreateRoomResponse> createRoom(@RequestBody final CreateRoomRequest createRoomRequest) {
        try {
            CreateRoomResponse createRoomResponse = roomService.createRoom(createRoomRequest);
            return ResponseEntity.ok().body(createRoomResponse);
        } catch (HttpMessageNotReadableException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } catch (DuplicateKeyException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    /**
     * Gets information about a specific room by its ID.
     *
     * @param id the ID of the room to retrieve
     * @return a ResponseEntity containing a GetRoomResponse with the room's information,
     * or an HTTP status of 500 (Internal Server Error) if an exception occurs
     */
    @GetMapping("/rooms/{id}")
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
     * @param leaveRoomRequest leave room request
     * @return response
     */
    @PostMapping("/rooms/leave")
    public ResponseEntity<?> leaveRoom(@RequestBody final LeaveRoomRequest leaveRoomRequest) {
        try {
            roomService.leaveRoom(leaveRoomRequest);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
