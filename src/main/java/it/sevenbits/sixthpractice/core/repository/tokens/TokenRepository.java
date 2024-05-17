package it.sevenbits.sixthpractice.core.repository.tokens;

/**
 * Repository interface for handling refresh token storage and retrieval operations.
 */
public interface TokenRepository {

    /**
     * Retrieves the current refresh token associated with the specified email.
     *
     * @param email the email address of the user
     * @return the current refresh token
     */
    String getCurrentRefreshToken(String email);
    /**
     * Creates and stores a new refresh token for the specified email.
     *
     * @param email the email address of the user
     * @param refreshToken the new refresh token to be associated with the email
     * @return the newly created refresh token
     */
    String createRefreshToken(String email, String refreshToken);
    /**
     * Updates the refresh token for the specified email.
     *
     * @param email the email address of the user
     * @param refreshToken the new refresh token to replace the existing one
     * @return the updated refresh token
     */
    String updateRefreshToken(String email, String refreshToken);
}
