# BloomGift

Spring Boot REST API cho shop hoa và quà tặng, gồm Product CRUD, tồn kho PostgreSQL, Spring AI tool calling và RAG trên PGVector.

## Kiến trúc

`Controller -> Service -> Repository -> PostgreSQL` và `AiController -> AiService -> ChatClient -> RagService / ProductTool`.
`ProductTool` chỉ gọi `ProductService`; `RagService` chỉ chịu trách nhiệm similarity search. LLM tự chọn tool dựa trên tool description và system prompt. Câu hỏi hỗn hợp được cung cấp cả context RAG và tool.

## Công nghệ và cấu trúc

Spring Boot 4, Spring Web MVC, JPA, PostgreSQL/Supabase, Spring AI 2, PGVector, Lombok, Jakarta Validation. Mã nguồn nằm dưới `com.bloomgift` với các package `controller`, `service`, `repository`, `entity`, `dto`, `tool`, `exception`.

## Chạy ứng dụng

1. Tạo PGVector database (PostgreSQL có extension `vector`) và copy `.env.example` thành biến môi trường của shell.
2. Đặt `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `OPENAI_API_KEY`. Không đặt credential trong source.
3. Chạy `./gradlew bootRun` (Windows: `gradlew.bat bootRun`).
4. Nếu database đã có schema, giữ `JPA_DDL_AUTO=validate`; database mới có thể dùng `update`. Không xóa dữ liệu hiện có.

## API

- `GET/POST /api/v1/products`
- `GET/PUT/DELETE /api/v1/products/{id}`
- `GET /api/v1/products/{id}/inventory`
- `POST /api/v1/ai/chat` với `{ "message": "..." }`
- `POST /api/v1/knowledge/upload` (multipart field `file`, supports PDF/DOCX/TXT and other Tika formats)
- `GET /api/v1/knowledge/search?query=...`

Gọi ingestion nhiều lần là idempotent theo SHA-256 của từng file (`source + content_hash` được unique trong bảng `knowledge_documents`). File chỉ được embedding lại khi nội dung thay đổi; chiến lược này tránh duplicate vô hạn nhưng không xóa các chunk cũ khi file đổi nội dung, vì vậy production nên thêm migration delete-by-source trước khi reingest.

## Kiểm thử nhanh

```bash
curl -X POST http://localhost:8080/api/v1/knowledge/upload -F "file=@src/main/resources/knowledge/hoa-lan.txt"
curl "http://localhost:8080/api/v1/knowledge/search?query=bảo quản hoa lan"
curl -X POST http://localhost:8080/api/v1/ai/chat -H "Content-Type: application/json" -d "{\"message\":\"Hoa hồng đỏ còn bao nhiêu bó?\"}"
curl -X POST http://localhost:8080/api/v1/ai/chat -H "Content-Type: application/json" -d "{\"message\":\"Hoa lan hồ điệp nên bảo quản thế nào và hiện shop còn hàng không?\"}"
```

Bốn case cần kiểm tra: tồn kho phải gọi `ProductTool` và đọc database; bảo quản hoa hồng và chính sách đổi trả phải dùng PGVector; câu hỏi lan + tồn kho phải dùng cả RAG và `ProductTool`. Product API dùng DTO, validation, transaction và global error response.
