package it.sevenbits.sixthpractice.core.repository.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class DBGameRepositoryTest {
    private JdbcOperations mockJdbcOperations;
    private DataBaseGameRepository dataBaseGameRepository;

    @BeforeEach
    public void setup() {
        mockJdbcOperations = mock(JdbcOperations.class);
        dataBaseGameRepository = new DataBaseGameRepository(mockJdbcOperations);
    }

    @Test
    public void testGetGameStatusById() {
        String roomId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        GameStatus mockGameStatus = mock(GameStatus.class);

        when(mockJdbcOperations.queryForObject(anyString(), any(RowMapper.class), anyString())).thenReturn(mockGameStatus);

        GameStatus actualGameSatus = dataBaseGameRepository.getGameStatus(roomId);

        String sql = "SELECT g.status, g.question_id, g.question_number, g.question_count, g.start_date_time, " +
                "array_agg(p.player_id) as player_id, array_agg(p.score) AS player_score " +
                "FROM game g JOIN player p on g.room_id = p.room_id " +
                "WHERE g.room_id = ? " +
                "GROUP BY g.room_id";

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(roomId)
        );
        assertEquals(mockGameStatus, actualGameSatus);
    }
}