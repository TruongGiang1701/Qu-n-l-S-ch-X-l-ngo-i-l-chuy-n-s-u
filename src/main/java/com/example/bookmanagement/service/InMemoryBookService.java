package com.example.bookmanagement.service;

import com.example.bookmanagement.exceptions.BookNotAvailableException;
import com.example.bookmanagement.exceptions.BookNotFoundException;
import com.example.bookmanagement.exceptions.DuplicateIsbnException;
import com.example.bookmanagement.exceptions.InvalidPublicationYearException;
import com.example.bookmanagement.model.Book;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Triển khai BookService dùng bộ nhớ (Map) để lưu trữ.
 * Đây là nơi sử dụng từ khóa throw để ném các Custom Exception.
 */
@Service
public class InMemoryBookService implements BookService {

    private final Map<String, Book> storage = new HashMap<>();

    @Override
    public Book create(Book book) {
        validateBookForCreate(book);

        // nếu chưa set, mặc định là available
        if (!book.isAvailable()) {
            book.setAvailable(true);
        }

        storage.put(book.getIsbn(), book);
        return book;
    }

    @Override
    public Book getByIsbn(String isbn) {
        Book book = storage.get(isbn);
        if (book == null) {
            throw new BookNotFoundException(isbn);
        }
        return book;
    }

    @Override
    public List<Book> getAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Book update(String isbn, Book book) {
        // phải tồn tại trước đã
        Book existing = storage.get(isbn);
        if (existing == null) {
            throw new BookNotFoundException(isbn);
        }

        // kiểm tra business về year
        validateYear(book.getYear());

        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setYear(book.getYear());
        existing.setAvailable(book.isAvailable());

        return existing;
    }

    @Override
    public void delete(String isbn) {
        Book removed = storage.remove(isbn);
        if (removed == null) {
            throw new BookNotFoundException(isbn);
        }
    }

    @Override
    public Book borrowBook(String isbn) {
        Book book = storage.get(isbn);
        if (book == null) {
            throw new BookNotFoundException(isbn);
        }

        if (!book.isAvailable()) {
            throw new BookNotAvailableException(isbn);
        }

        book.setAvailable(false);
        return book;
    }

    @Override
    public Book returnBook(String isbn) {
        Book book = storage.get(isbn);
        if (book == null) {
            throw new BookNotFoundException(isbn);
        }

        // Trả sách thì cho phép set lại available = true
        book.setAvailable(true);
        return book;
    }

    private void validateBookForCreate(Book book) {
        if (book == null || book.getIsbn() == null || book.getIsbn().isBlank()) {
            throw new IllegalArgumentException("Book and ISBN must not be null or empty.");
        }

        // kiểm tra trùng ISBN
        if (storage.containsKey(book.getIsbn())) {
            throw new DuplicateIsbnException(book.getIsbn());
        }

        // kiểm tra năm xuất bản
        validateYear(book.getYear());
    }

    private void validateYear(int year) {
        int currentYear = Year.now().getValue();
        if (year < 1000 || year > currentYear) {
            throw new InvalidPublicationYearException(year);
        }
    }
}

