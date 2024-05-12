package it.sevenbits.sixthpractice.web.controller.security;


import it.sevenbits.sixthpractice.core.model.users.User;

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

}

