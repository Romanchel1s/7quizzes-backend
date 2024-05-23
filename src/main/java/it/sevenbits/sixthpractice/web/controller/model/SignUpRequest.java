package it.sevenbits.sixthpractice.web.controller.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Model class representing a sign-up request.
 */
public class SignUpRequest {

    private final String name;
    private final String password;
    private final String email;

    /**
     * Constructs a new SignUpRequest with the specified name, password, and email.
     *
     * @param name     The name of the user.
     * @param password The password for the user.
     * @param email    The email address of the user.
     */
    @JsonCreator
    public SignUpRequest(@JsonProperty("name") final String name, @JsonProperty("password") final String password,
                         @JsonProperty("email") final String email) {
        this.name = name;
        this.password = password;
        this.email = email;
    }
    public String getName() {
        return name;
    }
    public String getPassword() {
        return password;
    }
    public String getEmail() {
        return email;
    }
}
