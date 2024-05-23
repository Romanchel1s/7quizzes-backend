package it.sevenbits.sixthpractice.core.model.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Represents a user entity.
 */
public class User {
    @JsonProperty("email")
    private final String email;

    @JsonProperty("roles")
    private final List<String> roles;

    @JsonIgnore
    private final String password;

    /**
     * Constructs a new User with the specified email, password, and roles.
     *
     * @param email    The email address of the user.
     * @param password The password of the user.
     * @param roles    The roles assigned to the user.
     */
    public User(final String email, final String password, final List<String> roles) {
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    /**
     * Constructs a new User with the specified email and roles.
     *
     * @param username The email address of the user.
     * @param roles    The roles assigned to the user.
     */
    @JsonCreator
    public User(final String username, final List<String> roles) {
        this.email = username;
        this.password = null;
        this.roles = roles;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public List<String> getRoles() {
        return roles;
    }

}
