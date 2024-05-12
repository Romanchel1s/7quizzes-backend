package it.sevenbits.sixthpractice.core.service.registration;



import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.repository.security.PasswordEncoder;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.web.controller.model.SignUpRequest;

import java.util.ArrayList;
import java.util.List;

public class RegistrationService implements IRegistrationService {
    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(final UserRepository users, final PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(SignUpRequest signUpRequest) {
        User user = users.findByUserEmail(signUpRequest.getEmail());

        if (user != null) {
            throw new RuntimeException();
        }

            String hashPassword = passwordEncoder.encode(signUpRequest.getPassword());
            List<String> roles = new ArrayList<>();
            roles.add("USER");
            User newUser = users.addUser(signUpRequest.getName(), hashPassword, roles, signUpRequest.getEmail());
            return newUser;
    }
}

