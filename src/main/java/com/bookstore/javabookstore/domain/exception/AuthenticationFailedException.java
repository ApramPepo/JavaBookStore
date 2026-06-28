package com.bookstore.javabookstore.domain.exception;

// Error 401 - authentication failure
public class AuthenticationFailedException extends RuntimeException{
    public AuthenticationFailedException(String message) { super(message); }
}
