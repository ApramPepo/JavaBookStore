package com.bookstore.javabookstore.domain.service;

import com.bookstore.javabookstore.domain.model.User;

public interface TokenService {
    String generateToken(User user);
}
