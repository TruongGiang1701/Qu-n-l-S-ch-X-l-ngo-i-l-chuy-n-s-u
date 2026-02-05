# Book Management System

Advanced Book Management System với Exception Handling và OpenAPI Documentation.

## Tính năng

- ✅ CRUD operations (Create, Read, Update, Delete)
- ✅ Mượn/trả sách (Borrow/Return)
- ✅ Exception handling tập trung
- ✅ Error response chuẩn hóa
- ✅ OpenAPI/Swagger UI documentation

## Khởi chạy ứng dụng

```bash
mvn spring-boot:run
```

Server sẽ khởi động tại `http://localhost:8080`

## API Documentation

Sau khi khởi chạy, truy cập:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## API Endpoints

### Book Management
- `GET /api/books` - Lấy danh sách tất cả sách
- `GET /api/books/{isbn}` - Lấy thông tin sách theo ISBN
- `POST /api/books` - Tạo sách mới
- `PUT /api/books/{isbn}` - Cập nhật thông tin sách
- `DELETE /api/books/{isbn}` - Xóa sách

### Borrow/Return
- `POST /api/books/{isbn}/borrow` - Mượn sách
- `POST /api/books/{isbn}/return` - Trả sách

## Error Codes

- `BOOK_001` - Không tìm thấy sách (404)
- `BOOK_002` - ISBN đã tồn tại (409)
- `BOOK_003` - Năm xuất bản không hợp lệ (400)
- `BOOK_004` - Sách không khả dụng để mượn (400)
- `SYS_000` - Lỗi hệ thống (500)

## Example Request (tạo sách mới)

```json
POST /api/books
{
  "isbn": "978-0134685991",
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "year": 2018,
  "isAvailable": true
}
```

## Tech Stack

- Java 17+
- Spring Boot 3.2.5
- SpringDoc OpenAPI 2.3.0
- Maven
