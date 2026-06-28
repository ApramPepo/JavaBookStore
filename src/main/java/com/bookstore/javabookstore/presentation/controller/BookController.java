package com.bookstore.javabookstore.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.bookstore.javabookstore.presentation.dto.request.CreateBookRequest;
import com.bookstore.javabookstore.presentation.dto.request.UpdateBookRequest;
import com.bookstore.javabookstore.presentation.dto.response.BookResponse;
import com.bookstore.javabookstore.domain.model.Book;
import com.bookstore.javabookstore.application.usecase.book.*;
import java.util.UUID;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final AddBookUseCase addBookUseCase;
    private final GetBooksUseCase getBooksUseCase;
    private final UpdateBookUseCase updateBookUseCase;
    private final DeleteBookUseCase deleteBookUseCase;

    public BookController(AddBookUseCase addBookUseCase, GetBooksUseCase getBooksUseCase, UpdateBookUseCase updateBookUseCase, DeleteBookUseCase deleteBookUseCase) {
        this.addBookUseCase = addBookUseCase;
        this.getBooksUseCase = getBooksUseCase;
        this.updateBookUseCase = updateBookUseCase;
        this.deleteBookUseCase = deleteBookUseCase;
    }

    @PostMapping
    public ResponseEntity<BookResponse> addBook(@RequestBody CreateBookRequest request) {
        Book book = addBookUseCase.execute(
                new AddBookUseCase.Request(request.name(), request.author(), request.pages(), request.description())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toBookResponse(book));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getBooks(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int pageSize) {
        List<BookResponse> books = getBooksUseCase.execute(page, pageSize)
                .stream()
                .map(this::toBookResponse)
                .toList();
        return ResponseEntity.ok(books);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(@PathVariable UUID id, @RequestBody UpdateBookRequest request) {
        Book book = updateBookUseCase.execute(id, new UpdateBookUseCase.Request(request.name(), request.author(), request.description()));
        return ResponseEntity.ok(toBookResponse(book));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BookResponse> deleteBook(@PathVariable UUID id) {
        deleteBookUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    private BookResponse toBookResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getName(),
                book.getAuthor(),
                book.getPages(),
                book.getDescription()
        );
    }
}
