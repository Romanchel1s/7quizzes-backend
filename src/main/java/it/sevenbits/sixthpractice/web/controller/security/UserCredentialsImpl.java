package it.sevenbits.sixthpractice.web.controller.security;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
/**
 * Implementation of the {@link UserCredentials} interface.
 */
class UserCredentialsImpl implements UserCredentials {

    @JsonProperty("email")
    private final String email;

    @JsonProperty("roles")
    private final Set<String> roles;
    /**
     * Constructs a new instance of UserCredentialsImpl.
     *
     * @param email The email address of the user.
     * @param roles The roles assigned to the user.
     */
    @JsonCreator
    UserCredentialsImpl(final String email, final Collection<String> roles) {
        this.email = email;
        this.roles = Collections.unmodifiableSet(new LinkedHashSet<>(roles));
    }

    public String getEmail() {
        return email;
    }

    public Set<String> getRoles() {
        return roles;
    }

}
