package it.sevenbits.sixthpractice.core.service.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.games.StartGameRequest;
import it.sevenbits.sixthpractice.core.model.questions.Question;

import it.sevenbits.sixthpractice.core.model.rooms.GetRoomResponse;
import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.repository.games.GameRepository;
import it.sevenbits.sixthpractice.core.repository.players.PlayerRepository;
import it.sevenbits.sixthpractice.core.repository.questions.QuestionRepository;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import org.springframework.scheduling.concurrent.ConcurrentTaskScheduler;

import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/**
 * TimeGameService is an implementation of the GameService interface designed to manage game
 * operations with a focus on timing and scheduling.
 */
public class TimeGameService implements GameService {
    private final ConcurrentTaskScheduler taskScheduler;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final QuestionRepository questionRepository;
    private final GameRepository gameRepository;
    private static final int NUMBER_OF_QUESTIONS = 4;
    private static final int MILLISECONDS = 30000;
    /**
     * Constructs a TimeGameService with the specified repositories.
     *
     * @param questionRepository   The repository for managing questions.
     * @param gameRepository   The repository for managing games.
     */
    public TimeGameService( final QuestionRepository questionRepository,
                           final GameRepository gameRepository, final RoomRepository roomRepository, UserRepository userRepository) {
        this.questionRepository = questionRepository;
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
        this.taskScheduler = new ConcurrentTaskScheduler(executor);
        this.gameRepository = gameRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
    }
    @Override
    public Question startGame(final String roomId, String email) {
        String ownerId = roomRepository.getRoom(roomId).getOwnerId();
        String playerId = userRepository.getUserInfoByEmail(email).getPlayerId();

        if (!ownerId.equals(playerId)) {
            throw new RuntimeException("You are not a part of this room");
        }
        questionRepository.selectQuestions(roomId);
        GameStatus gameStatus = gameRepository.getGameStatus(roomId);
        if (gameStatus.getStatus().equals("IN_PROGRESS")) {
            throw new RuntimeException("Game has already started");
        }
        gameRepository.changeGameStatus(roomId, "IN_PROGRESS");

        taskScheduler.schedule(
                () -> gameRepository.changeGameStatus(roomId, "FINISHED"),
                new Date(System.currentTimeMillis() + MILLISECONDS * NUMBER_OF_QUESTIONS) // Через 30*4 секунд
        );
        Question firstQuestion = new Question(questionRepository.getNextQuestionId(roomId));
        gameRepository.changeGameQuestion(roomId, firstQuestion.getQuestionId());
        gameRepository.updateQuestionNumber(roomId);
        return firstQuestion;
    }

    @Override
    public GameStatus getGameStatus(final String roomId) {
        return gameRepository.getGameStatus(roomId);
    }

}
