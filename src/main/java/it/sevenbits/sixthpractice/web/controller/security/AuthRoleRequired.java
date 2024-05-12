package it.sevenbits.sixthpractice.web.controller.security;

import java.lang.annotation.*;

/**
 * Annotation for check by one of roles existence
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AuthRoleRequired {

    /**
     * Returns a role which is required to access the method
     * @return the role name
     */
    String value();

}
