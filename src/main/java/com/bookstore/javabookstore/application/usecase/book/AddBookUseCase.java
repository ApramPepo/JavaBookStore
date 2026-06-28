package com.bookstore.javabookstore.application.usecase.book;

import com.bookstore.javabookstore.domain.model.Book;
import com.bookstore.javabookstore.domain.repository.BookRepository;

public class AddBookUseCase {

    private final BookRepository bookRepository;

    public AddBookUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public record Request(String name, String author, int pages, String description) {}

    public Book execute(Request request) {
        Book book = Book.create(
                request.name(),
                request.author(),
                request.pages(),
                request.description()
        );
        bookRepository.save(book);
        return book;
    }

}
