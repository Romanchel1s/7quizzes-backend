package it.sevenbits.sixthpractice.core.service.login;

import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.repository.security.PasswordEncoder;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.web.controller.model.SignInRequest;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    public LoginService(UserRepository users, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    public User login(SignInRequest signInRequest) {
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

