package it.sevenbits.sixthpractice.web.controller.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SignUpRequest {

    private final String name;
    private final String password;
    private final String email;
    @JsonCreator
    public SignUpRequest(@JsonProperty("name") String name, @JsonProperty("password") String password, @JsonProperty("email") String email) {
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
