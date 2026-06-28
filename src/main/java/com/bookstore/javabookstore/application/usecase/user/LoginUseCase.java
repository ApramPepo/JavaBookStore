package com.bookstore.javabookstore.application.usecase.user;

import com.bookstore.javabookstore.domain.exception.AuthenticationFailedException;
import com.bookstore.javabookstore.domain.model.User;
import com.bookstore.javabookstore.domain.repository.UserRepository;
import com.bookstore.javabookstore.domain.service.*;

public class LoginUseCase {
    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final TokenService tokenService;

    public LoginUseCase(UserRepository userRepository, PasswordHasher passwordHasher, TokenService tokenService) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.tokenService = tokenService;
    }

    public record Request(String email, String rawPassword) {}
    public record Response(String token, User user) {}

    public Response execute(Request request) {
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new AuthenticationFailedException("Invalid email or password."));
        if (!passwordHasher.matches(request.rawPassword(), user.getPasswordHash())) throw new AuthenticationFailedException("Invalid email or password.");
        String token = tokenService.generateToken(user);
        return new Response(token, user);
    }
}
