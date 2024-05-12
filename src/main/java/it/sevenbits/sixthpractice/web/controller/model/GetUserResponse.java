package it.sevenbits.sixthpractice.web.controller.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Model class representing a response containing user information.
 */
public class GetUserResponse {
    private String playerId;
    private String name;
    private List<String> roles;

    /**
     * Constructs a new GetUserResponse with the specified player ID, name, and roles.
     *
     * @param playerId The player ID.
     * @param name     The name of the user.
     * @param roles    The roles assigned to the user.
     */
    @JsonCreator
    public GetUserResponse(@JsonProperty("playerId") final String playerId, @JsonProperty("name") final String name,
                           @JsonProperty("roles") final List<String> roles) {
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
