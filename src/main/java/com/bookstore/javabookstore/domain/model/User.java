package com.bookstore.javabookstore.domain.model;

import com.bookstore.javabookstore.domain.exception.InvalidInputException;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Class represents a User entity within the domain model.
 * Class enforces business rules regarding username constraints, email formats, and role management.
 * This class ensures that raw passwords never enter the domain layer.
 * BE SURE TO NOT SAVE RAW PASSWORDS ON THE DOMAIN LAYER.
 */

public class User {
    public static final int MAX_USERNAME_LENGTH = 30;
    public static final int MIN_USERNAME_LENGTH = 4; //To avoid database indexing issues
    public static final int MAX_EMAIL_LENGTH = 254;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private final UUID id;
    private String username;
    private String email;
    private String passwordHash;
    private Role role;

    /**
     * Defines the authorization roles available to a user.
     */
    public enum Role {
        CUSTOMER,
        ADMIN
    }

    private User() {
        this.id = UUID.randomUUID();
    }

    private User(UUID id, String username, String email, String passwordHash, Role role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    /**
     * Creates an entirely new User instance with a unique ID and a default CUSTOMER role.
     *
     * @param username The unique handle (4-30 characters, cannot be blank).
     * @param email A valid email address (Max 254 characters).
     * @param passwordHash The pre-hashed password string from the infrastructure layer.
     * @return A valid User instance.
     * @throws InvalidInputException If any validation rules are violated.
     */
    public static User create(String username, String email, String passwordHash) {
        return new User(
                UUID.randomUUID(),
                validatedUserName(username),
                validatedEmail(email),
                validatedPasswordHash(passwordHash),
                Role.CUSTOMER
        );
    }

    /**
     * Fetches an existing User entity from storage history.
     * Bypasses new data validations and preserves the original UUID and Role.
     * Avoids wasting hardware resources.
     */
    public static User reconstitute(UUID id, String username, String email, String passwordHash, Role role) {
        return new User(id, username, email, passwordHash, role);
    }

    // Info mutators
    /**
     * Updates the username after validating constraints.
     * @param newUsername The new handle to assign.
     */
    public void changeUserName(String newUsername) {
        this.username = validatedUserName(newUsername);
    }

    /**
     * Email changes are strictly prohibited by business requirements.
     * @throws UnsupportedOperationException Always thrown when called.
     */
    public void changeEmail(String newEmail) {
        throw new UnsupportedOperationException("Email changing or updating is forbidden.");
    }

    /**
     * Updates the user's password hash.
     * @param newPasswordHash The new pre-hashed password string.
     * Must be pre-hashed by the caller.
     */
    public void changePassword(String newPasswordHash) {
        this.passwordHash = validatedPasswordHash(newPasswordHash);
    }


    /**
     * Grants administrative privileges to the user.
     */
    public void promoteToAdmin() {
        this.role = Role.ADMIN;
    }

    /**
     * Revokes administrative privileges and returns the user to standard customer status.
     */
    public void demoteToCustomer() {
        this.role = Role.CUSTOMER;
    }

    //Validation helpers
    private static String validatedUserName(String username) {
        if(username == null || username.isBlank()) throw new InvalidInputException("Username required");
        String trimmed = username.trim();

        if(trimmed.length() < MIN_USERNAME_LENGTH) throw new InvalidInputException("Username must be at least " + MIN_USERNAME_LENGTH);
        if(trimmed.length() > MAX_USERNAME_LENGTH) throw new InvalidInputException("Username must be a maximum of " + MAX_USERNAME_LENGTH + " characters.");
        return trimmed;
    }

    private static String validatedEmail(String email) {
        if(email == null || email.isBlank()) throw new InvalidInputException("Email is required");
        String trimmed = email.trim();
        if(trimmed.length() > MAX_EMAIL_LENGTH) throw new InvalidInputException("Email is too long");
        if(!EMAIL_PATTERN.matcher(trimmed).matches()) throw new InvalidInputException("Invalid Email");
        return trimmed;
    }

    private static String validatedPasswordHash(String passwordHash) {
        if(passwordHash == null || passwordHash.isBlank()) throw new InvalidInputException("Password is required");
        return passwordHash;
    }

    public UUID getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public Role getRole() { return role; }
}
