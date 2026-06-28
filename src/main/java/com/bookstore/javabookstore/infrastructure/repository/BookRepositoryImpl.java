package com.bookstore.javabookstore.infrastructure.repository;

import com.bookstore.javabookstore.domain.repository.BookRepository;
import com.bookstore.javabookstore.domain.model.Book;
import com.bookstore.javabookstore.infrastructure.persistence.mapper.BookMapper;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Repository
public class BookRepositoryImpl implements BookRepository {
    private final BookJpaRepository jpa;

    public BookRepositoryImpl(BookJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void save(Book book) {
        jpa.save(BookMapper.toEntity(book));
    }

    @Override
    public Optional<Book> findById(UUID id) {
        return jpa.findById(id).map(BookMapper::toDomain);
    }

    @Override
    public List<Book> findAll(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return jpa.findAll(pageable).stream().map(BookMapper::toDomain).toList();
    }

    @Override
    public void delete(UUID id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return jpa.existsById(id);
    }
}
