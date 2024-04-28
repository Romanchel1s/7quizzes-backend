package it.sevenbits.sixthpractice.core.service.rooms;

import it.sevenbits.sixthpractice.core.model.rooms.*;

public interface RoomService {
    GetRoomsResponse getRooms();
    CreateRoomResponse createRoom(CreateRoomRequest createRoomRequest);
    GetRoomResponse getRoom(String roomId);
    void leaveRoom(LeaveRoomRequest leaveRoomRequest);
}
