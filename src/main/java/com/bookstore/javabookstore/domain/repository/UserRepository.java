package com.bookstore.javabookstore.domain.repository;

import java.util.UUID;
import java.util.Optional;
import com.bookstore.javabookstore.domain.model.User;

public interface UserRepository {
    void save(User user);
    /*
     The above method inserts a new user or updates an existing one.
     */

    void delete(UUID id);
    /*
    The above method removes a user from storage using its ID permanently.
    */

    Optional<User> findById(UUID id);
    /*
    The above method fetches a user by its unique ID. Safe against null results.
    */

    Optional<User> findByEmail(String email);
    /*
    The above method fetches a user by its unique Email.
    */

    boolean existsByEmail(String email);
    /*
    The above method checks if Email exists in the Database.
    */

    boolean existsByUsername(String username);
    /*
    The above method checks if UserName exists in the Database.
    */
}
