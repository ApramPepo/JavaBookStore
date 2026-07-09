package com.bookstore.javabookstore.infrastructure.config;

import com.bookstore.javabookstore.application.usecase.book.*;
import com.bookstore.javabookstore.application.usecase.user.*;
import com.bookstore.javabookstore.domain.repository.*;
import com.bookstore.javabookstore.domain.service.*;
import com.bookstore.javabookstore.infrastructure.security.LoginRateLimiter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public RegisterUserUseCase registerUserUseCase(UserRepository userRepository, PasswordHasher passwordHasher) {
        return new RegisterUserUseCase(userRepository, passwordHasher);
    }

    @Bean
    public LoginUseCase loginUseCase(UserRepository userRepository, PasswordHasher passwordHasher, TokenService tokenService, LoginRateLimiter loginRateLimiter) {
        return new LoginUseCase(userRepository, passwordHasher, tokenService, loginRateLimiter);
    }

    @Bean
    public AddBookUseCase addBookUseCase(BookRepository bookRepository) {
        return new AddBookUseCase(bookRepository);
    }

    @Bean
    public GetBooksUseCase getBooksUseCase(BookRepository bookRepository) {
        return new GetBooksUseCase(bookRepository);
    }

    @Bean
    public DeleteBookUseCase deleteBookUseCase(BookRepository bookRepository) {
        return new DeleteBookUseCase(bookRepository);
    }

    @Bean
    public UpdateBookUseCase updateBookUseCase(BookRepository bookRepository) {
        return new UpdateBookUseCase(bookRepository);
    }
}
