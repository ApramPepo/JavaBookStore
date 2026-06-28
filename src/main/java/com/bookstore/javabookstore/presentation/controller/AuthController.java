package com.bookstore.javabookstore.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.bookstore.javabookstore.presentation.dto.request.LoginRequest;
import com.bookstore.javabookstore.presentation.dto.request.RegisterRequest;
import com.bookstore.javabookstore.presentation.dto.response.AuthResponse;
import com.bookstore.javabookstore.presentation.dto.response.UserResponse;
import com.bookstore.javabookstore.domain.model.User;
import com.bookstore.javabookstore.application.usecase.user.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUseCase loginUseCase;

    public AuthController(RegisterUserUseCase registerUserUseCase, LoginUseCase loginUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest request) {
        User user = registerUserUseCase.execute(
                new RegisterUserUseCase.Request(request.username(), request.email(), request.password())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toUserResponse(user));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        LoginUseCase.Response response = loginUseCase.execute(
                new LoginUseCase.Request(request.email(), request.password())
        );
        return ResponseEntity.ok(new AuthResponse(response.token()));
    }

    private UserResponse toUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}
