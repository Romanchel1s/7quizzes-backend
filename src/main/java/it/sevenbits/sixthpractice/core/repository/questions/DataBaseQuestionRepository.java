package it.sevenbits.sixthpractice.core.repository.questions;

import it.sevenbits.sixthpractice.core.model.questions.QuestionAnswer;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.*;
import java.sql.*;

public class DataBaseQuestionRepository implements QuestionRepository {
    private static final int numberOfQuestions = 2;
    private final JdbcOperations jdbcOperations;
    // roomId, questionId
    private final Dictionary<String, Queue<String>> gameQuestions;
    public DataBaseQuestionRepository(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
        this.gameQuestions = new Hashtable<>();
    }
    @Override
    public List<QuestionWithOptions> getAllQuestions() {
        return jdbcOperations.query(
                "SELECT q.questionid, q.questiontext, array_agg(a.answerid) AS answer_ids, array_agg(a.answertext) AS answer_texts\n" +
                        "FROM question q\n" +
                        "JOIN answer a ON q.questionid = a.questionid\n" +
                        "GROUP BY q.questionid, q.questiontext;",
                (resultSet, i) -> {
                    String questionId = resultSet.getString("questionid");
                    String questionText = resultSet.getString("questiontext");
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
    public QuestionWithOptions getQuestionById(String id) {
        String sql = "SELECT q.questionid, q.questiontext, array_agg(a.answerid) AS answer_ids, array_agg(a.answertext) AS answer_texts\n" +
                "FROM question q\n" +
                "JOIN answer a ON q.questionid = a.questionid\n" +
                "WHERE q.questionid = ?\n" +
                "GROUP BY q.questionid, q.questiontext";

        return jdbcOperations.queryForObject(sql, (resultSet, i) -> {
            String questionId = resultSet.getString("questionid");
            String questionText = resultSet.getString("questiontext");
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
    public QuestionWithOptions createQuestion(QuestionWithOptions question) {
        return null;
    }



    @Override
    public String getNextQuestionId(String roomId) {
        try {
            Queue<String> questionIdQueue = gameQuestions.get(roomId);
            return questionIdQueue.poll();
        } catch (NoSuchElementException e) {
            return "0";
        }
    }

    @Override
    public String getCorrectAnswerId(String id) {
        String sql = "SELECT correctanswerid FROM question WHERE questionid = ?";
        return jdbcOperations.queryForObject(sql, new Object[]{id}, String.class);
    }

    @Override
    public Integer getQuestionScore(String questionId) {
        String sql = "SELECT questionscore FROM question WHERE questionid = ?";
        return jdbcOperations.queryForObject(sql, new Object[]{questionId}, Integer.class);
    }

    @Override
    public String selectQuestions(String roomId) {
        Queue<String> questionIdQueue = new LinkedList<>();
        String sql = "SELECT questionid FROM question ORDER BY RANDOM() LIMIT ?";

        List<String> questions = jdbcOperations.queryForList(sql, new Object[]{numberOfQuestions}, String.class);
        questionIdQueue.addAll(questions);
        gameQuestions.put(roomId, questionIdQueue);
        return "";
    }
}