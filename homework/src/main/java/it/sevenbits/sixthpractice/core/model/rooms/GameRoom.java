package it.sevenbits.sixthpractice.core.model.rooms;
/**
 * Represents a game room where a game session can take place.
 */
public class GameRoom {
    private boolean isStarted;
    /**
     * Constructs a new GameRoom instance with the game not started.
     */
    public GameRoom() {
        isStarted = false;
    }
    /**
     * Starts the game in this room.
     */
    public void startGame() {
        isStarted = true;
    }
    /**
     * Checks if the game is currently active in this room.
     *
     * @return true if the game is active, false otherwise.
     */
    public boolean isAlive() {
        return isStarted;
    }
    /**
     * Stops the game in this room.
     */
    public void stopGame() {
        isStarted = false;
    }
}
