package it.sevenbits.sixthpractice.core.repository.questions;


import it.sevenbits.sixthpractice.core.model.questions.QuestionAnswer;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
/**
 * Implementation of the {@link QuestionRepository} interface using a simple in-memory storage mechanism.
 * This repository stores questions, correct answer IDs, question scores, and maintains an answer queue.
 */
public class SimpleQuestionRepository implements QuestionRepository {
    private final Map<String, QuestionWithOptions> questionMap = new HashMap<>();
    // questionId, answerId
    private final Map<String, String> correctAnswerId = new HashMap<>();
    private final Deque<String> answerQueue = new ArrayDeque<>();
    private final Map<String, Integer> questionScoreMap = new HashMap<>();
    private static final int DEFAULT_QUESTION_SCORE = 10;
    /**
     * Constructs a SimpleQuestionRepository and initializes it with sample questions.
     */
    public SimpleQuestionRepository() {
        ArrayList<QuestionAnswer> list1 = new ArrayList<QuestionAnswer>();
        QuestionAnswer qa1 = new QuestionAnswer("a982f3d4-6a3d-41cb-819d-f1e1008160c9", "Я");
        QuestionAnswer qa2 = new QuestionAnswer("b641e0d5-e083-492b-940d-fe7ebd862ae6", "Не я");
        list1.add(qa2);
        list1.add(qa1);
        QuestionWithOptions q1 = new QuestionWithOptions("1776512b-1c67-4799-a0af-75c3b9cdf018", "кто выиграл выборы?", list1);
        questionMap.put("1776512b-1c67-4799-a0af-75c3b9cdf018", q1);
        correctAnswerId.put("1776512b-1c67-4799-a0af-75c3b9cdf018", "b641e0d5-e083-492b-940d-fe7ebd862ae6");
        questionScoreMap.put("1776512b-1c67-4799-a0af-75c3b9cdf018", DEFAULT_QUESTION_SCORE);


        ArrayList<QuestionAnswer> list2 = new ArrayList<QuestionAnswer>();
        QuestionAnswer qaa1 = new QuestionAnswer("880ec87c-b627-49da-957d-785ebca2d172", "Messi");
        QuestionAnswer qaa2 = new QuestionAnswer("cd94a251-f047-45d7-ba8b-cb2861ce63cc", "Ronaldo");
        list2.add(qaa2);
        list2.add(qaa1);
        QuestionWithOptions qq1 = new QuestionWithOptions("c75a9caf-c4ff-4650-b070-8d98bec35441", "кто лучше?", list2);
        questionMap.put("c75a9caf-c4ff-4650-b070-8d98bec35441", qq1);
        correctAnswerId.put("c75a9caf-c4ff-4650-b070-8d98bec35441", "880ec87c-b627-49da-957d-785ebca2d172");
        questionScoreMap.put("c75a9caf-c4ff-4650-b070-8d98bec35441", DEFAULT_QUESTION_SCORE);



        answerQueue.addLast("c75a9caf-c4ff-4650-b070-8d98bec35441");
    }
    @Override
    public List<QuestionWithOptions> getAllQuestions() {
        return new ArrayList<>(questionMap.values());
    }

    @Override
    public QuestionWithOptions getQuestionById(final String id) {
        return questionMap.get(id);
    }

    @Override
    public QuestionWithOptions createQuestion(final QuestionWithOptions question) {
        QuestionWithOptions newQuestion = new QuestionWithOptions(
                question.getQuestionId(),
                question.getQuestionText(), question.getAnswersList()
        );
        questionMap.put(newQuestion.getQuestionId(), newQuestion);
        return newQuestion;

    }
    @Override
    public String getNextQuestionId(final String roomId, final int questionNumber) {
        return answerQueue.pop();
    }
    @Override
    public String getCorrectAnswerId(final String questionId) {
        return correctAnswerId.get(questionId);
    }
    @Override
    public Integer getQuestionScore(final String questionId) {
        return questionScoreMap.get(questionId);
    }

    @Override
    public String selectQuestions(final String roomId) {
        return "";
    }
}
