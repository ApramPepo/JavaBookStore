package com.bookstore.javabookstore.infrastructure.persistence.mapper;

import com.bookstore.javabookstore.domain.model.Book;
import com.bookstore.javabookstore.infrastructure.persistence.entity.BookEntity;

/**
 * Utility class to map between the Book domain model and the BookEntity persistence model.
 */
public class BookMapper {
    public static BookEntity toEntity(Book book) {
        return new BookEntity(
            book.getId(),
            book.getName(),
            book.getAuthor(),
            book.getPages(),
            book.getDescription()
        );
    }

    public static Book toDomain(BookEntity entity) {
        return Book.reconstitute(
                entity.getId(),
                entity.getName(),
                entity.getAuthor(),
                entity.getPages(),
                entity.getDescription()
        );
    }
}
