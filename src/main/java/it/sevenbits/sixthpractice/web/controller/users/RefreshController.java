package it.sevenbits.sixthpractice.web.controller.users;

import it.sevenbits.sixthpractice.core.repository.users.UserRepository;
import it.sevenbits.sixthpractice.core.service.login.LoginFailedException;
import it.sevenbits.sixthpractice.core.service.login.LoginService;
import it.sevenbits.sixthpractice.web.controller.model.RefreshToken;
import it.sevenbits.sixthpractice.web.controller.model.Token;
import it.sevenbits.sixthpractice.web.controller.security.JwtTokenService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


/**
 * Performs login action.
 */
@Controller
@RequestMapping("/refresh")
public class RefreshController {

    private final LoginService loginService;
    private final JwtTokenService tokenService;
    private static final Logger LOGGER = LoggerFactory.getLogger(BodyLoginController.class);
    private final UserRepository userRepository;


    /**
     * Constructs a new BodyLoginController with the provided LoginService and JwtTokenService.
     *
     * @param loginService The service for user login authentication.
     * @param tokenService The service for JWT token generation.
     * @param userRepository The repository for user storage.
     */
    public RefreshController(final LoginService loginService, final JwtTokenService tokenService, final UserRepository userRepository) {
        this.loginService = loginService;
        this.tokenService = tokenService;
        this.userRepository = userRepository;
    }

    /**
     * Handles user sign-in requests.
     * @param refreshToken  The refresh token to use for refreshing the access token.
     * @return ResponseEntity containing the generated JWT token.
     */
    @PostMapping
    @ResponseBody
    public ResponseEntity<?> refreshAccessToken(@RequestBody final RefreshToken refreshToken) {
        try {
            Token tokens = tokenService.refreshAccessToken(refreshToken);
            return ResponseEntity.ok(tokens);
        } catch (LoginFailedException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}
