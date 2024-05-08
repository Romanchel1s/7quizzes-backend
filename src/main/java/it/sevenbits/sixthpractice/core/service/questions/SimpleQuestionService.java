package it.sevenbits.sixthpractice.core.service.questions;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
import org.springframework.scheduling.concurrent.ConcurrentTaskScheduler;

import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class SimpleQuestionService implements QuestionService {
    private final PlayerRepository playerRepository;
    private final QuestionRepository questionRepository;
    private final GameRepository gameRepository;
    /**
     * Constructs a TimeGameService with the specified repositories.
     *
     * @param questionRepository   The repository for managing questions.
     * @param gameRepository   The repository for managing games.
     * @param playerRepository   The repository for managing players.
     */
    public SimpleQuestionService(final QuestionRepository questionRepository,
                           final GameRepository gameRepository, final PlayerRepository playerRepository) {
        this.questionRepository = questionRepository;
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
    }
    @Override
    public QuestionWithOptions getQuestion(final String roomId, final String questionId) {
        return questionRepository.getQuestionById(questionId);
    }

    @Override
    public AnswerQuestionResponse answerQuestion(final String roomId, final String questionId, final AnswerQuestionRequest answer) {
        String nextQuestionId = questionRepository.getNextQuestionId(roomId);
        String correctAnswerId = questionRepository.getCorrectAnswerId(questionId);
        GameStatus currentStatus = gameRepository.getGameStatus(roomId);
        int score = playerRepository.getPlayerScore(answer.getPlayerId());
        int questionScore = questionRepository.getQuestionScore(questionId);
        if (correctAnswerId.equals(answer.getAnswerId())) {
            score += questionScore;
            playerRepository.updatePlayerScore(answer.getPlayerId(), score);
        }

        if (currentStatus.getQuestionNumber() == currentStatus.getQuestionsCount()) {
            gameRepository.changeGameStatus(roomId, "FINISHED");
        }

        gameRepository.updateQuestionNumber(roomId);
        gameRepository.changeGameQuestion(roomId, nextQuestionId);
        return new AnswerQuestionResponse(correctAnswerId, nextQuestionId, score, questionScore);
    }

    @Override
    public List<QuestionWithOptions> getAllQuestion(final String roomId) throws SQLException {
        return questionRepository.getAllQuestions();
    }
    @Override
    public IncorrectAnswerQuestionResponse incorrectAnswerQuestion(final String roomId) {
        return gameRepository.incorrectAnswerQuestion(roomId);
    }
}
