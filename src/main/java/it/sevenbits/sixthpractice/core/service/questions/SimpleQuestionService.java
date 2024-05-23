package it.sevenbits.sixthpractice.core.service.questions;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;

import java.sql.SQLException;
import java.util.List;

/**
 * Implementation of QuestionService providing basic question-related operations.
 */
public class SimpleQuestionService implements QuestionService {
    private final PlayerRepository playerRepository;
    private final QuestionRepository questionRepository;
    private final GameRepository gameRepository;
    private final UserRepository userRepository;
    /**
     * Constructs a TimeGameService with the specified repositories.
     *
     * @param questionRepository   The repository for managing questions.
     * @param gameRepository   The repository for managing games.
     * @param playerRepository   The repository for managing players.
     * @param userRepository   The repository for managing users.
     */
    public SimpleQuestionService(final QuestionRepository questionRepository,
                           final GameRepository gameRepository, final PlayerRepository playerRepository,
                                 final UserRepository userRepository) {
        this.questionRepository = questionRepository;
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
        this.userRepository = userRepository;
    }
    @Override
    public QuestionWithOptions getQuestion(final String roomId, final String questionId) {
        GameStatus currentStatus = gameRepository.getGameStatus(roomId);
        if (currentStatus.getStatus().equals("FINISHED")) {
            throw new RuntimeException("Game is finished");
        }
        return questionRepository.getQuestionById(questionId);
    }

    @Override
    public AnswerQuestionResponse answerQuestion(final String roomId, final String questionId,
                                                 final AnswerQuestionRequest answer, final String email) {
        String playerId = userRepository.getUserInfoByEmail(email).getPlayerId();
        int questionNumber = playerRepository.getPlayerQuestionNumber(playerId);
        String nextQuestionId = questionRepository.getNextQuestionId(roomId, questionNumber + 1);
        String correctAnswerId = questionRepository.getCorrectAnswerId(questionId);
        GameStatus currentStatus = gameRepository.getGameStatus(roomId);
        int score = playerRepository.getPlayerScore(playerId);
        int questionScore = questionRepository.getQuestionScore(questionId);
        if (correctAnswerId.equals(answer.getAnswerId())) {
            score += questionScore;
            playerRepository.updatePlayerScore(playerId, score);
        }

        if (currentStatus.getQuestionNumber() == currentStatus.getQuestionsCount()) {
            playerRepository.updatePlayerScore(playerId, 0);
            gameRepository.changeGameStatus(roomId, "FINISHED");
        }

        gameRepository.updateQuestionNumber(roomId);
        gameRepository.changeGameQuestion(roomId, nextQuestionId);
        playerRepository.updatePlayerQuestionNumber(playerId, questionNumber + 1);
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
