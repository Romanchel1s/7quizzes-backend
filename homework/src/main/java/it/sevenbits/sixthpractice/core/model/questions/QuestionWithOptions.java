package it.sevenbits.sixthpractice.core.model.questions;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Objects;
/**
 * Represents a question along with its options for a game session.
 */
public class QuestionWithOptions {
    private String questionId;
    private String questionText;
    private List<QuestionAnswer> questionAnswerList;
    /**
     * Constructs a QuestionWithOptions object with the provided parameters.
     *
     * @param questionId         The ID of the question.
     * @param questionText       The text of the question.
     * @param questionAnswerList The list of answers/options for the question.
     */
    public QuestionWithOptions(
            @JsonProperty("questionId") final String questionId,
            @JsonProperty("questionText") final String questionText,
            @JsonProperty("questionAnswerList") final List<QuestionAnswer> questionAnswerList
    ) {
        this.questionAnswerList = questionAnswerList;
        this.questionId = questionId;
        this.questionText = questionText;
    }
    public String getQuestionId() {
        return questionId;
    }
    public String getQuestionText() {
        return questionText;
    }
    public List<QuestionAnswer> getAnswerQuestionRequest() {
        return  questionAnswerList;
    }
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        QuestionWithOptions that = (QuestionWithOptions) o;
        return Objects.equals(questionId, that.questionId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(questionId);
    }
}
