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

        String sql = "SELECT q.question_id, q.question_text, array_agg(a.answer_id) AS answer_ids, array_agg(a.answer_text) AS answer_texts\n" +
                "FROM question q\n" +
                "JOIN answer a ON q.question_id = a.question_id\n" +
                "WHERE q.question_id = ?\n" +
                "GROUP BY q.question_id, q.question_text";

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(questionId)
        );
        assertEquals(mockQuestion, actualQuestion);
    }
}
