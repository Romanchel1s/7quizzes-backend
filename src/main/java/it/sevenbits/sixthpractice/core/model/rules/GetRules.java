package it.sevenbits.sixthpractice.core.model.rules;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents the rules response.
 */
public class GetRules {
    private String rules;

    /**
     * Constructs a new GetRules object with the specified rules.
     *
     * @param rules The rules string.
     */
    public GetRules(@JsonProperty("rules") final String rules) {
        this.rules = rules;
    }

    public String getRules() {
        return rules;
    }
}
