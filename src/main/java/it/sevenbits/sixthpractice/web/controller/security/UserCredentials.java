package it.sevenbits.sixthpractice.web.controller.security;

import java.util.Set;

public interface UserCredentials {

    String getEmail();
    Set<String> getRoles();

}

