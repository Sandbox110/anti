# ANTI cho Android · Phần 0

[Tải ANTI-0.apk](https://github.com/Sandbox110/anti/releases/download/android-v0.1/ANTI-0.apk) · [Xem bản phát hành](https://github.com/Sandbox110/anti/releases/tag/android-v0.1)

Bản thử dành cho Android 8 trở lên và TikTok bản thường. Cửa, nút về nhà và vé 5 phút chạy ngay trên điện thoại. Bạn không cần MacroDroid, trình duyệt hoặc máy chủ để dùng ANTI sau khi cài.

## Cài trên điện thoại

1. Nếu đã tạo 3 macro ANTI, tắt chúng trước để tránh mở hai cửa.
2. Mở tệp **ANTI-0.apk** vừa tải, chọn **Cài đặt**. Đây là bản thử cài trực tiếp ngoài Google Play. Nếu Android hỏi quyền cài ứng dụng từ nguồn này, chỉ cấp cho ứng dụng đang mở tệp khi bạn tin tưởng nguồn và tắt lại sau khi cài. [Hướng dẫn của Android](https://support.google.com/android/answer/9457058?hl=vi).
3. Mở **ANTI → Mở cài đặt Trợ năng → ANTI**. Tùy máy, ANTI nằm trong **Ứng dụng đã tải xuống** hoặc **Dịch vụ đã cài đặt**. Đọc kỹ cảnh báo rồi bật **Sử dụng ANTI** nếu bạn đồng ý. Không cần bật phím tắt.
4. Nếu Android chặn cài đặt bị hạn chế, xem [giải thích và hướng dẫn của Google](https://support.google.com/android/answer/12623953?hl=vi). Chỉ tiếp tục nếu bạn tin tưởng bản APK. Không cần tắt Play Protect.
5. Quay lại ANTI. Khi thấy **Cửa đã bật**, chọn **Thử mở TikTok** hoặc mở TikTok từ biểu tượng trên màn hình chính.

## Thử cửa

| Bạn làm | Kết quả mong đợi |
| --- | --- |
| Mở TikTok lần đầu | Cửa **Mở TikTok?** xuất hiện |
| Chọn **Thôi, không mở nữa** hoặc bấm Quay lại | Trở về màn hình chính |
| Mở lại TikTok, chạm **Lấy vé 5 phút** | Cửa đóng, tiếp tục trong TikTok |
| Bấm Home rồi vào lại trước khi đủ 5 phút | Vào thẳng TikTok, thời hạn cũ giữ nguyên |
| Giữ TikTok ở trước màn hình đến hết 5 phút | Thấy **Đã hết 5 phút** và hai lựa chọn |
| Rời TikTok trước hạn, dùng ứng dụng khác | Cửa không chen ngang. Lần tới mở TikTok sau hạn sẽ gặp cửa |

Muốn tắt, vào **Cài đặt → Trợ năng → ANTI** và tắt **Sử dụng ANTI**. Có thể gỡ ANTI như các ứng dụng khác.

## Quyền và giới hạn

- Trợ năng là quyền mạnh. ANTI nhận sự kiện đổi cửa sổ của các ứng dụng để biết khi nào bạn đến và rời TikTok. Mã chỉ so sánh tên gói, không đọc chữ trên màn hình, chụp màn hình, thực hiện cử chỉ hoặc lưu lịch sử ứng dụng. Xem [khai báo dịch vụ](res/xml/service.xml) và [mã xử lý](src/vn/anti/gate/GateService.java).
- [Manifest](AndroidManifest.xml) không xin quyền Internet, thông báo, đọc bộ nhớ dùng chung hay hiển thị trên ứng dụng khác. ANTI lưu riêng mốc hết hạn và số lần khởi động hệ thống tại lúc cấp vé. Đổi giờ, qua nửa đêm hoặc mở lại không làm dài vé. Khởi động lại điện thoại làm vé hết hiệu lực.
- Android báo sự kiện sau khi cửa sổ ứng dụng xuất hiện. Có thể thấy TikTok trong giây lát. Bản này nhận `com.ss.android.ugc.trill` và `com.zhiliaoapp.musically`. TikTok Lite, trình duyệt, chia đôi màn hình và hồ sơ nhân bản chưa được kiểm chứng.
- Máy ảo Android 15 dùng cửa sổ thử trống mang mã gói TikTok Việt Nam. Cần xác nhận riêng trên điện thoại có TikTok thật. Nếu gặp lỗi, ghi lại tên máy, phiên bản Android và bước gặp lỗi. Không cần gửi lịch sử dùng máy.

## Kiểm tra và đóng gói trên Windows

Mã Java thuần, không dùng thư viện ngoài. Cài JDK 21, Android SDK Platform 36 và Build Tools 36.0.0. Đặt `JAVA_HOME` và `ANDROID_HOME` trỏ đến hai thư mục tương ứng. Từ thư mục gốc dự án, chạy PowerShell.

```powershell
.\android\test.ps1
.\android\build.ps1
```

Tệp xuất ở `android/build/ANTI-0.apk`. Lần chạy đầu tạo khóa ký riêng ở `%LOCALAPPDATA%\ANTI\signing`. Mật khẩu được bảo vệ bằng Windows DPAPI cho tài khoản hiện tại. Giữ an toàn cả khóa và mật khẩu để ký các bản cập nhật. Bản tự biên dịch bằng khóa khác sẽ không cài đè được lên bản phát hành.
