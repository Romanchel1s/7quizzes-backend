package it.sevenbits.sixthpractice.web.controller.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.repository.tokens.TokenRepository;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.core.service.login.LoginFailedException;
import it.sevenbits.sixthpractice.web.controller.model.RefreshToken;
import it.sevenbits.sixthpractice.web.controller.model.Token;
import it.sevenbits.sixthpractice.web.controller.users.BodyLoginController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;

import java.time.Instant;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * Service to generate and parse JWT tokens.
 */
public class JsonWebTokenService implements JwtTokenService {

    private static final Logger LOGGER = LoggerFactory.getLogger(BodyLoginController.class);

    private final JwtSettings settings;
    private static final String ROLES = "roles";
    private final UserRepository userRepository;
    private final TokenRepository tokenRepository;
    /**
     * Constructs a new JsonWebTokenService with the specified JWT settings.
     *
     * @param userRepository The repository used for user management.
     * @param settings The settings used for JWT token handling.
     * @param tokenRepository The repository used for token management.
     */
    public JsonWebTokenService(final JwtSettings settings, final UserRepository userRepository,
                               final TokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.settings = settings;
        this.tokenRepository = tokenRepository;
    }

    @Override
    public String createToken(final User user) {

        Instant now = Instant.now();

        Claims claims = Jwts.claims()
                .setIssuer(settings.getTokenIssuer())
                .setIssuedAt(Date.from(now))
                .setSubject(user.getEmail())
                .setExpiration(Date.from(now.plus(settings.getTokenExpiredIn())));
        claims.put(ROLES, user.getRoles());

        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, settings.getTokenSigningKey())
                .compact();
    }

    @Override
    public String createRefreshToken(final User user) {

        Instant now = Instant.now();

        Claims claims = Jwts.claims()
                .setIssuer(settings.getTokenIssuer())
                .setIssuedAt(Date.from(now))
                .setSubject(user.getEmail())
                .setExpiration(Date.from(now.plus(settings.getRefreshTokenExpiredIn())));
        claims.put(ROLES, user.getRoles());

        String token = Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, settings.getTokenSigningKey())
                .compact();

        try {
            tokenRepository.createRefreshToken(user.getEmail(), token);
        } catch (DuplicateKeyException e) {
            tokenRepository.updateRefreshToken(user.getEmail(), token);
        }

        return token;
    }

    @Override
    @SuppressWarnings("unchecked")
    public UserCredentials parseToken(final String token) {

        Jws<Claims> claims = Jwts.parser().setSigningKey(settings.getTokenSigningKey()).parseClaimsJws(token);

        String subject = claims.getBody().getSubject();
        List<String> roles = claims.getBody().get(ROLES, List.class);

        return new UserCredentialsImpl(subject, Collections.unmodifiableList(roles));
    }

    @Override
    public boolean validateToken(final String token) {
        try {
            Jwts.parser().setSigningKey(settings.getTokenSigningKey()).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            LOGGER.info(e.getMessage());
            return false;
        }
    }

    @Override
    public String getSubjectFromToken(final String token) {
        Jws<Claims> claims = Jwts.parser().setSigningKey(settings.getTokenSigningKey()).parseClaimsJws(token);
        return claims.getBody().getSubject();
    }

    @Override
    public boolean isTokenExpired(final String token) {
        try {
            Jws<Claims> claims = Jwts.parser().setSigningKey(settings.getTokenSigningKey()).parseClaimsJws(token);
            Date expiration = claims.getBody().getExpiration();
            return expiration.before(new Date());
        } catch (Exception e) {
            return true; // Если токен недействителен, считаем его истекшим
        }
    }

    @Override
    public Token refreshAccessToken(final RefreshToken refreshToken) {
        if (!validateToken(refreshToken.getRefreshToken())) {
            throw new LoginFailedException("Invalid refresh token");
        }

        if (isTokenExpired(refreshToken.getRefreshToken())) {
            throw new LoginFailedException("Refresh token expired");
        }

        String email = getSubjectFromToken(refreshToken.getRefreshToken());

        if (!tokenRepository.getCurrentRefreshToken(email).equals(refreshToken.getRefreshToken())) {
            throw new LoginFailedException("Invalid refresh token");
        }



        User user = userRepository.findByUserEmail(email);
        if (user == null) {
            throw new LoginFailedException("Invalid user");
        }


        String newAccessToken = createToken(user);
        String newRefreshToken = createRefreshToken(user);

        try {
            tokenRepository.createRefreshToken(user.getEmail(), newRefreshToken);
        } catch (DuplicateKeyException e) {
            tokenRepository.updateRefreshToken(user.getEmail(), newRefreshToken);
        }

        return new Token(newAccessToken, newRefreshToken);
    }

}

