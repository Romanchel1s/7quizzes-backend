package it.sevenbits.sixthpractice.core.repository.security;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Implementation of PasswordEncoder interface using BCrypt hashing algorithm.
 */
public class BCryptPasswordEncoder implements PasswordEncoder {

    @Override
    public boolean matches(final String plainPassword, final String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }

    @Override
    public String encode(final String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }
}

