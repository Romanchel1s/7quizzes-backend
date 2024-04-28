package it.sevenbits.sixthpractice.web.controller;

import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomRequest;
import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomsResponse;
import it.sevenbits.sixthpractice.core.service.rooms.RoomService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class RoomController {
    private final RoomService roomService;
    public RoomController(final RoomService roomService) {
        this.roomService = roomService;
    }
    @GetMapping("/rooms")
    public ResponseEntity<GetRoomsResponse> getRooms() {
        try {
            GetRoomsResponse response = roomService.getRooms();
            return ResponseEntity.ok().body(response);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/rooms")
    public ResponseEntity<CreateRoomResponse> createRoom(@RequestBody final CreateRoomRequest createRoomRequest) {
        try {
            CreateRoomResponse createRoomResponse = roomService.createRoom(createRoomRequest);
            return ResponseEntity.ok().body(createRoomResponse);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/rooms/{id}")
    public ResponseEntity<GetRoomResponse> getRoom(@PathVariable final String id) {
        try {
            GetRoomResponse getRoomResponse = roomService.getRoom(id);
            return ResponseEntity.ok().body(getRoomResponse);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
