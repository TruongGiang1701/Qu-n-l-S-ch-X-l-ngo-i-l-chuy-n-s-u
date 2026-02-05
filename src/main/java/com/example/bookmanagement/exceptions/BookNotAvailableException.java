package com.example.bookmanagement.exceptions;

/**
 * Thrown when a user tries to borrow a book that is not available.
 */
public class BookNotAvailableException extends BaseLibraryException {

    public BookNotAvailableException(String isbn) {
        super("Book with ISBN '" + isbn + "' is currently not available.");
    }
}

