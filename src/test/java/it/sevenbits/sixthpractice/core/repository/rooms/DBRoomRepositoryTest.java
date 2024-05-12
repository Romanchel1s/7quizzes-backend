package it.sevenbits.sixthpractice.core.repository.rooms;

import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class DBRoomRepositoryTest {
    private JdbcOperations mockJdbcOperations;
    private DataBaseRoomRepository dataBaseRoomRepository;

    @BeforeEach
    public void setup() {
        mockJdbcOperations = mock(JdbcOperations.class);
        dataBaseRoomRepository = new DataBaseRoomRepository(mockJdbcOperations);
    }

    @Test
    public void testGetRoomById() {
        String roomId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        GetRoomResponse mockRoom = mock(GetRoomResponse.class);

        when(mockJdbcOperations.queryForObject(anyString(), any(RowMapper.class), anyString())).thenReturn(mockRoom);

        GetRoomResponse actualRoom = dataBaseRoomRepository.getRoom(roomId);

        String sql = "SELECT r.room_id, r.owner_id, r.room_name, array_agg(p.player_id) AS players " +
                "FROM room r JOIN player p ON r.room_id = p.room_id " +
                "WHERE r.room_id = ?" +
                "GROUP BY r.room_id;";

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(roomId)
        );
        assertEquals(mockRoom, actualRoom);
    }
}