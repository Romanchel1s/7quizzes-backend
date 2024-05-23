package it.sevenbits.sixthpractice.web.controller.users;

import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.web.controller.model.GetUserResponse;
import it.sevenbits.sixthpractice.web.controller.security.AuthRoleRequired;
import it.sevenbits.sixthpractice.web.controller.security.UserCredentials;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Controller to display the current user.
 */
@Controller
@RequestMapping("/whoami")
public class WhoamiController {
    private final UserRepository usersRepository;
    /**
     * Constructs a new WhoamiController with the provided UserRepository.
     *
     * @param usersRepository The repository for managing user data.
     */
    public WhoamiController(final UserRepository usersRepository) {
        this.usersRepository = usersRepository;
    }
    /**
     * Retrieves information about the currently authenticated user.
     *
     * @param userCredentials The credentials of the authenticated user.
     * @return ResponseEntity containing the GetUserResponse object for the authenticated user.
     */
    @GetMapping
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<GetUserResponse> get(
            final UserCredentials userCredentials
    ) {
        GetUserResponse user = usersRepository.getUserInfoByEmail(userCredentials.getEmail());
        return ResponseEntity.ok(user);
    }

}

