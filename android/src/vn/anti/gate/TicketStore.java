package vn.anti.gate;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;

final class TicketStore {
    private final SharedPreferences prefs;
    private final int boot;

    TicketStore(Context context) {
        prefs = context.getSharedPreferences("tiktok", Context.MODE_PRIVATE);
        boot = Settings.Global.getInt(context.getContentResolver(), Settings.Global.BOOT_COUNT, -1);
    }

    long remaining() {
        return Ticket.left(prefs.getLong("until", 0), prefs.getInt("boot", -2),
                boot, SystemClock.elapsedRealtime());
    }

    void grant() {
        // apply() updates the in-process value before control returns to TikTok.
        prefs.edit().putInt("boot", boot)
                .putLong("until", SystemClock.elapsedRealtime() + Ticket.LENGTH).apply();
    }

    void clear() {
        prefs.edit().clear().apply();
    }
}
