package it.sevenbits.sixthpractice.core.service.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.games.StartGameRequest;
import it.sevenbits.sixthpractice.core.model.questions.Question;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.repository.rooms.RoomRepository;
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
    private final RoomRepository roomRepository;
    private final QuestionRepository questionRepository;
    private final Dictionary<String, Integer> playerScores; // <playerId, score>
    /**
     * Constructs a SimpleGameService with the specified repositories.
     *
     * @param roomRepository   The repository for managing game rooms.
     * @param questionRepository   The repository for managing questions.
     */
    public SimpleGameService(final RoomRepository roomRepository, final QuestionRepository questionRepository) {
        this.roomRepository = roomRepository;
        this.questionRepository = questionRepository;
        this.playerScores = new Hashtable<>();
    }
    @Override
    public Question startGame(final String roomId, final StartGameRequest startGameRequest) {
        questionRepository.selectQuestions(roomId);
        playerScores.put(roomId, 0);
        Question firstQuestion = new Question(questionRepository.getNextQuestionId(roomId));
        return firstQuestion;
    }

    @Override
    public GameStatus getGameStatus(final String roomId) {
        return null;
    }

}
