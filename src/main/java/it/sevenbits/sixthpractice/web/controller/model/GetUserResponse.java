package it.sevenbits.sixthpractice.web.controller.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class GetUserResponse {
    private String playerId;
    private String name;
    private List<String> roles;

    @JsonCreator
    public GetUserResponse(@JsonProperty("playerId") String playerId, @JsonProperty("name") String name, @JsonProperty("roles") List<String> roles) {
        this.playerId = playerId;
        this.name = name;
        this.roles = roles;
    }
    public String getPlayerId() {
        return playerId;
    }
    public String getName() {
        return name;
    }
    public List<String> getRoles() {
        return roles;
    }
}
