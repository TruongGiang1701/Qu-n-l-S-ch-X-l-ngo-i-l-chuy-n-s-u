package com.example.bookmanagement.exceptions;

/**
 * Thrown when a publication year is not in the valid range.
 * Valid range: 1000 <= year <= current year.
 */
public class InvalidPublicationYearException extends BaseLibraryException {

    public InvalidPublicationYearException(int year) {
        super("Invalid publication year: " + year + ". Year must be between 1000 and the current year.");
    }
}

