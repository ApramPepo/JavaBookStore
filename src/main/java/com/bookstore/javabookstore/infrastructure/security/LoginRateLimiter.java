package com.bookstore.javabookstore.infrastructure.security;

import java.time.Duration;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.stereotype.Component;
import com.bookstore.javabookstore.domain.service.LoginAttemptService;

@Component
public class LoginRateLimiter implements LoginAttemptService {
    private final Cache<String, Integer> failedAttempts = Caffeine.newBuilder()
            .expireAfterWrite(Duration.ofHours(2)).maximumSize(10000).build();

    public boolean isLocked(String email) {
        if(email == null || email.isBlank()) return false;
        Integer attempts = failedAttempts.getIfPresent(email.toLowerCase().trim());
        return attempts != null && attempts >= 10;
    }

    public void recordFailedAttempt(String email) {
        if(email == null || email.isBlank()) return;
        failedAttempts.asMap().compute(email.toLowerCase().trim(), (key, currentCount) -> (currentCount == null) ? 1 : currentCount + 1);
    }

    public void clearFailedAttempts(String email) {
        if(email != null) failedAttempts.invalidate(email.toLowerCase().trim());
    }
}
