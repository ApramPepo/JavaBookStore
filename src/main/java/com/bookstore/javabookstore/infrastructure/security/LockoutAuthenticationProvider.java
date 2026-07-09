package com.bookstore.javabookstore.infrastructure.security;

import org.springframework.stereotype.Component;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

@Component
public class LockoutAuthenticationProvider implements AuthenticationProvider {
    private final LoginRateLimiter loginRateLimiter;

    public LockoutAuthenticationProvider(LoginRateLimiter loginRateLimiter) {
        this.loginRateLimiter = loginRateLimiter;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException  {
        String email = authentication.getName();
        if (loginRateLimiter.isLocked(email)) throw new LockedException("Account is locked due to too many failed login attempts. Try again in 2 hours.");
        return null;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
