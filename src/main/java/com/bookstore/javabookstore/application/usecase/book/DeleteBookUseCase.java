package com.bookstore.javabookstore.application.usecase.book;

import com.bookstore.javabookstore.domain.exception.ResourceNotFoundException;
import com.bookstore.javabookstore.domain.repository.BookRepository;
import java.util.UUID;

public class DeleteBookUseCase {
    private final BookRepository bookRepository;

    public DeleteBookUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void execute(UUID id) {
        if (!bookRepository.existsById(id)) throw new ResourceNotFoundException("Book not found with ID: " + id);
        bookRepository.delete(id);
    }
}
