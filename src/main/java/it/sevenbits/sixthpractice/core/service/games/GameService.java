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
     * Retrieves a specific question with options for the specified room and question ID.
     *
     * @param roomId     The ID of the room where the game is being played.
     * @param questionId The ID of the question to retrieve.
     * @return The question along with its options for the specified ID.
     */
    QuestionWithOptions getQuestion(String roomId, String questionId);
    /**
     * Processes the player's answer to a specific question within the game.
     *
     * @param roomId     The ID of the room where the game is being played.
     * @param questionId The ID of the question being answered.
     * @param answer     The player's answer to the question.
     * @return The response indicating whether the answer was correct and additional information.
     */
    AnswerQuestionResponse answerQuestion(String roomId, String questionId, AnswerQuestionRequest answer);
    /**
     * Retrieves all questions with options for a given room.
     * @param roomId the ID of the room for which to retrieve questions
     * @return a list of QuestionWithOptions objects representing all questions for the given room
     * @throws SQLException if an error occurs while accessing the database
     */
    List<QuestionWithOptions> getAllQuestion(String roomId) throws SQLException;
    /**
     * Retrieves the game status for a given room.
     * @param roomId the ID of the room for which to retrieve the game status
     * @return the current GameStatus for the specified room, or null if no game is found
     */
    GameStatus getGameStatus(String roomId);
    IncorrectAnswerQuestionResponse incorrectAnswerQuestion(String roomId);
}
