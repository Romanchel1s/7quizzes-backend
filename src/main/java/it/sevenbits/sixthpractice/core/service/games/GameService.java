package it.sevenbits.sixthpractice.core.service.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.games.StartGameRequest;
import it.sevenbits.sixthpractice.core.model.questions.Question;
import it.sevenbits.sixthpractice.core.model.questions.QuestionWithOptions;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionResponse;
import it.sevenbits.sixthpractice.core.model.questions.AnswerQuestionRequest;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;

import java.sql.SQLException;
import java.util.List;

/**
 * Interface defining operations for managing game sessions and gameplay logic.
 * This service provides methods for starting a game, retrieving questions, and answering questions.
 */
public interface GameService {
    /**
     * Starts a new game session within the specified room.
     *
     * @param roomId The ID of the room where the game will be started.
     * @param startGameRequest The request containing information about the game.
     * @return The first question to be presented in the game.
     */
    Question startGame(String roomId, StartGameRequest startGameRequest);
    /**
     * Retrieves the game status for a given room.
     * @param roomId the ID of the room for which to retrieve the game status
     * @return the current GameStatus for the specified room, or null if no game is found
     */
    GameStatus getGameStatus(String roomId);
}
