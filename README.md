# HUST Book Store — bài tập OOP

Ứng dụng JavaFX quản lý cửa hàng sách, sản phẩm, khách hàng, nhân viên, đơn hàng, chi phí và thống kê. Điểm chạy chính là `store.Store`; các lớp TestGUI/TestFXML là ví dụ riêng.

## Chạy

Cần JDK 17 trở lên và Maven. JavaFX 21.0.7 được tải bằng Maven; không cần đường dẫn SDK trong máy của tác giả.

```sh
mvn clean package
mvn javafx:run
```

FXML và ảnh trong `ProjectOOP/src` được đóng gói cùng classpath. Có thể mở `pom.xml` bằng IDE thay vì dùng cấu hình Eclipse trỏ đến `C:/Users/Admin/Downloads` cũ.

## Phạm vi

Đây là bài tập chạy cục bộ với dữ liệu mẫu trong bộ nhớ. Dữ liệu trở về mẫu sau khi khởi động lại. Menu Manager/Employee phục vụ minh họa, chưa có phân quyền sản phẩm thực tế. Không dùng tài khoản hoặc dữ liệu khách hàng thật. Build thành công không thay thế kiểm thử tương tác trên màn hình.

Các file `.class`, `bin` và cấu hình IDE cũ đã được bỏ khỏi bản nguồn hiện tại; lịch sử Git vẫn được giữ.
