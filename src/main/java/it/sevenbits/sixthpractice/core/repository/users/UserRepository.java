package it.sevenbits.sixthpractice.core.repository.users;



import it.sevenbits.sixthpractice.core.model.users.User;
import it.sevenbits.sixthpractice.web.controller.model.GetUserResponse;

import java.util.List;
/**
 * Interface for user repository.
 */
public interface UserRepository {

    /**
     * Finds a user by email address.
     *
     * @param email The email address of the user.
     * @return The user object if found, otherwise null.
     */
    User findByUserEmail(String email);

    /**
     * Retrieves all users.
     *
     * @return A list of GetUserResponse objects representing all users.
     */
    List<GetUserResponse> findAll();

    /**
     * Adds a new user.
     *
     * @param username The username of the user.
     * @param password The password of the user.
     * @param roles    The roles assigned to the user.
     * @param email    The email address of the user.
     * @return The added user object.
     */
    User addUser(String username, String password, List<String> roles, String email);
    /**
     * Retrieves user information by email address.
     *
     * @param email The email address of the user.
     * @return The GetUserResponse object representing the user information.
     */
    GetUserResponse getUserInfoByEmail(String email);
    /**
     * Retrieves user information by ID.
     *
     * @param id The ID of the user.
     * @return The GetUserResponse object representing the user information.
     */
    GetUserResponse getUserInfoById(String id);
}


