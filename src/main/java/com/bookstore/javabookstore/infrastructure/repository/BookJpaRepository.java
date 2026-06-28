package com.bookstore.javabookstore.infrastructure.repository;

import com.bookstore.javabookstore.infrastructure.persistence.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface BookJpaRepository extends JpaRepository<BookEntity, UUID> {

}
