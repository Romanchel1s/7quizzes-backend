package it.sevenbits.sixthpractice.core.service.rooms;

import it.sevenbits.sixthpractice.core.model.players.Player;
import it.sevenbits.sixthpractice.core.model.rooms.*;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;

import java.util.List;
import java.util.UUID;

public class SimpleRoomService implements RoomService {
    RoomRepository roomRepository;
    GameRepository gameRepository;
    public SimpleRoomService(final RoomRepository roomRepository, final GameRepository gameRepository) {
        this.roomRepository = roomRepository;
        this.gameRepository = gameRepository;
    }
    @Override
    public GetRoomsResponse getRooms() {
        List<Room> rooms = roomRepository.getRooms();
        return new GetRoomsResponse(rooms);
    }

    @Override
    public CreateRoomResponse createRoom(CreateRoomRequest createRoomRequest) {
        String roomId = UUID.randomUUID().toString();
        Room room = roomRepository.createRoom(new Room(roomId, createRoomRequest.getRoomName()),
                createRoomRequest.getPlayerId());
        gameRepository.createGame(roomId, "0");
        List<Player> players = List.of(new Player(createRoomRequest.getPlayerId()));
        return new CreateRoomResponse(room.getRoomId(), room.getRoomName(), players);
    }

    @Override
    public GetRoomResponse getRoom(String roomId) {
        return roomRepository.getRoom(roomId);
    }

    @Override
    public void leaveRoom(LeaveRoomRequest leaveRoomRequest) {

    }
}
