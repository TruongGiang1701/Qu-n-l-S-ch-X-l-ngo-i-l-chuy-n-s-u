package com.example.bookmanagement.model;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Book entity dùng trong tầng service & API.
 */
@Schema(description = "Thông tin sách")
public class Book {

    @Schema(description = "Mã ISBN của sách", example = "978-0134685991", required = true)
    private String isbn;
    
    @Schema(description = "Tiêu đề sách", example = "Effective Java", required = true)
    private String title;
    
    @Schema(description = "Tác giả", example = "Joshua Bloch", required = true)
    private String author;
    
    @Schema(description = "Năm xuất bản", example = "2018", required = true)
    private int year;
    
    @Schema(description = "Trạng thái khả dụng", example = "true")
    private boolean isAvailable;

    public Book() {
    }

    public Book(String isbn, String title, String author, int year, boolean isAvailable) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = isAvailable;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

