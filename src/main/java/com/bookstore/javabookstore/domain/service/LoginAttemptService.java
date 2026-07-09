package com.bookstore.javabookstore.domain.service;

public interface LoginAttemptService {
    boolean isLocked(String email);
    void recordFailedAttempt(String email);
    void clearFailedAttempts(String email);
}
