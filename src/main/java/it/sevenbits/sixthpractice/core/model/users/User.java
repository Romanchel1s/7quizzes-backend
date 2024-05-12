package it.sevenbits.sixthpractice.core.model.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class User {
    @JsonProperty("email")
    private final String email;

    @JsonProperty("roles")
    private final List<String> roles;

    @JsonIgnore
    private final String password;

    public User(String email, String password, List<String> roles) {
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    @JsonCreator
    public User(String username, List<String> roles) {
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
