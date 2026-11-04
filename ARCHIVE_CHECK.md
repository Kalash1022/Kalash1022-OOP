# Kiểm tra ngày 04/11/2026

- Maven `clean package`: BUILD SUCCESS, JDK 17, JavaFX 21.0.7. Log đầy đủ được giữ cục bộ trong hồ sơ sao lưu.
- Thêm build Maven để không phụ thuộc đường dẫn JavaFX trên máy cũ; FXML và ảnh có trong JAR.
- Thay `ArrayList.getLast()` bằng truy cập phần tử cuối tương thích Java 17.
- Đăng nhập thất bại hiển thị thông báo, không in mật khẩu ra console; đăng nhập thành công thoát vòng lặp.
- Chưa kiểm thử tương tác GUI tự động. Dữ liệu là mẫu trong bộ nhớ; không tuyên bố có lưu trữ lâu dài/phân quyền thật.
