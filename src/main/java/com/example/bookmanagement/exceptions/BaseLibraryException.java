package com.example.bookmanagement.exceptions;

/**
 * Lớp ngoại lệ cơ sở cho toàn bộ thư viện quản lý sách.
 * Tất cả các custom exception liên quan đến domain Library
 * sẽ kế thừa từ lớp này.
 */
public abstract class BaseLibraryException extends RuntimeException {

    public BaseLibraryException(String message) {
        super(message);
    }

    public BaseLibraryException(String message, Throwable cause) {
        super(message, cause);
    }
}

