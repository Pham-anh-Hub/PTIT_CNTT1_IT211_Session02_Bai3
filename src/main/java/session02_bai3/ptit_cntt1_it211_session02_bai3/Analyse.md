# Phần 1 — Phân tích logic

## Vai trò của HTTP Status Code trong API “robust”

HTTP Status Code giúp client hiểu ngay kết quả của request mà không cần đoán qua dữ liệu trả về.

Ví dụ:

- `200 OK`: thao tác thành công
- `201 Created`: tạo mới thành công
- `204 No Content`: xóa thành công, không cần body
- `404 Not Found`: tài nguyên không tồn tại
- `400 Bad Request`: dữ liệu đầu vào sai

Nhờ có status code rõ ràng:
- Client xử lý lỗi dễ hơn
- Code frontend/mobile sạch hơn
- API có tính chuẩn hóa cao hơn

---

## Vì sao trả về `null` là không tốt?

Nếu API trả về `null` thay vì `ResponseEntity` với `HttpStatus.NOT_FOUND` thì client thường gặp các vấn đề sau:

- Không biết đó là “không tìm thấy” hay chỉ là response rỗng
- Có thể vẫn nhận `200 OK`, làm client tưởng request thành công
- Frontend/mobile phải tự suy đoán lỗi từ body, rất dễ sai
- Dễ phát sinh bug khi parse JSON hoặc map object

Nói ngắn gọn:

- `null` làm cho lỗi trở nên mơ hồ
- `ResponseEntity` giúp API nói rõ “đây là lỗi gì”



## Vì sao cần Jackson Dataformat XML?

Spring Boot mặc định xử lý JSON tốt, nhưng để trả về XML thì phải có thêm thư viện hỗ trợ chuyển object Java sang XML.

`Jackson Dataformat XML` là dependency giúp:

- Spring/Jackson serialize object sang XML
- Tự động chọn JSON hoặc XML dựa trên header `Accept`
- Dùng chung một model cho cả hai định dạng

Nếu không có dependency này, request:

```http
Accept: application/xml
```
sẽ không được xử lý đúng