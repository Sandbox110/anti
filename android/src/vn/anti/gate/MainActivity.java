package vn.anti.gate;

import android.app.Activity;
import android.content.Intent;
import android.provider.Settings;

public final class MainActivity extends Activity {
    @Override protected void onResume() {
        super.onResume();
        if (!GateService.connected) {
            Screen.show(this, "Bật cửa TikTok",
                    "Trong Trợ năng, chọn ANTI rồi bật dịch vụ. ANTI dùng tên ứng dụng khi cửa sổ thay đổi để nhận biết TikTok. Không đọc nội dung màn hình hay kết nối mạng.",
                    "Mở cài đặt Trợ năng", 0, this::accessibility, null, 0, null);
            return;
        }

        Intent tiktok = getPackageManager().getLaunchIntentForPackage(Ticket.VN);
        if (tiktok == null) tiktok = getPackageManager().getLaunchIntentForPackage(Ticket.GLOBAL);
        if (tiktok == null) {
            Screen.show(this, "Cửa đã bật",
                    "ANTI chưa tìm thấy TikTok bản thường trên máy. Hãy mở TikTok từ màn hình chính để thử.",
                    "Về màn hình chính", R.drawable.home, () -> {
                        startActivity(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME));
                        finish();
                    },
                    "Cài đặt Trợ năng", 0, this::accessibility);
            return;
        }
        Intent launch = tiktok;
        boolean valid = new TicketStore(this).remaining() > 0;
        Screen.show(this, "Cửa đã bật",
                valid ? "Vé 5 phút vẫn còn hạn. Bạn có thể vào lại TikTok mà không gặp cửa."
                      : "Thử mở TikTok. Khi cửa hiện ra, bạn có thể về nhà hoặc lấy vé 5 phút.",
                "Thử mở TikTok", 0, () -> startActivity(launch),
                "Cài đặt Trợ năng", 0, this::accessibility);
    }

    private void accessibility() {
        startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
    }
}
