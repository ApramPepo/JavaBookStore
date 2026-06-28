package com.bookstore.javabookstore.presentation.dto.request;

public record CreateBookRequest(String name, String author, int pages, String description) {}
