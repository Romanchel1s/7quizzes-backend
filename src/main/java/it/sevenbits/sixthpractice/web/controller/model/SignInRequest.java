package it.sevenbits.sixthpractice.web.controller.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Model class representing a sign-in request.
 */
public class SignInRequest {
    private final String email;
    private final String password;

    /**
     * Constructs a new SignInRequest with the specified email and password.
     *
     * @param email    The email address of the user.
     * @param password The password of the user.
     */
    @JsonCreator
    public SignInRequest(@JsonProperty("email") final String email, @JsonProperty("password") final String password) {
        this.email = email;
        this.password = password;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
}
