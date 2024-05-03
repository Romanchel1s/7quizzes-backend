package it.sevenbits.sixthpractice.core.repository.questions;

import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

public class DBQuestionRepositoryTest {
    private JdbcOperations mockJdbcOperations;
    private DataBaseQuestionRepository dataBaseQuestionRepository;

    @BeforeEach
    public void setup() {
        mockJdbcOperations = mock(JdbcOperations.class);
        dataBaseQuestionRepository = new DataBaseQuestionRepository(mockJdbcOperations);
    }

    @Test
    public void testGetQuestionById() {
        String questionId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        QuestionWithOptions mockQuestion = mock(QuestionWithOptions.class);

        when(mockJdbcOperations.queryForObject(anyString(), any(RowMapper.class), anyString())).thenReturn(mockQuestion);

        QuestionWithOptions actualQuestion = dataBaseQuestionRepository.getQuestionById(questionId);

        String sql = "SELECT q.questionid, q.questiontext, array_agg(a.answerid) AS answer_ids, array_agg(a.answertext) AS answer_texts\n" +
                "FROM question q\n" +
                "JOIN answer a ON q.questionid = a.questionid\n" +
                "WHERE q.questionid = ?\n" +
                "GROUP BY q.questionid, q.questiontext";

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(questionId)
        );
        assertEquals(mockQuestion, actualQuestion);
    }
}
