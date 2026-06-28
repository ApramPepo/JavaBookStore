package com.bookstore.javabookstore.domain.repository;

import com.bookstore.javabookstore.domain.model.Book;
import java.util.List;
import java.util.UUID;
import java.util.Optional;

public interface BookRepository {
    void save(Book book);
    /*
     The above method inserts a new book or updates an existing one.
     */

    Optional<Book> findById(UUID id);
    /*
    The above method fetches a book by its unique ID. Safe against null results.
    */


    List<Book> findAll(int page, int pageSize);
    /*
    The above method returns books using limit-offset specifications.
    */


    void delete(UUID id);
    /*
    The above method removes a book from storage using its ID permanently.
    */


    boolean existsById(UUID id);
    /*
    The above method checks if a book record exists without loading the object.
    */
}
