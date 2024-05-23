package it.sevenbits.sixthpractice.config;

import it.sevenbits.sixthpractice.web.controller.security.JwtAuthInterceptor;
import it.sevenbits.sixthpractice.web.controller.security.JwtTokenService;
import it.sevenbits.sixthpractice.web.controller.security.UserCredentialsResolver;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * Configuration class for web-related settings.
 */
@Configuration
public class WebConfiguration implements WebMvcConfigurer {

    private final JwtTokenService jwtTokenService;

    /**
     * Constructs a new WebConfiguration with the specified JwtTokenService.
     *
     * @param jwtTokenService The JwtTokenService for token management.
     */
    public WebConfiguration(
            final JwtTokenService jwtTokenService
    ) {
        this.jwtTokenService = jwtTokenService;
    }


    @Override
    public void addArgumentResolvers(final List<HandlerMethodArgumentResolver> argumentResolvers) {
        argumentResolvers.add(new UserCredentialsResolver());
    }

    @Override
    public void addInterceptors(final InterceptorRegistry registry) {
        registry.addInterceptor(
                new JwtAuthInterceptor(jwtTokenService)
        );
    }

}

