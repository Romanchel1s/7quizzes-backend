package it.sevenbits.sixthpractice.core.service.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.games.StartGameRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.Question;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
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

public class TimeGameService implements GameService {
    private final ConcurrentTaskScheduler taskScheduler;
    private final PlayerRepository playerRepository;
    private final RoomRepository roomRepository;
    private final QuestionRepository questionRepository;
    private final GameRepository gameRepository;
    /**
     * Constructs a TimeGameService with the specified repositories.
     *
     * @param roomRepository   The repository for managing game rooms.
     * @param questionRepository   The repository for managing questions.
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
    public Question startGame(String roomId, StartGameRequest startGameRequest) {
        questionRepository.selectQuestions(roomId);
        gameRepository.changeGameStatus(roomId, "IN_PROGRESS");

        taskScheduler.schedule(
                () -> gameRepository.changeGameStatus(roomId, "FINISHED"),
                new Date(System.currentTimeMillis() + 30000*4) // Через 30*4 секунд
        );
        Question firstQuestion = new Question(questionRepository.getNextQuestionId(roomId));
        gameRepository.updateQuestionNumber(roomId);
        return firstQuestion;
    }

    @Override
    public QuestionWithOptions getQuestion(String roomId, String questionId) {
        return questionRepository.getQuestionById(questionId);
    }

    @Override
    public AnswerQuestionResponse answerQuestion(String roomId, String questionId, AnswerQuestionRequest answer) {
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
        return new AnswerQuestionResponse(correctAnswerId, nextQuestionId, score, questionScore);
    }

    @Override
    public List<QuestionWithOptions> getAllQuestion(String roomId) throws SQLException {
        return questionRepository.getAllQuestions();
    }

    @Override
    public GameStatus getGameStatus(String roomId) {
        return gameRepository.getGameStatus(roomId);
    }
}
