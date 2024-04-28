package it.sevenbits.sixthpractice.core.repository.games;

import it.sevenbits.sixthpractice.core.model.games.GameStatus;

public interface GameRepository {
    void createGame(String roomId, String questionId);
    GameStatus getGameStatus(String roomId);
    void changeGameStatus(String roomId, String status);
    void updateQuestionNumber(String roomId);
}
