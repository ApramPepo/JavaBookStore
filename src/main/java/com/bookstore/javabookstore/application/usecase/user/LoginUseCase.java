package com.bookstore.javabookstore.application.usecase.user;

import com.bookstore.javabookstore.domain.exception.AuthenticationFailedException;
import com.bookstore.javabookstore.domain.model.User;
import com.bookstore.javabookstore.domain.repository.UserRepository;
import com.bookstore.javabookstore.domain.service.*;
import com.bookstore.javabookstore.infrastructure.security.LoginRateLimiter;

public class LoginUseCase {
    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final TokenService tokenService;
    private final LoginRateLimiter loginRateLimiter;

    public LoginUseCase(UserRepository userRepository, PasswordHasher passwordHasher, TokenService tokenService, LoginRateLimiter loginRateLimiter) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.tokenService = tokenService;
        this.loginRateLimiter = loginRateLimiter;
    }

    public record Request(String email, String rawPassword) {}
    public record Response(String token, User user) {}

    public Response execute(Request request) {
        if(loginRateLimiter.isLocked(request.email())) throw new AuthenticationFailedException("Too many failed attempts. Try again in 2 hours.");
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new AuthenticationFailedException("Invalid email or password."));
        if (!passwordHasher.matches(request.rawPassword(), user.getPasswordHash())) throw new AuthenticationFailedException("Invalid email or password.");

        loginRateLimiter.clearFailedAttempts(request.email());
        String token = tokenService.generateToken(user);
        return new Response(token, user);
    }
}
