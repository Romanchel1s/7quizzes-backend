package it.sevenbits.sixthpractice.core.repository.rooms;

import it.sevenbits.sixthpractice.core.model.players.Player;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.Room;
import org.springframework.jdbc.core.JdbcOperations;


import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class DataBaseRoomRepository implements RoomRepository {
    private final JdbcOperations jdbcOperations;

    public DataBaseRoomRepository(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public List<Room> getRooms() {
        return jdbcOperations.query(
                "SELECT roomid, roomname FROM room",
                (resultSet, i) -> {
                    String roomId = resultSet.getString(1);
                    String roomName = resultSet.getString(2);
                    return new Room(roomId, roomName);
                });
    }

    @Override
    public GetRoomResponse getRoom(String id) {
        String sql = "SELECT r.roomid, r.roomname, array_agg(p.playerid) AS players " +
                "FROM room r JOIN player p ON r.roomid = p.roomid " +
                "WHERE r.roomid = ?" +
                "GROUP BY r.roomid;";
        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String roomId = resultSet.getString("roomid");
            String roomName = resultSet.getString("roomname");
            Array players = resultSet.getArray("players");
            String[] playerIds = (String[]) players.getArray();
            List<Player> playersList = new ArrayList<>();
            for (int j = 0; j < playerIds.length; j++) {
                String playerId = playerIds[j];
                playersList.add(new Player(playerId));
            }
            return new GetRoomResponse(roomId, roomName, playersList);
        }, id);
    }

    @Override
    public Room createRoom(Room room, String playerId) {
        String roomId = room.getRoomId();
        String roomName = room.getRoomName();
        int rows = jdbcOperations.update(
                "INSERT INTO room (roomid, roomname) VALUES (?, ?)",
                roomId, roomName
        );
        int playerRows = jdbcOperations.update(
                "INSERT INTO player (playerid, roomid, score) VALUES (?, ?, 0)",
                playerId, roomId
        );
        return new Room(roomId, roomName);
    }

    @Override
    public void leaveRoom() {

    }
}
