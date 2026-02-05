package com.example.bookmanagement.controller;

import com.example.bookmanagement.model.Book;
import com.example.bookmanagement.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * Tầng Controller xử lý HTTP Request cho Book.
 * Yêu cầu: không sử dụng try-catch, mọi lỗi để GlobalExceptionHandler xử lý.
 */
@RestController
@RequestMapping("/api/books")
@Tag(name = "Book Management", description = "API quản lý sách - CRUD và mượn/trả sách")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * Tạo mới Book.
     * HTTP 201 (Created) tương đương với CreatedAtAction().
     */
    @Operation(summary = "Tạo sách mới", description = "Thêm một cuốn sách mới vào hệ thống")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tạo sách thành công"),
            @ApiResponse(responseCode = "400", description = "Dữ liệu không hợp lệ (năm xuất bản sai)"),
            @ApiResponse(responseCode = "409", description = "ISBN đã tồn tại")
    })
    @PostMapping
    public ResponseEntity<Book> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Thông tin sách cần tạo",
                    required = true)
            @RequestBody Book request) {
        Book created = bookService.create(request);

        // Tạo URI trỏ tới action getByIsbn (giả lập CreatedAtAction).
        URI location = URI.create("/api/books/" + created.getIsbn());
        return ResponseEntity.created(location).body(created);
    }

    /**
     * Lấy thông tin 1 Book theo ISBN.
     * HTTP 200 (OK).
     */
    @Operation(summary = "Lấy thông tin sách theo ISBN", description = "Truy vấn thông tin chi tiết của một cuốn sách")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tìm thấy sách"),
            @ApiResponse(responseCode = "404", description = "Không tìm thấy sách với ISBN này")
    })
    @GetMapping("/{isbn}")
    public ResponseEntity<Book> getByIsbn(
            @Parameter(description = "Mã ISBN của sách", required = true, example = "978-0134685991")
            @PathVariable String isbn) {
        Book book = bookService.getByIsbn(isbn);
        return ResponseEntity.ok(book);
    }

    /**
     * Lấy toàn bộ Book.
     * HTTP 200 (OK).
     */
    @Operation(summary = "Lấy danh sách tất cả sách", description = "Trả về danh sách tất cả sách trong hệ thống")
    @ApiResponse(responseCode = "200", description = "Lấy danh sách thành công")
    @GetMapping
    public ResponseEntity<List<Book>> getAll() {
        List<Book> books = bookService.getAll();
        return ResponseEntity.ok(books);
    }

    /**
     * Cập nhật Book theo ISBN.
     * HTTP 200 (OK).
     */
    @Operation(summary = "Cập nhật thông tin sách", description = "Cập nhật thông tin của một cuốn sách theo ISBN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cập nhật thành công"),
            @ApiResponse(responseCode = "404", description = "Không tìm thấy sách"),
            @ApiResponse(responseCode = "400", description = "Dữ liệu không hợp lệ")
    })
    @PutMapping("/{isbn}")
    public ResponseEntity<Book> update(
            @Parameter(description = "Mã ISBN của sách cần cập nhật", required = true)
            @PathVariable String isbn,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Thông tin sách cập nhật",
                    required = true)
            @RequestBody Book request) {

        Book updated = bookService.update(isbn, request);
        return ResponseEntity.ok(updated);
    }

    /**
     * Xóa Book theo ISBN.
     * HTTP 200 (OK) với body rỗng.
     */
    @Operation(summary = "Xóa sách", description = "Xóa một cuốn sách khỏi hệ thống theo ISBN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Xóa thành công"),
            @ApiResponse(responseCode = "404", description = "Không tìm thấy sách")
    })
    @DeleteMapping("/{isbn}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "Mã ISBN của sách cần xóa", required = true)
            @PathVariable String isbn) {
        bookService.delete(isbn);
        return ResponseEntity.ok().build();
    }

    /**
     * Mượn sách.
     * HTTP 200 (OK).
     */
    @Operation(summary = "Mượn sách", description = "Thực hiện mượn một cuốn sách (đánh dấu là không khả dụng)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Mượn sách thành công"),
            @ApiResponse(responseCode = "404", description = "Không tìm thấy sách"),
            @ApiResponse(responseCode = "400", description = "Sách không khả dụng để mượn")
    })
    @PostMapping("/{isbn}/borrow")
    public ResponseEntity<Book> borrow(
            @Parameter(description = "Mã ISBN của sách cần mượn", required = true)
            @PathVariable String isbn) {
        Book borrowed = bookService.borrowBook(isbn);
        return ResponseEntity.ok(borrowed);
    }

    /**
     * Trả sách.
     * HTTP 200 (OK).
     */
    @Operation(summary = "Trả sách", description = "Thực hiện trả lại một cuốn sách đã mượn (đánh dấu là khả dụng)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Trả sách thành công"),
            @ApiResponse(responseCode = "404", description = "Không tìm thấy sách")
    })
    @PostMapping("/{isbn}/return")
    public ResponseEntity<Book> returnBook(
            @Parameter(description = "Mã ISBN của sách cần trả", required = true)
            @PathVariable String isbn) {
        Book returned = bookService.returnBook(isbn);
        return ResponseEntity.ok(returned);
    }
}

