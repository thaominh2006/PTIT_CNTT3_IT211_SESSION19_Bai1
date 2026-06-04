# Phân tích nguyên nhân Token hết hạn sớm

## Vấn đề chính
Access Token được cấu hình với thời gian sống chỉ **30 giây**, trong khi yêu cầu nghiệp vụ ban đầu yêu cầu **15 phút**.

## Chi tiết phân tích
Cấu hình hiện tại: `TimeUnit.SECONDS.toMillis(30)` → 30 giây = 30,000 ms
Yêu cầu đúng: 15 phút = 900 giây = 900,000 ms
Chênh lệch: 30 lần ngắn hơn → token hết hạn quá nhanh → người dùng phải đăng nhập liên tục.

## Giải pháp sửa code
Sửa dòng khai báo `ACCESS_TOKEN_EXPIRATION_MS` trong class TokenService từ:
`private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30);`
thành:
`private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.MINUTES.toMillis(15);`