package it.sevenbits.sixthpractice.web.controller.users;

import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.web.controller.model.GetUserResponse;
import it.sevenbits.sixthpractice.web.controller.security.AuthRoleRequired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Optional;

/**
 * Controller to list users.
 */
@Controller
@RequestMapping("/users")
public class UsersController {

    private final UserRepository usersRepository;

    public UsersController(UserRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @GetMapping
    @ResponseBody
    @AuthRoleRequired("ADMIN")
    public ResponseEntity<List<GetUserResponse>> getAllUsers() {
        return ResponseEntity.ok(usersRepository.findAll());
    }

    @GetMapping(value = "/{id}")
    @ResponseBody
    @AuthRoleRequired("ADMIN")
    public ResponseEntity<GetUserResponse> getUserInfo(final @PathVariable("id") String id) {
        GetUserResponse user = usersRepository.getUserInfoById(id);
        return ResponseEntity.ok(user);
    }
}
