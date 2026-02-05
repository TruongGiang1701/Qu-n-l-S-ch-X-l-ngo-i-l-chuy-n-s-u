package com.example.bookmanagement.exceptions;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO chuẩn hóa cho phản hồi lỗi của API.
 */
@Schema(description = "Phản hồi lỗi chuẩn của API")
public class ErrorResponse {

    @Schema(description = "Trạng thái thành công (luôn là false với error response)", example = "false")
    private final boolean success;
    
    @Schema(description = "Mã lỗi", example = "BOOK_001")
    private final String errorCode;
    
    @Schema(description = "Thông điệp lỗi chi tiết", example = "Book with ISBN 978-0134685991 not found.")
    private final String message;
    
    @Schema(description = "Mã trace để theo dõi lỗi", example = "17611795-4de1-42a7-844d-e148eabd5ecf")
    private final String traceId;

    public ErrorResponse(String errorCode, String message, String traceId) {
        this.success = false;
        this.errorCode = errorCode;
        this.message = message;
        this.traceId = traceId;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getMessage() {
        return message;
    }

    public String getTraceId() {
        return traceId;
    }
}

