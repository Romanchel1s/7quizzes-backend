package it.sevenbits.sixthpractice.config;

import com.github.jknack.handlebars.Handlebars;
import it.sevenbits.sixthpractice.core.repository.security.BCryptPasswordEncoder;
import it.sevenbits.sixthpractice.core.repository.security.PasswordEncoder;
import it.sevenbits.sixthpractice.core.repository.tokens.TokenRepository;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.core.service.registration.IRegistrationService;
import it.sevenbits.sixthpractice.core.service.registration.RegistrationService;
import it.sevenbits.sixthpractice.web.controller.security.JsonWebTokenService;
import it.sevenbits.sixthpractice.web.controller.security.JwtSettings;
import it.sevenbits.sixthpractice.web.controller.security.JwtTokenService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;

/**
 * Configuration class for security-related settings.
 */
@Configuration
public class SecurityConfig {

    /**
     * Provides a bean for PasswordEncoder.
     *
     * @return The PasswordEncoder bean.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Provides a bean for JwtTokenService.
     *
     * @param settings The JwtSettings for token configuration.
     * @param userRepository The UserRepository for accessing user data
     * @param tokenRepository The TokenRepository for accessing token data
     * @return The JwtTokenService bean.
     */
    @Bean
    public JwtTokenService jwtTokenService(final JwtSettings settings, final UserRepository userRepository,
                                           final TokenRepository tokenRepository) {
        return new JsonWebTokenService(settings, userRepository, tokenRepository);
    }
    /**
     * Provides a bean for IRegistrationService.
     *
     * @param passwordEncoder    The PasswordEncoder for encoding passwords.
     * @param usersRepository    The UserRepository for accessing user data.
     * @param handlebars         The Handlebars template engine.
     * @param javaMailSender     The JavaMailSender for sending emails.
     * @return The IRegistrationService bean.
     */
    @Bean
    public IRegistrationService registrationService(final PasswordEncoder passwordEncoder,
                                                    final UserRepository usersRepository,
                                                    final Handlebars handlebars,
                                                    final JavaMailSender javaMailSender) {
        return new RegistrationService(usersRepository, passwordEncoder, handlebars, javaMailSender);
    }

}
