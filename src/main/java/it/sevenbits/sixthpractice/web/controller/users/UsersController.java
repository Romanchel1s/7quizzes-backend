package it.sevenbits.sixthpractice.web.controller.users;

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

/**
 * Controller to list users.
 */
@Controller
@RequestMapping("/users")
public class UsersController {

    private final UserRepository usersRepository;
    /**
     * Constructs a new UsersController with the provided UserRepository.
     *
     * @param usersRepository The repository for managing user data.
     */
    public UsersController(final UserRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    /**
     * Retrieves all users.
     *
     * @return ResponseEntity containing a list of GetUserResponse objects.
     */
    @GetMapping
    @ResponseBody
    @AuthRoleRequired("ADMIN")
    public ResponseEntity<List<GetUserResponse>> getAllUsers() {
        return ResponseEntity.ok(usersRepository.findAll());
    }

    /**
     * Retrieves user information by ID.
     *
     * @param id The ID of the user to retrieve.
     * @return ResponseEntity containing the GetUserResponse object for the specified user ID.
     */
    @GetMapping(value = "/{id}")
    @ResponseBody
    @AuthRoleRequired("ADMIN")
    public ResponseEntity<GetUserResponse> getUserInfo(@PathVariable("id") final String id) {
        GetUserResponse user = usersRepository.getUserInfoById(id);
        return ResponseEntity.ok(user);
    }
}
