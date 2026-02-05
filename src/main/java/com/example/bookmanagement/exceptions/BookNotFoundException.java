package com.example.bookmanagement.exceptions;

/**
 * Thrown when a book with the given ISBN cannot be found.
 */
public class BookNotFoundException extends BaseLibraryException {

    public BookNotFoundException(String isbn) {
        super("Book with ISBN '" + isbn + "' was not found.");
    }
}

