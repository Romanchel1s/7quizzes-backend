package it.sevenbits.sixthpractice.core.service.rooms;

import it.sevenbits.sixthpractice.core.model.players.Player;
import it.sevenbits.sixthpractice.core.model.players.PlayerRoomInfo;
import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomRequest;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.CreateRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.Room;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.web.controller.model.GetUserResponse;
import it.sevenbits.sixthpractice.web.controller.security.UserCredentials;

import java.util.List;
import java.util.UUID;

/**
 * SimpleRoomService is an implementation of the RoomService interface that provides
 * basic room-related operations. It relies on RoomRepository and GameRepository to
 * manage room data and game-related interactions, respectively.
 */
public class SimpleRoomService implements RoomService {
    private RoomRepository roomRepository;
    private GameRepository gameRepository;
    private UserRepository userRepository;
    private PlayerRepository playerRepository;
    /**
     * Constructs a SimpleRoomService with specified RoomRepository and GameRepository instances.
     *
     * This constructor initializes the service with the provided RoomRepository and GameRepository,
     * allowing it to interact with the room and game data layers.
     *
     * @param roomRepository the repository for managing room-related operations
     * @param gameRepository the repository for managing game-related operations within rooms
     * @param userRepository the repository for managing user-related operations
     * @param playerRepository the repository for managing player-related operations
     */
    public SimpleRoomService(final RoomRepository roomRepository, final GameRepository gameRepository,
                             final UserRepository userRepository, final PlayerRepository playerRepository) {
        this.roomRepository = roomRepository;
        this.gameRepository = gameRepository;
        this.userRepository = userRepository;
        this.playerRepository = playerRepository;
    }
    @Override
    public List<Room> getRooms() {
        return roomRepository.getRooms();
    }

    @Override
    public CreateRoomResponse createRoom(final CreateRoomRequest createRoomRequest, final String email) {
        GetUserResponse user = userRepository.getUserInfoByEmail(email);
        String ownerId = user.getPlayerId();
        String roomId = UUID.randomUUID().toString();
        Room room = roomRepository.createRoom(roomId, createRoomRequest.getRoomName(), ownerId);
        gameRepository.createGame(roomId);
        List<Player> players = List.of(new Player(ownerId));
        return new CreateRoomResponse(room.getRoomId(), ownerId, room.getRoomName(), players);
    }

    @Override
    public GetRoomResponse getRoom(final String roomId) {
        return roomRepository.getRoom(roomId);
    }

    @Override
    public void leaveRoom(final UserCredentials userCredentials) {
        GetUserResponse user = userRepository.getUserInfoByEmail(userCredentials.getEmail());
        PlayerRoomInfo playerRoomInfo = playerRepository.getPlayerRoomInfo(user.getPlayerId());
        roomRepository.leaveRoom(user.getPlayerId());
        if (playerRoomInfo.isOwner()) {
            roomRepository.deleteRoom(playerRoomInfo.getRoomId());
        }
    }

    @Override
    public void joinRoom(final UserCredentials userCredentials, final String roomId) {
        GetUserResponse user = userRepository.getUserInfoByEmail(userCredentials.getEmail());
        roomRepository.joinRoom(roomId, user.getPlayerId());
    }
}
