package it.sevenbits.sixthpractice.core.service.registration;


import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.web.controller.model.SignUpRequest;

public interface IRegistrationService {

    User register(SignUpRequest signUpRequest);
}

