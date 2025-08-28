package it.sevenbits.sixthpractice.core.repository.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;
import it.sevenbits.sixthpractice.core.model.questions.IncorrectAnswerQuestionResponse;

/**
 * The GameRepository interface defines operations for managing games in a data store.
 * It provides methods for creating games, retrieving game status, changing game status,
 * and updating the current question number within a game.
 *
 * Implementations of this interface should handle data storage and retrieval for game-related operations.
 */
public interface GameRepository {
    /**
     * Creates a new game in the specified room with the given initial question ID.
     *
     * This method is responsible for initializing a new game in the data store. It is expected to create
     * a record in the appropriate table or collection and establish the initial question.
     *
     * @param roomId the ID of the room where the game is being created
     */
    void createGame(String roomId);
    /**
     * Retrieves the current game status for a given room.
     *
     * This method fetches the current status of the game associated with the specified room ID.
     * The status might include details such as the current question, the number of questions,
     * and the list of players in the game.
     *
     * @param roomId the ID of the room for which the game status is retrieved
     * @return the current GameStatus for the given room, or null if no game is found
     */
    GameStatus getGameStatus(String roomId);
    /**
     * Changes the status of the game for a specified room.
     *
     * This method updates the status of the game for the specified room ID. The new status
     * might be a predefined value such as "IN_PROGRESS", "FINISHED", etc.
     *
     * @param roomId the ID of the room for which the game status is being changed
     * @param status the new status to set for the game
     */
    void changeGameStatus(String roomId, String status);
    /**
     * Updates the current question number in the game for a specified room.
     *
     * This method is responsible for incrementing or updating the current question number for the game
     * in the specified room. This might be used to track progress within a game.
     *
     * @param roomId the ID of the room for which the question number is being updated
     */
    void updateQuestionNumber(String roomId);
    /**
     * Changes the current question in the game for a specified room.
     * @param roomId the ID of the room for which the question is being changed
     * @param questionId the ID of the new question
     */
    void changeGameQuestion(String roomId, String questionId);

    /**
     * Gets current question id
     * @param roomId the ID of the room
     * @return the ID of the current question
     */
    String getCurrentQuestionId(String roomId);

    /**
     * Incorrect answer
     * @param roomId the ID of the room
     * @return the response
     */
    IncorrectAnswerQuestionResponse incorrectAnswerQuestion(String roomId);
    /**
     * Sets the current time for the game in the specified room.
     *
     * @param roomId the ID of the room where the current time is to be set
     */
    void setCurrentTime(String roomId);
    /**
     * Finishes the game in the specified room.
     *
     * @param roomId the ID of the room where the game is to be finished
     */
    void finishGame(String roomId);

    /**
     * Starts the game in the specified room.
     * @param roomId the ID of the room where the game is to be started
     */
    void startGame(String roomId);
}
