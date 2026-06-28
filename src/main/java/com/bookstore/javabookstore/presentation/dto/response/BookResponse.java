package com.bookstore.javabookstore.presentation.dto.response;

import java.util.UUID;

public record BookResponse(UUID id, String name, String author, int pages, String description) {}
