package it.sevenbits.sixthpractice.web.controller.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Model to send token.
 */
public class Token {

    private final String token;

    /**
     * Constructs a new Token with the specified access token.
     *
     * @param token The access token.
     */
    @JsonCreator
    public Token(@JsonProperty("accessToken") final String token) {
        this.token = token;
    }

    /**
     * Retrieves the access token.
     *
     * @return The access token.
     */
    public String getToken() {
        return token;
    }

}
