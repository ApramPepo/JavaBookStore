package com.bookstore.javabookstore.infrastructure.security;

import com.bookstore.javabookstore.domain.service.PasswordHasher;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Bcrypt is a stronger password hasher compared to MD5.
 * MD5 hash with the same signature each time. not good in this project, but still useful to use in the future for other purposes.
 **/

@Component
public class BCryptPasswordHasher implements PasswordHasher {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

    @Override
    public String hash(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    @Override
    public boolean matches(String rawPassword, String hashPassword) { return encoder.matches(rawPassword, hashPassword); }
}
