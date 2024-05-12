package it.sevenbits.sixthpractice.web.controller.users;

import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.service.registration.IRegistrationService;
import it.sevenbits.sixthpractice.web.controller.model.SignUpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Performs registration action.
 */
@Controller
@RequestMapping("/signup")
public class RegistrationController {
    private final IRegistrationService registrationService;

    public RegistrationController(final IRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    @ResponseBody
    public ResponseEntity<?> create(@RequestBody SignUpRequest signUpRequest) {
        User user = registrationService.register(signUpRequest);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
