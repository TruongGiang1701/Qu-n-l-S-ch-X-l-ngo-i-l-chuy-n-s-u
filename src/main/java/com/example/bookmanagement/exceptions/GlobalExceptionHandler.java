package com.example.bookmanagement.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import java.util.UUID;

/**
 * Handler tập trung cho toàn bộ ngoại lệ của hệ thống.
 * Trả về JSON chuẩn hóa theo yêu cầu bài tập.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Có thể map traceId từ header "X-Trace-Id" nếu client gửi,
    // nếu không sẽ tự sinh UUID để dễ tra cứu log.
    private String resolveTraceId(HttpServletRequest request) {
        String traceId = request.getHeader("X-Trace-Id");
        return (traceId != null && !traceId.isBlank())
                ? traceId
                : UUID.randomUUID().toString();
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBookNotFound(
            BookNotFoundException ex,
            HttpServletRequest request) {

        String traceId = resolveTraceId(request);
        ErrorResponse body = new ErrorResponse(
                "BOOK_001",
                ex.getMessage(),
                traceId
        );
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateIsbnException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateIsbn(
            DuplicateIsbnException ex,
            HttpServletRequest request) {

        String traceId = resolveTraceId(request);
        ErrorResponse body = new ErrorResponse(
                "BOOK_002",
                ex.getMessage(),
                traceId
        );
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(InvalidPublicationYearException.class)
    public ResponseEntity<ErrorResponse> handleInvalidYear(
            InvalidPublicationYearException ex,
            HttpServletRequest request) {

        String traceId = resolveTraceId(request);
        ErrorResponse body = new ErrorResponse(
                "BOOK_003",
                ex.getMessage(),
                traceId
        );
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BookNotAvailableException.class)
    public ResponseEntity<ErrorResponse> handleBookNotAvailable(
            BookNotAvailableException ex,
            HttpServletRequest request) {

        String traceId = resolveTraceId(request);
        ErrorResponse body = new ErrorResponse(
                "BOOK_004",
                ex.getMessage(),
                traceId
        );
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    /**
     * Fallback cho các lỗi không dự đoán trước.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(
            Exception ex,
            HttpServletRequest request) {

        String traceId = resolveTraceId(request);
        ErrorResponse body = new ErrorResponse(
                "SYS_000",
                "Internal server error",
                traceId
        );
        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

