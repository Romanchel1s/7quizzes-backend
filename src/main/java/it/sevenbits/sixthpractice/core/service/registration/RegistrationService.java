package it.sevenbits.sixthpractice.core.service.registration;



import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Template;
import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.repository.security.PasswordEncoder;
import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.web.controller.model.SignUpRequest;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementation of IRegistrationService for user registration.
 */
public class RegistrationService implements IRegistrationService {
    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final Handlebars handlebars;
    private final JavaMailSender javaMailSender;


    /**
     * Constructs a new RegistrationService with the provided UserRepository and PasswordEncoder.
     *
     * @param users           The UserRepository for accessing user data.
     * @param passwordEncoder The PasswordEncoder for encoding passwords.
     * @param handlebars      The Handlebars template engine
     * @param javaMailSender  The JavaMailSender for sending emails
     */
    public RegistrationService(final UserRepository users, final PasswordEncoder passwordEncoder,
                               final Handlebars handlebars, final JavaMailSender javaMailSender) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.handlebars = handlebars;
        this.javaMailSender = javaMailSender;
    }

    @Override
    public User register(final SignUpRequest signUpRequest) throws IOException, MessagingException {
        User user = users.findByUserEmail(signUpRequest.getEmail());

        if (user != null) {
            throw new RuntimeException();
        }
        String hashPassword = passwordEncoder.encode(signUpRequest.getPassword());
        List<String> roles = new ArrayList<>();
        roles.add("USER");
        User newUser = users.addUser(signUpRequest.getName(), hashPassword, roles, signUpRequest.getEmail());

        try {
            String compiledTemplate = compileTemplate(signUpRequest.getName(), "http://dev-purtov.7bits.it/");
            sendEmail(compiledTemplate, signUpRequest.getEmail());
            return newUser;
        } catch (MailSendException e) {
            return newUser;
        }
    }
    private String compileTemplate(final String login, final String link) throws IOException {
        Template template = handlebars.compile("template/registration");
        Map<String, Object> templateParams = new HashMap<>();
        templateParams.put("username", login);
        templateParams.put("link", link);
        return template.apply(templateParams);
    }
    private void sendEmail(final String compiledTemplate, final String email) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");
        helper.setFrom("noreply@example.com");
        helper.setTo(email);
        helper.setSubject("Registration letter");
        helper.setText(compiledTemplate, true);
        javaMailSender.send(mimeMessage);
    }
}

