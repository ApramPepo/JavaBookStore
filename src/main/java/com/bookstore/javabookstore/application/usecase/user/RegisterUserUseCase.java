package com.bookstore.javabookstore.application.usecase.user;

import com.bookstore.javabookstore.domain.exception.ResourceConflictException;
import com.bookstore.javabookstore.domain.model.User;
import com.bookstore.javabookstore.domain.repository.UserRepository;
import com.bookstore.javabookstore.domain.service.PasswordHasher;

public class RegisterUserUseCase {
    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public RegisterUserUseCase(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    public record Request(String username, String email, String rawPassword) {}

    public User execute(Request request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ResourceConflictException("Email already registered.");
        }

        if (userRepository.existsByUsername(request.username())) {
            throw new ResourceConflictException("Username already taken.");
        }

        String hash = passwordHasher.hash(request.rawPassword());
        User user = User.create(request.username(), request.email(), hash);
        userRepository.save(user);
        return user;
    }
}
