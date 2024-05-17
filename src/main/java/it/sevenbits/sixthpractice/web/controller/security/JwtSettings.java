package it.sevenbits.sixthpractice.web.controller.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.time.Duration;

/**
 * Settings to the JWT token.
 */
@Component
public class JwtSettings {

    //TODO: add work with refresh token
    private final String tokenIssuer;
    private final String tokenSigningKey;
    private final int aTokenDuration;
    private final int rTokenDuration;

    /**
     * Constructs a new JwtSettings instance with the specified configuration properties.
     *
     * @param tokenIssuer      The issuer of the JWT tokens.
     * @param tokenSigningKey  The signing key used for JWT token validation.
     * @param aTokenDuration   The duration for which the access token is valid.
     * @param rTokenDuration   The duration for which the refresh token is valid.
     */
    public JwtSettings(@Value("${jwt.issuer}") final String tokenIssuer,
                       @Value("${jwt.signingKey}") final String tokenSigningKey,
                       @Value("${jwt.aTokenDuration}") final int aTokenDuration,
                       @Value("${jwt.rTokenDuration}") final int rTokenDuration) {
        this.tokenIssuer = tokenIssuer;
        this.tokenSigningKey = tokenSigningKey;
        this.aTokenDuration = aTokenDuration;
        this.rTokenDuration = rTokenDuration;
    }

    public String getTokenIssuer() {
        return tokenIssuer;
    }

    public byte[] getTokenSigningKey() {
        return tokenSigningKey.getBytes(StandardCharsets.UTF_8);
    }

    public Duration getTokenExpiredIn() {
        return Duration.ofMinutes(aTokenDuration);
    }
    public Duration getRefreshTokenExpiredIn() {
        return Duration.ofDays(rTokenDuration);
    }

}
