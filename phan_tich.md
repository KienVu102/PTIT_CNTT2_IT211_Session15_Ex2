# Phân tích logic

## 1. Sự khác biệt về CSRF giữa Web truyền thống và REST API

| Tiêu chí | Ứng dụng Web truyền thống (Session-based) | Ứng dụng REST API (Stateless/Token-based) |
|----------|------------------------------------------|-------------------------------------------|
| Cơ chế quản lý | Sử dụng Session ở Server và Cookie (JSESSIONID) lưu ở trình duyệt để nhận diện người dùng tự động sau khi login. | Stateless. Không lưu session trên server. Client tự lưu Token (JWT) trong LocalStorage hoặc Secure Storage. |
| Cơ chế gửi Authentication | Trình duyệt tự động đính kèm Cookie vào mọi request gửi lên server. | Client phải đính kèm token thủ công vào HTTP Header (ví dụ Authorization: Bearer <token>). |
| Nguy cơ bị tấn công CSRF | Rất cao. Kẻ gian có thể dụ người dùng bấm vào link độc, trình duyệt tự gửi kèm Cookie chứa session hiện tại để thực thi hành động trái phép. | Rất thấp. Kẻ tấn công không thể tự động chèn custom Authorization Header khi người dùng click vào link lạ. |

## 2. Sự nguy hiểm khi vô hiệu hóa CSRF một cách mù quáng

Nếu một ứng dụng sử dụng cơ chế xác thực dựa trên Session và Cookie (như các trang Web Form truyền thống sử dụng JSP, Thymeleaf) mà vô hiệu hóa hoàn toàn CSRF, hệ thống sẽ đứng trước nguy cơ bị tấn công chiếm đoạt quyền thực thi hành động. Trình duyệt của nạn nhân sẽ tự động gửi kèm cookie phiên làm việc hợp lệ khi bị điều hướng ngầm tới các request thay đổi dữ liệu (POST, PUT, DELETE) từ một trang web độc hại, dẫn đến việc dữ liệu bị thay đổi trái phép mà người dùng không hề hay biết.