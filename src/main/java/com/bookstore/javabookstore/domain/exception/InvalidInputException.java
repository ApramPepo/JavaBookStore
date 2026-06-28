package com.bookstore.javabookstore.domain.exception;

// Error 400 - invalid input (blank name, malformed email, etc.)
public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) { super(message); }
}