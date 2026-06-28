package com.bookstore.javabookstore.domain.service;

public interface PasswordHasher {
    String hash(String rawPassword);
    boolean matches(String password, String hashPassword);
}
