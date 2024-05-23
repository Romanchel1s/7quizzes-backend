package it.sevenbits.sixthpractice.core.service.login;

import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.repository.security.PasswordEncoder;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.web.controller.model.SignInRequest;
import org.springframework.stereotype.Service;

/**
 * Service class for user login.
 */
@Service
public class LoginService {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    /**
     * Constructs a new LoginService with the provided UserRepository and PasswordEncoder.
     *
     * @param users           The UserRepository for accessing user data.
     * @param passwordEncoder The PasswordEncoder for encoding passwords.
     */
    public LoginService(final UserRepository users, final PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Performs user login with the provided sign-in request.
     *
     * @param signInRequest The sign-in request containing user credentials.
     * @return The authenticated user.
     * @throws LoginFailedException if login fails due to invalid credentials.
     */
    public User login(final SignInRequest signInRequest) {
        User user = users.findByUserEmail(signInRequest.getEmail());

        if (user == null) {
            throw new LoginFailedException("User not found");
        }



        if (!passwordEncoder.matches(signInRequest.getPassword(), user.getPassword())) {
            throw new LoginFailedException("Wrong password");
        }
        return new User(user.getEmail(), user.getRoles());
    }

}

