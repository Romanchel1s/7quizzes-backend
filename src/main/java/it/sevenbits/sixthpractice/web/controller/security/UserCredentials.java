package it.sevenbits.sixthpractice.web.controller.security;

import java.util.Set;
/**
 * Represents user credentials containing information such as email and roles.
 */
public interface UserCredentials {
    /**
     * Retrieves the email associated with the user credentials.
     *
     * @return The email address of the user.
     */
    String getEmail();
    /**
     * Retrieves the roles assigned to the user.
     *
     * @return A set containing the roles of the user.
     */
    Set<String> getRoles();

}

