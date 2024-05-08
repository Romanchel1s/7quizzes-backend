package it.sevenbits.sixthpractice.core.repository.players;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.repository.games.DataBaseGameRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class DBPlayerRepositoryTest {
    private JdbcOperations mockJdbcOperations;
    private DataBasePlayerRepository dataBasePlayerRepository;

    @BeforeEach
    public void setup() {
        mockJdbcOperations = mock(JdbcOperations.class);
        dataBasePlayerRepository = new DataBasePlayerRepository(mockJdbcOperations);
    }

    @Test
    public void testGetGameStatusById() {
        String playerId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        int score = 3;

        when(mockJdbcOperations.queryForObject(anyString(), any(RowMapper.class), anyString())).thenReturn(score);

        int actualScore = dataBasePlayerRepository.getPlayerScore(playerId);

        String sql = "SELECT score FROM player WHERE player_id = ?";

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(playerId)
        );
        assertEquals(score, actualScore);
    }
}