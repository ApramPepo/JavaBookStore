package com.bookstore.javabookstore.infrastructure.security;

import org.springframework.stereotype.Component;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;

@Component
public class AuthenticationEventListener {
    private final LoginRateLimiter loginRateLimiter;

    public AuthenticationEventListener(LoginRateLimiter loginRateLimiter) {
        this.loginRateLimiter = loginRateLimiter;
    }

    @EventListener
    public void failure(AuthenticationFailureBadCredentialsEvent event) {
        String email = event.getAuthentication().getName();
        loginRateLimiter.recordFailedAttempt(email);
    }

    @EventListener
    public void success(AuthenticationSuccessEvent event) {
        String email = event.getAuthentication().getName();
        loginRateLimiter.clearFailedAttempts(email);
    }
}
