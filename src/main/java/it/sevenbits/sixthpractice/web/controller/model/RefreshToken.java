package it.sevenbits.sixthpractice.web.controller.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Refresh token model
 */
public class RefreshToken {
    private final String refreshToken;

    /**
     * Constructs a new Token with the specified access token.
     *
     * @param refreshToken The refresh token.
     */
    @JsonCreator
    public RefreshToken(@JsonProperty("refreshToken") final String refreshToken) {
        this.refreshToken = refreshToken;
    }

    /**
     * Retrieves the refresh token.
     *
     * @return The refresh token.
     */
    public String getRefreshToken() {
        return refreshToken;
    }

}
