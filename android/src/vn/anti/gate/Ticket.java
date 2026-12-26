package vn.anti.gate;

final class Ticket {
    static final long LENGTH = 5L * 60 * 1000;
    static final String VN = "com.ss.android.ugc.trill";
    static final String GLOBAL = "com.zhiliaoapp.musically";

    static boolean isTikTok(String pkg) {
        return VN.equals(pkg) || GLOBAL.equals(pkg);
    }

    // A ticket is valid within one boot. Wall clock changes cannot extend it.
    static long left(long until, int grantedBoot, int currentBoot, long now) {
        if (grantedBoot != currentBoot || until <= now || now < 0) return 0;
        long left = until - now;
        return left <= LENGTH ? left : 0;
    }

    static boolean due(boolean inTikTok, boolean unlocked, long remaining) {
        return inTikTok && unlocked && remaining == 0;
    }
}
