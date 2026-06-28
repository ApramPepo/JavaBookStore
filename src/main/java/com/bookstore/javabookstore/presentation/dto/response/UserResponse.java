package com.bookstore.javabookstore.presentation.dto.response;

import java.util.UUID;

public record UserResponse(UUID id, String username, String email, String role) {}
