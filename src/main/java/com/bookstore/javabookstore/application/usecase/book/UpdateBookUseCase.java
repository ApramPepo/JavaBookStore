package com.bookstore.javabookstore.application.usecase.book;

import com.bookstore.javabookstore.domain.exception.ResourceNotFoundException;
import com.bookstore.javabookstore.domain.model.Book;
import com.bookstore.javabookstore.domain.repository.BookRepository;
import java.util.UUID;

public class UpdateBookUseCase {
    private final BookRepository bookRepository;

    public UpdateBookUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public record Request(String name, String author, String description) {}

    public Book execute(UUID id, Request request) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + id));

        book.updateName(request.name());
        book.updateDescription(request.description());
        book.changeAuthor(request.author());

        bookRepository.save(book);
        return book;
    }
}
