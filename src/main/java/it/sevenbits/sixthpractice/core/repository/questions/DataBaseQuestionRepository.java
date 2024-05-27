package it.sevenbits.sixthpractice.core.repository.questions;

import it.sevenbits.sixthpractice.core.model.questions.QuestionAnswer;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.web.controller.users.BodyLoginController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcOperations;

import java.sql.Array;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;
import java.util.Queue;
import java.util.ArrayList;
import java.util.LinkedList;
/**
 * DataBaseQuestionRepository is an implementation of the QuestionRepository interface
 * that manages question-related data for games in a database context.
 *
 */
public class DataBaseQuestionRepository implements QuestionRepository {
    private static final int NUMBER_OF_QUESTIONS = 4;
    private final JdbcOperations jdbcOperations;
    // roomId, questionId
    private final Dictionary<String, List<String>> gameQuestions;
    private static final Logger LOGGER = LoggerFactory.getLogger(BodyLoginController.class);
    /**
     * Constructs a DataBaseQuestionRepository with the specified JdbcOperations instance.
     * @param jdbcOperations the JdbcOperations instance for database interactions
     */
    public DataBaseQuestionRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
        this.gameQuestions = new Hashtable<>();
    }
    @Override
    public List<QuestionWithOptions> getAllQuestions() {
        return jdbcOperations.query(
                "SELECT q.question_id, q.question_text, array_agg(a.answer_id) AS answer_ids, array_agg(a.answer_text) AS answer_texts\n" +
                        "FROM question q\n" +
                        "JOIN answer a ON q.question_id = a.question_id\n" +
                        "GROUP BY q.question_id, q.question_text;",
                (resultSet, i) -> {
                    String questionId = resultSet.getString("question_id");
                    String questionText = resultSet.getString("question_text");
                    Array answerIdArray = resultSet.getArray("answer_ids");
                    Array answerTextArray = resultSet.getArray("answer_texts");
                    String[] answerIds = (String[]) answerIdArray.getArray();
                    String[] answerTexts = (String[]) answerTextArray.getArray();

                    List<QuestionAnswer> answersList = new ArrayList<>();
                    for (int j = 0; j < answerIds.length; j++) {
                        String answerId = answerIds[j];
                        String answerText = answerTexts[j];
                        answersList.add(new QuestionAnswer(answerId, answerText));
                    }

                    return new QuestionWithOptions(questionId, questionText, answersList);
                });
    }

    @Override
    public QuestionWithOptions getQuestionById(final String id) {
        String sql = "SELECT q.question_id, q.question_text, array_agg(a.answer_id) AS answer_ids," +
                " array_agg(a.answer_text) AS answer_texts\n" +
                "FROM question q\n" +
                "JOIN answer a ON q.question_id = a.question_id\n" +
                "WHERE q.question_id = ?\n" +
                "GROUP BY q.question_id, q.question_text";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String questionId = resultSet.getString("question_id");
            String questionText = resultSet.getString("question_text");
            Array answerIdArray = resultSet.getArray("answer_ids");
            Array answerTextArray = resultSet.getArray("answer_texts");
            String[] answerIds = (String[]) answerIdArray.getArray();
            String[] answerTexts = (String[]) answerTextArray.getArray();

            List<QuestionAnswer> answersList = new ArrayList<>();
            for (int j = 0; j < answerIds.length; j++) {
                String answerId = answerIds[j];
                String answerText = answerTexts[j];
                answersList.add(new QuestionAnswer(answerId, answerText));
            }

            return new QuestionWithOptions(questionId, questionText, answersList);
        }, id);
    }

    @Override
    public QuestionWithOptions createQuestion(final QuestionWithOptions question) {
        return null;
    }



    @Override
    public String getNextQuestionId(final String roomId, final int questionNumber) {
        try {
            List<String> questionsList = gameQuestions.get(roomId);
            return questionsList.get(questionNumber);
        } catch (IndexOutOfBoundsException e) {
            return "0";
        }
    }

    @Override
    public String getCorrectAnswerId(final String id) {
        String sql = "SELECT correct_answer_id FROM question WHERE question_id = ?";
        return jdbcOperations.queryForObject(sql, new Object[]{id}, String.class);
    }

    @Override
    public Integer getQuestionScore(final String questionId) {
        String sql = "SELECT question_score FROM question WHERE question_id = ?";
        return jdbcOperations.queryForObject(sql, new Object[]{questionId}, Integer.class);
    }

    @Override
    public String selectQuestions(final String roomId) {
        Queue<String> questionIdQueue = new LinkedList<>();
        String sql = "SELECT question_id FROM question ORDER BY RANDOM() LIMIT ?";

        List<String> questions = jdbcOperations.queryForList(sql, new Object[]{NUMBER_OF_QUESTIONS}, String.class);
        gameQuestions.put(roomId, questions);
        LOGGER.info("roomId" + questions.toString());
        return "";
    }
}