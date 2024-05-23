package it.sevenbits.sixthpractice.web.controller.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Model to send token.
 */
public class Token {

    private final String accessToken;
    private final String refreshToken;

    /**
     * Constructs a new Token with the specified access token.
     *
     * @param refreshToken The refresh token.
     * @param accessToken The access token.
     */
    @JsonCreator
    public Token(@JsonProperty("accessToken") final String accessToken, @JsonProperty("refreshToken") final String refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

    /**
     * Retrieves the access token.
     *
     * @return The access token.
     */
    public String getAccessToken() {
        return accessToken;
    }
    public String getRefreshToken() {
        return refreshToken;
    }

}
