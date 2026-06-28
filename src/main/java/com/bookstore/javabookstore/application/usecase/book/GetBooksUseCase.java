package com.bookstore.javabookstore.application.usecase.book;

import com.bookstore.javabookstore.domain.model.Book;
import com.bookstore.javabookstore.domain.repository.BookRepository;
import java.util.List;

public class GetBooksUseCase {
    private final BookRepository bookRepository;

    public GetBooksUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> execute(int page, int pageSize) {
        if (page < 0) throw new IllegalArgumentException("Page must be non-negative number.");
        if (pageSize <= 0) throw new IllegalArgumentException("Page size must be a positive number.");
        return bookRepository.findAll(page, pageSize);
    }
}
