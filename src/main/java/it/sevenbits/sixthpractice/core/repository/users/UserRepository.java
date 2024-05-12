package it.sevenbits.sixthpractice.core.repository.users;



import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.web.controller.model.GetUserResponse;

import java.util.List;

public interface UserRepository {

    User findByUserEmail(String email);

    List<GetUserResponse> findAll();
    User addUser(String username, String password, List<String> roles, String email);
    GetUserResponse getUserInfoByEmail(String email);
    GetUserResponse getUserInfoById(String id);
}


