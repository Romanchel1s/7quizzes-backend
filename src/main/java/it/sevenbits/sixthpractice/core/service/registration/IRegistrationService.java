package it.sevenbits.sixthpractice.core.service.registration;


import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.web.controller.model.SignUpRequest;
import jakarta.mail.MessagingException;

import java.io.IOException;

/**
 * Service interface for user registration.
 */
public interface IRegistrationService {

    /**
     * Registers a new user with the provided sign-up request.
     *
     * @param signUpRequest The sign-up request containing user information.
     * @return The registered user.
     * @throws IOException if registration fails due to an I/O error.
     * @throws MessagingException if registration fails due to an email error.
     */
    User register(final SignUpRequest signUpRequest) throws IOException, MessagingException;
}

