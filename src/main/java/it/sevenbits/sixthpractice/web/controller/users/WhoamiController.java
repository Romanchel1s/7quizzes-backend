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

    public WhoamiController(UserRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @GetMapping
    @ResponseBody
    @AuthRoleRequired("USER")
    public ResponseEntity<GetUserResponse> get(
            UserCredentials userCredentials
    ) {
        GetUserResponse user = usersRepository.getUserInfoByEmail(userCredentials.getEmail());
        return ResponseEntity.ok(user);
    }

}

