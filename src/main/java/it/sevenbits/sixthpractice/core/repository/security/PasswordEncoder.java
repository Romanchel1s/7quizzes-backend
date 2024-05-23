package it.sevenbits.sixthpractice.core.repository.security;

/**
 * Interface for encoding and matching passwords.
 */
public interface PasswordEncoder {

    /**
     * Checks the entered password matches with the hashed password
     * @param plainPassword the entered plain text password
     * @param hashedPassword the stored hashed password
     * @return true if the password matches with the hash
     */
    boolean matches(String plainPassword, String hashedPassword);
    /**
     * Encodes the plain text password into a hashed format.
     *
     * @param plainPassword The plain text password to be encoded.
     * @return The hashed password.
     */
    String encode(String plainPassword);
}

