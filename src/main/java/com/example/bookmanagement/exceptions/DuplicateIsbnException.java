package com.example.bookmanagement.exceptions;

/**
 * Thrown when trying to create a book with an ISBN that already exists.
 */
public class DuplicateIsbnException extends BaseLibraryException {

    public DuplicateIsbnException(String isbn) {
        super("Book with ISBN '" + isbn + "' already exists.");
    }
}

