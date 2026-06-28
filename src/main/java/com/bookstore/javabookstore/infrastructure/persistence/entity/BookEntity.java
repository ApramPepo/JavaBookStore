package com.bookstore.javabookstore.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "books")
public class BookEntity {
    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String author;

    @Column(nullable = false)
    private int pages;

    @Column(length = 250)
    private String description;

    protected BookEntity() {}

    public BookEntity(UUID id, String name, String author, int pages, String description) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.pages = pages;
        this.description = description;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getAuthor() { return author; }
    public int getPages() { return pages; }
    public String getDescription() { return description; }

}
