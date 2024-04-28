package it.sevenbits.sixthpractice.core.repository.players;

public interface PlayerRepository {
    void updatePlayerScore(String playerId, int score);
    int getPlayerScore(String playerId);
}
