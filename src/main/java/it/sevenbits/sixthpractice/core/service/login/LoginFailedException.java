package it.sevenbits.sixthpractice.core.service.login;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception to be thrown when login fails, resulting in HTTP status code 401 (Unauthorized).
 */
@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class LoginFailedException extends RuntimeException {

    /**
     * Constructs a new LoginFailedException with the specified message and cause.
     *
     * @param message The detail message.
     * @param cause   The cause of the exception.
     */

    public LoginFailedException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new LoginFailedException with the specified message.
     *
     * @param message The detail message.
     */
    public LoginFailedException(final String message) {
        super(message);
    }

}

