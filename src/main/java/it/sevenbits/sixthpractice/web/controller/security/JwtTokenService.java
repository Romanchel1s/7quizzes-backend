package it.sevenbits.sixthpractice.web.controller.security;


import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.web.controller.model.RefreshToken;
import it.sevenbits.sixthpractice.web.controller.model.Token;

/**
 * Service interface for JWT (JSON Web Token) handling, including parsing and creation.
 */

public interface JwtTokenService {

    /**
     * Parses the token
     * @param token the token string to parse
     * @return authenticated data
     */
    UserCredentials parseToken(String token);

    /**
     * Creates new Token for user.
     * @param user contains User to be represented as token
     * @return signed token
     */
    String createToken(User user);
    /**
     * Creates a new refresh token for the specified user.
     *
     * @param user the user to be represented in the refresh token
     * @return the signed refresh token
     */
    String createRefreshToken(User user);
    /**
     * Validates the given JWT token to ensure it is properly signed and not expired.
     *
     * @param token the JWT token string to validate
     * @return {@code true} if the token is valid, {@code false} otherwise
     */
    boolean validateToken(String token);
    /**
     * Extracts the subject (typically the user's identifier) from the given JWT token.
     *
     * @param token the JWT token string to extract the subject from
     * @return the subject of the token
     */
    String getSubjectFromToken(String token);
    /**
     * Checks if the given JWT token is expired.
     *
     * @param token the JWT token string to check
     * @return {@code true} if the token is expired, {@code false} otherwise
     */
    boolean isTokenExpired(String token);
    /**
     * Generates a new access token using the provided refresh token.
     *
     * @param refreshToken the refresh token to use for generating a new access token
     * @return the new access token
     */
    Token refreshAccessToken(RefreshToken refreshToken);
}

