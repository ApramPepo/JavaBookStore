package com.bookstore.javabookstore.domain.exception;

// Error 409 - conflict (duplicate email, duplicate username)
public class ResourceConflictException extends RuntimeException {
    public ResourceConflictException(String message) { super(message); }
}
