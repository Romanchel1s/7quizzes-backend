package it.sevenbits.sixthpractice.core.service.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.games.StartGameRequest;
import it.sevenbits.sixthpractice.core.model.questions.Question;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
import org.springframework.scheduling.concurrent.ConcurrentTaskScheduler;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/**
 * TimeGameService is an implementation of the GameService interface designed to manage game
 * operations with a focus on timing and scheduling.
 */
public class TimeGameService implements GameService {
    private final ConcurrentTaskScheduler taskScheduler;
    private final PlayerRepository playerRepository;
    private final RoomRepository roomRepository;
    private final QuestionRepository questionRepository;
    private final GameRepository gameRepository;
    private static final int NUMBER_OF_QUESTIONS = 4;
    private static final int MILISECONDS = 30000;
    /**
     * Constructs a TimeGameService with the specified repositories.
     *
     * @param roomRepository   The repository for managing game rooms.
     * @param questionRepository   The repository for managing questions.
     * @param gameRepository   The repository for managing games.
     * @param playerRepository   The repository for managing players.
     */
    public TimeGameService(final RoomRepository roomRepository, final QuestionRepository questionRepository,
                           final GameRepository gameRepository, final PlayerRepository playerRepository) {
        this.roomRepository = roomRepository;
        this.questionRepository = questionRepository;
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
        this.taskScheduler = new ConcurrentTaskScheduler(executor);
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
    }
    @Override
    public Question startGame(final String roomId, final StartGameRequest startGameRequest) {
        questionRepository.selectQuestions(roomId);
        GameStatus gameStatus = gameRepository.getGameStatus(roomId);
        if (gameStatus.getStatus().equals("IN_PROGRESS")) {
            throw new RuntimeException("Game has already started");
        }
        gameRepository.changeGameStatus(roomId, "IN_PROGRESS");

        taskScheduler.schedule(
                () -> gameRepository.changeGameStatus(roomId, "FINISHED"),
                new Date(System.currentTimeMillis() + MILISECONDS * NUMBER_OF_QUESTIONS) // Через 30*4 секунд
        );
        Question firstQuestion = new Question(questionRepository.getNextQuestionId(roomId));
        gameRepository.changeGameQuestion(roomId, firstQuestion.getQuestionId());
        gameRepository.updateQuestionNumber(roomId);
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
    public GameStatus getGameStatus(final String roomId) {
        return gameRepository.getGameStatus(roomId);
    }

    @Override
    public IncorrectAnswerQuestionResponse incorrectAnswerQuestion(final String roomId) {
        return gameRepository.incorrectAnswerQuestion(roomId);
    }
}
