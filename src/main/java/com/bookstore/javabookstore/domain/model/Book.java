package com.bookstore.javabookstore.domain.model;

import com.bookstore.javabookstore.domain.exception.InvalidInputException;
import java.util.UUID;

/**
 * Class represents a Book entity within the domain model.
 * This class enforces business rules regarding title lengths, author data, and page counts.
 */

public class Book {
    public static final int MAX_NAME_LENGTH = 100;
    public static final int MAX_AUTHOR_LENGTH = 100;
    public static final int MAX_PAGES = 10000;
    public static final int MAX_DESCRIPTION_LENGTH = 250;

    private final UUID id;
    private String name;
    private String author;
    private final int pages;
    private String description = "";

    private Book() {
        this.id = UUID.randomUUID();
        this.pages = 0;
    }

    private Book(UUID id, String name, String author, int pages, String description) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.pages = pages;
        this.description = description;
    }

    /**
     * Creates a brand new Book instance with a unique ID.
     *
     * @param name The title of the book (Max 100 chars, cannot be blank).
     * @param author The author of the book (Max 100 chars, cannot be blank).
     * @param pages Total page count (Must be between 1 and 10,000).
     * @param description Optional summary (Max 250 chars).
     * @return A valid Book instance.
     * @throws InvalidInputException If any validation rules are violated.
     */

    public static Book create(String name, String author, int pages, String description) {
        if (name == null || name.isBlank()) throw new InvalidInputException("Name is required.");
        String finalName = name.trim();
        if (finalName.length() > MAX_NAME_LENGTH) throw new InvalidInputException("Name is " + MAX_NAME_LENGTH + " characters maximum.");

        if (author == null || author.isBlank()) throw new InvalidInputException("Author is required.");
        String finalAuthor = author.trim();
        if (finalAuthor.length() > MAX_AUTHOR_LENGTH) throw new InvalidInputException("Author is " + MAX_AUTHOR_LENGTH + " characters maximum.");

        if (pages <= 0) throw new InvalidInputException("Pages must be a positive number.");
        if (pages > MAX_PAGES) throw new InvalidInputException("Pages are too large.");

        String finalDescription = (description == null ? "" : description).trim();
        if (finalDescription.length() > MAX_DESCRIPTION_LENGTH) throw new InvalidInputException("Description is " + MAX_DESCRIPTION_LENGTH + " characters maximum.");

        return new Book(UUID.randomUUID(), finalName, finalAuthor, pages, finalDescription);
    }

    /**
     * Creates a new Book instance without a description.
     */
    public static Book create(String name, String author, int pages) {
        return create(name, author, pages, null);
    }

    /**
     * Fetches an existing Book entity from the database history.
     * bypasses generation of a new UUID and saves on hardware resources.
     */
    public static Book reconstitute(UUID id, String name, String author, int pages, String description) { return new Book(id, name, author, pages, description); }

    /**
     * Updates the book description after validation.
     * @param newDescription The text to set (Max 250 chars).
     */
    public void updateDescription(String newDescription) {
        String trimmedDescription = (newDescription == null ? "" : newDescription).trim();
        if (trimmedDescription.length() > MAX_DESCRIPTION_LENGTH) throw new InvalidInputException("Description is " + MAX_DESCRIPTION_LENGTH + " characters maximum.");
        this.description = trimmedDescription;
    }

    /**
     * Changes the book author after validation.
     * @param newAuthor The new author name (Max 100 chars, cannot be blank).
     */
    public void changeAuthor(String newAuthor) {
        if (newAuthor == null || newAuthor.isBlank()) throw new InvalidInputException("Author is required.");
        String trimmedAuthor = newAuthor.trim();
        if (trimmedAuthor.length() > MAX_AUTHOR_LENGTH) throw new InvalidInputException("Author is " + MAX_AUTHOR_LENGTH + " characters maximum.");
        this.author = trimmedAuthor;
    }

    /**
     * Updates the book title after validation.
     * @param newName The new title (Max 100 chars, cannot be blank).
     */
    public void updateName(String newName) {
        if (newName == null || newName.isBlank()) throw new InvalidInputException("Name is required.");
        String trimmedName = newName.trim();
        if (trimmedName.length() > MAX_NAME_LENGTH) throw new InvalidInputException("Name is " + MAX_NAME_LENGTH + " characters maximum.");
        this.name = trimmedName;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getAuthor() { return author; }
    public int getPages() { return pages; }
    public String getDescription() { return description; }
}
