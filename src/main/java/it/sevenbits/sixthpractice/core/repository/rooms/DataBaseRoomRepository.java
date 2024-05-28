package it.sevenbits.sixthpractice.core.repository.rooms;

import it.sevenbits.sixthpractice.core.model.players.Player;
import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.rooms.Room;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;


import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
/**
 * DataBaseRoomRepository is a repository implementation for managing rooms in a database.
 * It interacts with a database using JdbcOperations to perform CRUD (Create, Read, Update, Delete) operations
 * on room-related data.
 *
 * This repository is intended to work with a database schema where room information is stored.
 * It requires JdbcOperations to perform SQL queries and update operations.
 */
public class DataBaseRoomRepository implements RoomRepository {
    private final JdbcOperations jdbcOperations;

    /**
     * Constructs a DataBaseRoomRepository with a specified JdbcOperations instance.
     *
     * @param jdbcOperations the JdbcOperations instance to use for database interactions
     */
    public DataBaseRoomRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public List<Room> getRooms() {
        return jdbcOperations.query(
                "SELECT room_id, room_name FROM room",
                (resultSet, i) -> {
                    String roomId = resultSet.getString(1);
                    String roomName = resultSet.getString(2);
                    return new Room(roomId, roomName);
                });
    }

    @Override
    public GetRoomResponse getRoom(final String id) {
        String sql = "SELECT r.room_id, r.owner_id, r.room_name, array_agg(p.player_id) AS players " +
                "FROM room r JOIN player p ON r.room_id = p.room_id " +
                "WHERE r.room_id = ?" +
                "GROUP BY r.room_id;";
        try {
            return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
                String roomId = resultSet.getString("room_id");
                String ownerId = resultSet.getString("owner_id");
                String roomName = resultSet.getString("room_name");
                Array players = resultSet.getArray("players");
                String[] playerIds = (String[]) players.getArray();
                List<Player> playersList = new ArrayList<>();
                for (int j = 0; j < playerIds.length; j++) {
                    String playerId = playerIds[j];
                    playersList.add(new Player(playerId));
                }
                return new GetRoomResponse(roomId, ownerId, roomName, playersList);
            }, id);
        } catch (EmptyResultDataAccessException e) {
            throw new IllegalArgumentException("Room with roomId " + id + " not found.");
        }
    }

    @Override
    public Room createRoom(final String roomId, final String roomName, final String playerId) {
        int rows = jdbcOperations.update(
                "INSERT INTO room (room_id, room_name, owner_id) VALUES (?, ?, ?)",
                roomId, roomName, playerId
        );

        int playerRows = jdbcOperations.update(
                "UPDATE player SET room_id = ?, is_owner = ? WHERE player_id = ?",
                roomId, true, playerId
        );
        return new Room(roomId, roomName);
    }

    @Override
    public void leaveRoom(final String playerId) {
        String sql = "UPDATE player SET room_id = NULL WHERE player_id = ?";

        int rowsUpdated = jdbcOperations.update(sql, playerId);

        if (rowsUpdated == 0) {
            throw new IllegalArgumentException("Player with playerId " + playerId + " not found.");
        }
    }

    @Override
    public void joinRoom(final String roomId, final String playerId) {
        int rows = jdbcOperations.update(
                "UPDATE player SET room_id = ? WHERE player_id = ?",
                roomId, playerId
        );

        if (rows == 0) {
            throw new IllegalArgumentException("Player with playerId " + playerId + " not found.");
        }
    }

    @Override
    public void deleteRoom(final String roomId) {
        int gameRows = jdbcOperations.update(
                "DELETE FROM game WHERE room_id = ?",
                roomId
        );

        int playerRows = jdbcOperations.update(
                "UPDATE player SET room_id = NULL WHERE room_id = ?",
                roomId
        );

        int roomRows = jdbcOperations.update(
                "DELETE FROM room WHERE room_id = ?",
                roomId
        );

        if (roomRows == 0) {
            throw new RuntimeException("Room with roomId " + roomId + " not found.");
        }
    }
}
