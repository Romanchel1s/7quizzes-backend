package it.sevenbits.sixthpractice.core.service.games;

import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.Question;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.core.repository.games.GameRoomRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;

import java.sql.SQLException;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

/**
 * Implementation of the {@link GameService} interface providing basic game logic.
 * This service manages game sessions, retrieves questions, and processes player answers.
 */
public class SimpleGameService implements GameService {
    private final GameRoomRepository gameRoomRepository;
    private final QuestionRepository questionRepository;
    private final Dictionary<String, Integer> playerScores; // <playerId, score>
    /**
     * Constructs a SimpleGameService with the specified repositories.
     *
     * @param gameRoomRepository   The repository for managing game rooms.
     * @param questionRepository   The repository for managing questions.
     */
    public SimpleGameService(final GameRoomRepository gameRoomRepository, final QuestionRepository questionRepository) {
        this.gameRoomRepository = gameRoomRepository;
        this.questionRepository = questionRepository;
        this.playerScores = new Hashtable<>();
    }
    @Override
    public Question startGame(final String roomId) {
        gameRoomRepository.createRoom();
        questionRepository.createGame(roomId);
        playerScores.put(roomId, 0);
        Question firstQuestion = new Question(questionRepository.getNextQuestionId(roomId));
        return firstQuestion;
    }

    @Override
    public QuestionWithOptions getQuestion(final String roomId, final String questionId) {
        return questionRepository.getQuestionById(questionId);
    }

    @Override
    public AnswerQuestionResponse answerQuestion(final String roomId, final String questionId, final AnswerQuestionRequest answer) {
        String nextQuestionId = questionRepository.getNextQuestionId(roomId);
        String correctAnswerId = questionRepository.getCorrectAnswerId(questionId);
        int totalScore = playerScores.get(roomId);
        if (correctAnswerId.equals(answer.getAnswerId())) {
            totalScore += questionRepository.getQuestionScore(questionId);
            playerScores.put(roomId, totalScore);
        }
        return new AnswerQuestionResponse(correctAnswerId, nextQuestionId, totalScore, questionRepository.getQuestionScore(questionId));
    }
    @Override
    public List<QuestionWithOptions> getAllQuestion(final String roomId) throws SQLException {
        return questionRepository.getAllQuestions();
    }
}
