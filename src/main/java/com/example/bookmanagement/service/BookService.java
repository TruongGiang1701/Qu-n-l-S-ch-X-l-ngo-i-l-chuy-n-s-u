package com.example.bookmanagement.service;

import com.example.bookmanagement.model.Book;

import java.util.List;

/**
 * Tầng service định nghĩa các thao tác CRUD trên Book.
 */
public interface BookService {

    Book create(Book book);

    Book getByIsbn(String isbn);

    List<Book> getAll();

    Book update(String isbn, Book book);

    void delete(String isbn);

    /**
     * Nghiệp vụ mượn sách.
     */
    Book borrowBook(String isbn);

    /**
     * Nghiệp vụ trả sách.
     */
    Book returnBook(String isbn);
}

