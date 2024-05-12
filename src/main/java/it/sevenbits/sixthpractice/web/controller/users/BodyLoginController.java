package it.sevenbits.sixthpractice.web.controller.users;

import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.core.service.login.LoginService;
import it.sevenbits.sixthpractice.web.controller.model.SignInRequest;
import it.sevenbits.sixthpractice.web.controller.model.Token;
import it.sevenbits.sixthpractice.web.controller.security.JwtTokenService;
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

    public BodyLoginController(final LoginService loginService, final JwtTokenService tokenService) {
        this.loginService = loginService;
        this.tokenService = tokenService;
    }

    @PostMapping
    @ResponseBody
    public Token create(@RequestBody SignInRequest signInRequest) {
        User user = loginService.login(signInRequest);
        String token = tokenService.createToken(user);
        return new Token(token);
    }

}

