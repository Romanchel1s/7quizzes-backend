package it.sevenbits.sixthpractice.web.controller.users;

import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.service.login.LoginService;
import it.sevenbits.sixthpractice.web.controller.model.SignInRequest;
import it.sevenbits.sixthpractice.web.controller.model.Token;
import it.sevenbits.sixthpractice.web.controller.security.JwtTokenService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


/**
 * Performs login action.
 */
@Controller
@RequestMapping("/signin")
public class BodyLoginController {

    private final LoginService loginService;
    private final JwtTokenService tokenService;
    private static final Logger LOGGER = LoggerFactory.getLogger(BodyLoginController.class);

    /**
     * Constructs a new BodyLoginController with the provided LoginService and JwtTokenService.
     *
     * @param loginService The service for user login authentication.
     * @param tokenService The service for JWT token generation.
     */
    public BodyLoginController(final LoginService loginService, final JwtTokenService tokenService) {
        this.loginService = loginService;
        this.tokenService = tokenService;
    }

    /**
     * Handles user sign-in requests.
     *
     * @param signInRequest The sign-in request containing user credentials.
     * @return ResponseEntity containing the generated JWT token.
     */
    @PostMapping
    @ResponseBody
    public Token create(@RequestBody final SignInRequest signInRequest) {
        LOGGER.info("User authorized");
        User user = loginService.login(signInRequest);
        String token = tokenService.createToken(user);
        String refreshToken = tokenService.createRefreshToken(user);
        return new Token(token, refreshToken);
    }
}

