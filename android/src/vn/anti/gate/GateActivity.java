package vn.anti.gate;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedDispatcher;

public final class GateActivity extends Activity {
    static final String EXPIRED = "expired";
    private TicketStore ticket;
    private boolean decided;

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        ticket = new TicketStore(this);
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    OnBackInvokedDispatcher.PRIORITY_DEFAULT, this::goHome);
        }
        showGate(getIntent().getBooleanExtra(EXPIRED, false));
    }

    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        showGate(intent.getBooleanExtra(EXPIRED, false));
    }

    private void showGate(boolean expired) {
        Screen.show(this, expired ? "Đã hết 5 phút" : "Mở TikTok?",
                expired ? "Bạn muốn dừng ở đây hay mở TikTok thêm 5 phút?"
                        : "Nếu bạn vẫn ở TikTok sau 5 phút, ANTI sẽ hỏi lại.",
                "Thôi, không mở nữa", R.drawable.home, this::goHome,
                "Lấy vé 5 phút", R.drawable.ticket, this::grant);
    }

    private void grant() {
        if (decided) return;
        decided = true;
        ticket.grant();
        // TikTok is already under this separate task. Resume it without a relaunch.
        finishAndRemoveTask();
    }

    private void goHome() {
        if (decided) return;
        decided = true;
        ticket.clear();
        startActivity(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_NO_ANIMATION));
        finishAndRemoveTask();
    }

    @Override public void onBackPressed() { goHome(); }
}
