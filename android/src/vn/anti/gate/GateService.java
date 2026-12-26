package vn.anti.gate;

import android.accessibilityservice.AccessibilityService;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;

public final class GateService extends AccessibilityService {
    static boolean connected;
    private TicketStore ticket;
    private boolean inTikTok;
    private long openingUntil;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable timeout = () -> check(true);
    private final BroadcastReceiver screen = new BroadcastReceiver() {
        @Override public void onReceive(Context context, Intent intent) {
            if (Intent.ACTION_SCREEN_OFF.equals(intent.getAction())) handler.removeCallbacks(timeout);
            else if (inTikTok) check(true);
        }
    };

    @Override protected void onServiceConnected() {
        ticket = new TicketStore(this);
        IntentFilter filter = new IntentFilter(Intent.ACTION_SCREEN_OFF);
        filter.addAction(Intent.ACTION_USER_PRESENT);
        filter.addAction(Intent.ACTION_SCREEN_ON);
        if (Build.VERSION.SDK_INT >= 33) registerReceiver(screen, filter, Context.RECEIVER_NOT_EXPORTED);
        else registerReceiver(screen, filter);
        connected = true;
    }

    @Override public void onAccessibilityEvent(AccessibilityEvent event) {
        if (!connected || event.getEventType() != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return;
        CharSequence pkg = event.getPackageName();
        if (pkg == null) return;
        if (!Ticket.isTikTok(pkg.toString())) {
            inTikTok = false;
            openingUntil = 0;
            handler.removeCallbacks(timeout);
            return;
        }
        // One launch can emit several events before Android shows the gate.
        if (SystemClock.elapsedRealtime() < openingUntil) return;
        boolean wasInTikTok = inTikTok;
        inTikTok = true;
        check(wasInTikTok);
    }

    private void check(boolean expired) {
        handler.removeCallbacks(timeout);
        if (!connected || !inTikTok) return;
        boolean unlocked = getSystemService(PowerManager.class).isInteractive()
                && !getSystemService(KeyguardManager.class).isKeyguardLocked();
        long left = ticket.remaining();
        if (Ticket.due(inTikTok, unlocked, left)) {
            inTikTok = false;
            openingUntil = SystemClock.elapsedRealtime() + 1500;
            Intent gate = new Intent(this, GateActivity.class)
                    .putExtra(GateActivity.EXPIRED, expired)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(gate);
        } else if (unlocked && left > 0) {
            handler.postDelayed(timeout, left);
        }
    }

    @Override public void onInterrupt() {}

    @Override public void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        if (connected) unregisterReceiver(screen);
        connected = false;
        inTikTok = false;
        super.onDestroy();
    }
}
