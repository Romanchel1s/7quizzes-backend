package it.sevenbits.sixthpractice.core.model.games;

import com.fasterxml.jackson.annotation.JsonProperty;
import it.sevenbits.sixthpractice.core.model.players.PlayerScore;

import java.util.List;
/**
 * GameStatus represents the current status of a game.
 */
public class GameStatus {
    private String status;
    private String questionId;
    private int questionNumber;
    private int questionsCount;
    private List<PlayerScore> playersScore;
    private String startDateTime;
    private int timeLimit;
    /**
     * Constructs a GameStatus with the specified parameters.
     * @param status the current status of the game (e.g., "IN_PROGRESS", "FINISHED")
     * @param questionId the ID of the current question in the game
     * @param questionNumber the number of the current question in the game
     * @param questionsCount the total number of questions in the game
     * @param playersScore the list of player scores in the game
     * @param startDateTime the start date and time of the game
     * @param timeLimit the time limit for the game
     */
    public GameStatus(@JsonProperty("status") final String status,
                      @JsonProperty("questionId") final String questionId,
                      @JsonProperty("questionNumber") final int questionNumber,
                      @JsonProperty("questionsCount") final int questionsCount,
                      @JsonProperty("playersScore") final List<PlayerScore> playersScore,
                      @JsonProperty("startDateTime") final String startDateTime,
                      @JsonProperty("timeLimit") final int timeLimit) {
        this.status = status;
        this.questionId = questionId;
        this.questionNumber = questionNumber;
        this.questionsCount = questionsCount;
        this.playersScore = playersScore;
        this.startDateTime = startDateTime;
        this.timeLimit = timeLimit;
    }
    public String getStatus() {
        return status;
    }
    public String getQuestionId() {
        return questionId;
    }
    public int getQuestionNumber() {
        return questionNumber;
    }
    public int getQuestionsCount() {
        return questionsCount;
    }
    public List<PlayerScore> getPlayersScore() {
        return playersScore;
    }
    public String getStartDateTime() {
        return startDateTime;
    }
    public int getTimeLimit() {
        return timeLimit;
    }
}
