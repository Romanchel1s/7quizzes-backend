package it.sevenbits.sixthpractice.web.controller.users;

import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.service.registration.IRegistrationService;
import it.sevenbits.sixthpractice.web.controller.model.SignUpRequest;
import jakarta.mail.MessagingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;

/**
 * Performs registration action.
 */
@Controller
@RequestMapping("/signup")
public class RegistrationController {
    private final IRegistrationService registrationService;

    /**
     * Constructs a new RegistrationController with the provided IRegistrationService.
     *
     * @param registrationService The service for user registration.
     */
    public RegistrationController(final IRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    /**
     * Handles user registration requests.
     *
     * @param signUpRequest The sign-up request containing user information.
     * @return ResponseEntity indicating the success or failure of the registration process.
     * @throws IOException if registration fails due to an I/O error.
     * @throws MessagingException if registration fails due to an email error.
     */
    @PostMapping
    @ResponseBody
    public ResponseEntity<?> create(@RequestBody final SignUpRequest signUpRequest) throws MessagingException, IOException {
        User user = registrationService.register(signUpRequest);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
