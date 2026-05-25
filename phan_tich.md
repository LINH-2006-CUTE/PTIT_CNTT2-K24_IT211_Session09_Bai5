Nêu 2 lý do JSON log vượt trội hơn Text log khi đẩy lên các hệ thống monitor (ELK/Datadog).
Trả lời:

- Dễ dàng truy vấn và phân tích (Parsing): Hệ thống như ELK có thể đọc hiểu cấu trúc JSON để lọc theo từng trường (ví
  dụ: chỉ hiện log có level: ERROR hoặc errorCode: 500). Với log Text, hệ thống phải dùng Regex phức tạp để "đoán" nội
  dung, dễ gây sai sót.

Khả năng mở rộng (Scalability): Khi bạn thêm các thông tin bổ sung (ví dụ: userId, executionTime), bạn chỉ cần thêm
thuộc tính vào JSON. Các hệ thống monitor sẽ tự nhận diện mà không cần thay đổi cấu trúc của trình đọc log (log parser).