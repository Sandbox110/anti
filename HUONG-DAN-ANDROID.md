# ANTI · Thử cửa TikTok trên Android

**Phần 0 chỉ thử đường đi giữa TikTok, Chrome và MacroDroid.** Vé kéo dài 5 phút. Hãy thử khi máy đang mở khóa. Có thể tắt cả ba macro bất cứ lúc nào.

**Nếu chưa có GitHub Pages**, bạn có thể chép hai tệp HTML trong thư mục `Ban-thu` từ máy tính sang **Tải xuống** trên điện thoại qua cáp USB. Mở `ANTI-0.html` bằng Chrome. Tại hai bước mở trang web, thay bằng **[Mở tập tin](https://wiki.macrodroid.com/wiki/index.php/Action:_Open_File/vi) → Tên tệp tĩnh** → chọn tệp → kiểu `text/html` → Chrome.

| Bước | Tệp trên điện thoại |
| --- | --- |
| 4.6 · Khi vé hết | `ANTI-0-het-gio.html` |
| 5.3 · Khi mở TikTok | `ANTI-0.html` |

Tệp thử được phát riêng ngoài repo. Cách này chưa kiểm tra được việc đi từ HTTPS sang HTTP nội bộ. Nếu không chọn được Chrome hoặc trình xem tệp chặn JavaScript thì dùng hộp thoại dự phòng ở cuối hướng dẫn.

## 1. Chuẩn bị

1. Cài [MacroDroid của ArloSoft](https://play.google.com/store/apps/details?id=com.arlosoft.macrodroid), Chrome và TikTok. Bản miễn phí cho tối đa 5 macro. Cần 3 chỗ trống.
2. Mở [cửa thử khi Pages đã bật](https://sandbox110.github.io/anti/#app=tiktok) trong Chrome hoặc dùng tệp ở trên. Nếu thấy **Mở TikTok?**, trang đã sẵn sàng. Trước khi tạo macro, bấm nút có thể báo lỗi vì điện thoại chưa có nơi nhận lệnh.
3. Khi MacroDroid hỏi, vào **Cài đặt Android → Trợ năng → Ứng dụng đã cài đặt → MacroDroid** và bật dịch vụ chính. Dịch vụ này nhận biết app đang hiện trên màn hình. Đọc cảnh báo quyền của Android trước khi bật. Giữ **Buộc cơ chế kế thừa** tắt. Chỉ chế độ kế thừa mới cần **Truy cập sử dụng** cho sự kiện này. [Tài liệu nhận biết ứng dụng](https://wiki.macrodroid.com/wiki/index.php/Trigger:_Application_Launched/Closed/vi).
4. Trên Android 10 trở lên, cho phép MacroDroid **Hiển thị trên các ứng dụng khác** để [mở trình duyệt từ nền](https://wiki.macrodroid.com/wiki/index.php/Action:_Open_Website/vi). Trên Android 12 trở lên, nếu dùng hẹn giờ chính xác, cho phép **Báo thức và lời nhắc** khi được hỏi. Tên mục có thể khác đôi chút theo máy.
5. Vào **MacroDroid → Biến → +**. Thêm biến **toàn cục**, kiểu **số nguyên**, tên `anti_tiktok`, giá trị ban đầu `0`. Đây là giờ hết hạn. Số 0 nghĩa là chưa có vé.

Trong **Thêm macro**, dùng dấu **+** cạnh **Trình kích hoạt** để chọn lúc chạy, **Hành động** để chọn việc cần làm và **Ràng buộc** để chọn điều kiện. Tìm bằng tên tiếng Việt hoặc tiếng Anh ghi kèm. Dấu **…** bên ô nhập giúp chèn các giá trị trong ngoặc nhọn, gọi là *văn bản ma thuật*.

## 2. Cách đặt hai đường dẫn nhận lệnh

Áp dụng các thiết lập dưới đây cho cả **Về nhà** và **Vé** khi tạo ở bước 3 và 4. Không cần tạo macro riêng cho bước này.

1. Chọn trình kích hoạt **Yêu cầu máy chủ HTTP** (*HTTP Server Request*). Không chọn Webhook. Nhấn **Cài đặt máy chủ HTTP**, đặt cổng `8080`. Tắt **Hiển thị trang web** và **Cho phép truy cập vào nhật ký**. Cài đặt máy chủ dùng chung cho các macro HTTP.
2. Trong **Danh sách trắng địa chỉ IP** (*IP Address Whitelist*), chỉ thêm `127.0.0.1`. Để trống có thể cho phép máy khác cùng Wi-Fi gọi lệnh.
3. Trong **Biến cục bộ** của mỗi macro, tạo một biến chuỗi tên `anti_boqua`. Ở **Danh sách trắng biến** (*Variable Whitelist*), chỉ chọn `anti_boqua` và không dùng biến này cho hành động nào. Tuyệt đối không chọn `anti_tiktok`. Mục đích là ngăn tham số URL tự ghi đè giờ hết hạn. Ta kiểm tra cả chuỗi truy vấn riêng bên dưới.
4. Bật **Gửi phản hồi**, đặt mã `204`, để trống **Văn bản phản hồi**. Thêm tiêu đề `Cache-Control` với giá trị `no-store`. Bỏ các mục lưu nội dung, tệp hoặc tham số. Nếu phiên bản chỉ hỗ trợ `200`, để nội dung trống. Chrome có thể hiện trang trắng với mã này.
5. Mỗi macro dùng một **Ràng buộc → So sánh giá trị** (*Compare Values*). Chọn **Chuỗi**, vế trái `{http_query_string}`, dấu `=`, vế phải theo bảng. Tắt **Không phân biệt hoa thường** và **Regex**. Nhập đúng thứ tự, không có dấu `?` ở đầu.

| Macro | Ô đường dẫn | Vế phải |
| --- | --- | --- |
| Về nhà | `ve-nha` | `app=tiktok` |
| Vé | `ve` | `app=tiktok&phut=5` |

Nếu bản MacroDroid của bạn thiếu giới hạn IP hoặc giới hạn biến, hãy dùng **phương án dự phòng** bên dưới. Giới hạn IP vẫn cho phép ứng dụng khác trên chính điện thoại gọi lệnh. Các đường dẫn này không xác thực người gọi. [Tùy chọn máy chủ HTTP](https://wiki.macrodroid.com/wiki/index.php/Trigger:_HTTP_Server_Request/vi) và [cách so sánh giá trị](https://wiki.macrodroid.com/wiki/index.php/Constraint:_Compare_Values/vi).

## 3. Tạo macro đầu tiên · ANTI – Về nhà

1. Bấm **Thêm macro**. Đặt tên **ANTI – Về nhà**. Dùng thiết lập ở bước 2 với đường dẫn `ve-nha` và chuỗi `app=tiktok`.
2. Thêm hành động **Đặt biến** (*Set Variable*) → `anti_tiktok` → **Giá trị** → `0`.
3. Thêm **[Khởi chạy màn hình chính](https://wiki.macrodroid.com/wiki/index.php/Action:_Launch_Home_Screen/vi)** (*Launch Home Screen*). Lưu và bật macro.

**Thử ngay.** Từ trang ANTI, chạm **Thôi, không mở nữa**. Điện thoại cần về màn hình chính. Nếu chưa được, thử dán nguyên dòng sau vào thanh địa chỉ Chrome rồi nhấn Đi.

```text
http://127.0.0.1:8080/ve-nha?app=tiktok
```

## 4. Tạo macro thứ hai · ANTI – Vé

1. Tạo **ANTI – Vé**. Dùng thiết lập ở bước 2 với đường dẫn `ve` và chuỗi `app=tiktok&phut=5`.
2. Hành động đầu tiên là **Đặt biến → anti_tiktok → Biểu thức** (*Expression*). Nhập `{system_time} + 300`. Đây là giờ hiện tại theo giây cộng 5 phút. Luôn lưu vé **trước** khi mở app để tránh lặp.
3. Thêm **Khởi chạy ứng dụng** (*Launch Application*) → **TikTok**. Không chọn buộc mở phiên mới.
4. Thêm **Chờ trước hành động tiếp theo** (*Wait Before Next Action*) → **5 phút**, bật **Sử dụng báo thức** nếu có quyền.
5. Ngay **sau khi chờ**, thêm **Mệnh đề Nếu** (*If clause*). Đặt **VÀ** (*AND*) cho cả ba điều kiện sau. Hai phép so sánh dùng kiểu **Số nguyên**.
   - **Ứng dụng đang chạy** (*Application Running*) → **Đang chạy ở nền trước** → **TikTok**. Dùng dịch vụ trợ năng.
   - **So sánh giá trị** với `{v=anti_tiktok} > 0`. Bỏ qua vé đã hủy.
   - **So sánh giá trị** với `{v=anti_tiktok} < {system_time} + 1`. Bỏ qua vé đã gia hạn.
6. Giữa **Nếu** và **Kết thúc Nếu**, thêm **Mở trang web / HTTP GET**. Tắt **HTTP GET (không có trình duyệt)** và **Mã hóa URL các tham số**. Dán địa chỉ sau, chọn Chrome nếu được hỏi, rồi lưu và bật macro.

```text
https://sandbox110.github.io/anti/#het-gio=tiktok
```

Với **So sánh giá trị**, nhập phần bên trái vào ô thứ nhất, chọn dấu ở giữa, nhập phần bên phải vào ô thứ hai. Vì thời gian là số giây nguyên, “hết hạn nhỏ hơn bây giờ cộng 1” bao gồm đúng giây vé hết hạn. Chọn `{system_time}` theo giây, tránh `{system_time_ms}` theo mili giây. [Thời gian hệ thống](https://wiki.macrodroid.com/wiki/index.php/Magic_text), [đặt biến](https://wiki.macrodroid.com/wiki/index.php/Action:_Set_Variable/vi), [hẹn giờ](https://wiki.macrodroid.com/wiki/index.php/Action:_Wait_Before_Next_Action/vi) và [kiểm tra app ở nền trước](https://wiki.macrodroid.com/wiki/index.php/Constraint:_Application_Running/vi).

**Thử ngay.** Chạm **Lấy vé 5 phút** trên trang ANTI. TikTok cần mở và `anti_tiktok` phải lớn hơn 0. Nếu trang chưa có hoặc nút không hoạt động, dán dòng sau vào Chrome.

```text
http://127.0.0.1:8080/ve?app=tiktok&phut=5
```

Dùng lệnh **Về nhà** ở bước 3 để đưa vé về 0 trước khi thử cửa. Bấm Home của Android chỉ rời app và giữ vé.

## 5. Tạo macro cuối · ANTI – Cửa

1. Tạo **ANTI – Cửa**. Ở **Trình kích hoạt**, chọn **Ứng dụng khởi chạy / đóng** (*Application Launched/Closed*) → **Ứng dụng khởi chạy** → chọn **chỉ TikTok**.
2. Ở **Ràng buộc**, thêm **So sánh giá trị → Số nguyên**. Ô trái nhập `{v=anti_tiktok}`, chọn `<`, ô phải nhập `{system_time} + 1`. Khi vé còn hạn, macro tự bỏ qua.
3. Ở **Hành động**, chọn **Mở trang web / HTTP GET**. Dùng cùng hai tùy chọn đã tắt ở bước 4.6, dán dòng sau, lưu và bật.

```text
https://sandbox110.github.io/anti/#app=tiktok
```

Phần sau dấu `#` [ở lại trong trình duyệt](https://developer.mozilla.org/en-US/docs/Web/URI/Reference/Fragment). Trang cũng hiểu `?app=tiktok` và `?het-gio=tiktok`, nhưng dùng dấu `?` sẽ gửi tên app trong yêu cầu tải trang. [GitHub Pages ghi IP truy cập](https://docs.github.com/en/pages/getting-started-with-github-pages/what-is-github-pages#data-collection). Bản thử không có phân tích hành vi, không lưu nhật ký trong trang và chưa dùng được ngoại tuyến. Liên kết có thể nằm trong lịch sử Chrome.

## 6. Thử một vòng

| Thao tác | Kết quả cần thấy |
| --- | --- |
| Mở TikTok khi vé bằng 0 | Chrome mở cửa **Mở TikTok?** |
| Chạm **Thôi, không mở nữa** | Về màn hình chính. Mở TikTok lại sẽ gặp cửa |
| Chạm **Lấy vé 5 phút** | Vào TikTok, không bật lại cửa ngay |
| Bấm Home của Android rồi mở lại TikTok trong 5 phút | Vào thẳng TikTok |
| Để TikTok ở trước màn hình, giữ máy mở khóa đến hết 5 phút | Thấy **Đã hết 5 phút**. Chọn về nhà hoặc lấy vé mới |
| Thử một vé khác, rời TikTok trước hạn | Không mở cửa đè lên app khác. Lần sau vào TikTok khi vé đã hết mới thấy cửa |

Để kiểm tra việc từ chối lệnh sai, khi vé bằng 0 hãy dán `http://127.0.0.1:8080/ve?app=tiktok&phut=99` vào Chrome. TikTok phải đứng yên và vé vẫn bằng 0. Có thể thử lại với `app=x&phut=5`.

### Nếu mắc ở một bước

- **Không thấy cửa** — Kiểm tra công tắc chính, macro Cửa, giá trị vé, dịch vụ Trợ năng và quyền Hiển thị trên các ứng dụng khác. Thử mở đường dẫn ở bước 5 bằng tay.
- **Chrome báo không kết nối được** — Thử đường dẫn nội bộ ở bước 3 trên chính điện thoại. Kiểm tra cổng, đường dẫn và IP cho phép. Giữ giới hạn IP. Đừng thay bằng địa chỉ Wi-Fi.
- **Có phản hồi nhưng không thấy hành động** — Phản hồi trống chỉ cho biết đã nhận yêu cầu. Kiểm tra **Nhật ký hệ thống** trong MacroDroid, dấu `=`, thứ tự tham số và chữ thường. Giữ điều kiện kiểm tra trước mọi thao tác cấp hoặc xóa vé.
- **Dán đường dẫn nội bộ chạy, chạm nút không chạy** — Kiểm tra Chrome có hỏi quyền kết nối nội bộ hay hiện cảnh báo không. Chỉ cân nhắc cấp quyền cho đúng trang ANTI. Đừng tắt bảo vệ chung của Chrome. Trang dùng chuyển trang chính khi bấm, không dùng `fetch`. [Chrome 147 mô tả trường hợp này](https://developer.chrome.com/release-notes/147#local-network-access-lna), phiên bản và cài đặt trên máy cần thử thực tế.
- **Lặp cửa ngay sau khi cấp vé** — Kiểm tra macro Vé lưu biến toàn cục trước khi mở TikTok. Hai macro phải dùng cùng biến, cùng đơn vị giây.
- **Hết giờ vẫn ở TikTok** — Kiểm tra quyền báo thức, tùy chọn chờ, phần **Nếu** nằm sau bước chờ và chọn đúng TikTok ở nền trước. Nếu Android dừng MacroDroid giữa chừng, phép kiểm tra ở lần mở sau vẫn dùng giờ hết hạn đã lưu.

### Phương án dự phòng nếu Chrome không chuyển được

Có thể thử hoàn toàn trên điện thoại theo cách này, kể cả khi chưa có trang HTTPS. Phép thử này chỉ kiểm tra vé và việc nhận biết TikTok.

1. Tắt **Vé** và **Về nhà**. Giữ trình kích hoạt và ràng buộc của **Cửa**. Thay hành động mở trang bằng **[Hộp thoại lựa chọn](https://wiki.macrodroid.com/wiki/index.php/Action:_Selection_Dialog/vi)** → **Xác định thủ công**.
2. Thêm đúng thứ tự **Thôi, không mở nữa** / **5 phút** / **10 phút** / **15 phút**. Lưu *chỉ mục* vào biến số nguyên cục bộ `chon`. Chỉ mục bắt đầu từ 0. Bật **Tiếp tục macro khi ấn trở lại** để nút quay lại trả về −1. Không đặt lựa chọn tự động.
3. Thêm **Nếu** với hai điều kiện số nguyên `{lv=chon} > 0` **VÀ** `{lv=chon} < 4`. Trong nhánh này, đặt biến số nguyên cục bộ `phutVe` bằng biểu thức `{lv=chon} * 5`. Đặt `anti_tiktok` bằng biểu thức `{system_time} + {lv=phutVe} * 60`.
4. Vẫn trong nhánh đó, thêm **Chờ** → chọn biến `phutVe` → **Phút**. TikTok đang ở dưới hộp thoại. Sau khi chờ, tạo **Nếu** lồng bên trong với ba điều kiện ở bước 4.5. Nếu thỏa, chọn **[Chạy Macro](https://wiki.macrodroid.com/wiki/index.php/Action:_Macro_Run/vi) → Macro này**. Giữ kiểm tra ràng buộc và bỏ chặn chờ macro con hoàn tất.
5. Thêm **Ngược lại** (*Else*) cho **Nếu ngoài cùng**. Đặt `anti_tiktok` về `0`, rồi **Khởi chạy màn hình chính**. Lưu và thử lại bằng vé 5 phút.

Khi báo kết quả, chỉ cần ghi dòng đầu tiên chưa đúng, phiên bản Chrome và MacroDroid nếu biết. Không cần gửi nhật ký riêng tư.
