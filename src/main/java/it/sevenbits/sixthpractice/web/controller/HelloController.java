package it.sevenbits.sixthpractice.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


/**
 * Controller that handles GET requests to the /hello endpoint.
 */
@RestController
public class HelloController {
    /**
     * Handles GET requests to /hello and returns a greeting message.
     *
     * @param name the name to be included in the greeting. If not provided, the default value "world" will be used.
     * @return a greeting string including the provided name or the default value.
     */
    @GetMapping(value = "/hello", produces = "text/plain")
    public String helloWorld(@RequestParam(required = false, defaultValue = "world") final String name) {
        return "Hello, " + name;
    }

}

