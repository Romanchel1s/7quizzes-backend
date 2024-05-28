package it.sevenbits.sixthpractice.core.repository.players;

import it.sevenbits.sixthpractice.core.model.players.PlayerRoomInfo;

/**
 * The PlayerRepository interface defines operations for managing player-related data.
 *
 * This interface provides methods for updating and retrieving player scores. Implementations of
 * this interface should interact with a data store to persistently store and retrieve player information.
 */
public interface PlayerRepository {
    /**
     * Updates the score for a specific player.
     *
     * This method is used to update the score of a player based on their player ID. It can be used
     * to increase or decrease the player's score depending on the game logic.
     *
     * @param playerId the ID of the player whose score is being updated
     * @param score the new score to set for the player. It could represent an absolute value or
     *              an increment/decrement, depending on the implementation.
     */
    void updatePlayerScore(String playerId, int score);
    /**
     * Gets the current score for a specific player.
     *
     * This method retrieves the score of a player based on their player ID. It can be used to
     * get the current score during a game or for other game-related operations.
     *
     * @param playerId the ID of the player whose score is being retrieved
     * @return the current score of the specified player
     */
    int getPlayerScore(String playerId);
    /**
     * Retrieves the question number for the player with the specified player ID.
     *
     * @param playerId the ID of the player for whom to retrieve the question number
     * @return the question number of the player
     */
    int getPlayerQuestionNumber(String playerId);
    /**
     * Updates the question number for the player with the specified player ID.
     *
     * @param playerId the ID of the player for whom to update the question number
     * @param questionNumber the new question number to set for the player
     */
    void updatePlayerQuestionNumber(String playerId, int questionNumber);

    /**
     * Gets the room info for the player with the specified ID.
     * @param playerId the ID of the player
     * @return the player room info
     */
    PlayerRoomInfo getPlayerRoomInfo(final String playerId);
}
