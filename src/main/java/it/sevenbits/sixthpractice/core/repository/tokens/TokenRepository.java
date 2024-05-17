package it.sevenbits.sixthpractice.core.repository.tokens;

public interface TokenRepository {

    String getCurrentRefreshToken(String email);
    String createRefreshToken(String email, String refreshToken);
    String updateRefreshToken(String email, String refreshToken);
}
