package it.sevenbits.sixthpractice.config;

import it.sevenbits.sixthpractice.core.repository.security.BCryptPasswordEncoder;
import it.sevenbits.sixthpractice.core.repository.security.PasswordEncoder;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.core.service.registration.IRegistrationService;
import it.sevenbits.sixthpractice.core.service.registration.RegistrationService;
import it.sevenbits.sixthpractice.web.controller.security.JsonWebTokenService;
import it.sevenbits.sixthpractice.web.controller.security.JwtSettings;
import it.sevenbits.sixthpractice.web.controller.security.JwtTokenService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public JwtTokenService jwtTokenService(final JwtSettings settings) {
        return new JsonWebTokenService(settings);
    }
    @Bean
    public IRegistrationService registrationService(final PasswordEncoder passwordEncoder, final UserRepository usersRepository) {
        return new RegistrationService(usersRepository, passwordEncoder);
    }

}
