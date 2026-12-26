package vn.anti.gate;

public final class TicketTest {
    private static int count;
    private static void check(String label, boolean value) {
        if (!value) throw new AssertionError(label);
        System.out.println("PASS  " + label);
        count++;
    }

    public static void main(String[] args) {
        check("TikTok VN", Ticket.isTikTok("com.ss.android.ugc.trill"));
        check("TikTok quoc te", Ticket.isTikTok("com.zhiliaoapp.musically"));
        check("Khong nhan goi gia mao", !Ticket.isTikTok("com.ss.android.ugc.trill.demo"));
        check("Bo qua app khac", !Ticket.isTikTok("com.android.settings"));
        check("Bo qua ten rong", !Ticket.isTikTok(null));
        int boot = 14;
        long start = 86_280_000L;
        long until = start + Ticket.LENGTH;
        check("Chua cap ve", Ticket.left(0, boot, boot, start) == 0);
        check("Dung 5 phut", Ticket.left(until, boot, boot, start) == 300_000);
        check("Qua nua dem", Ticket.left(until, boot, boot, 86_400_000L) == 180_000);
        check("Con 1 ms", Ticket.left(until, boot, boot, until - 1) == 1);
        check("Dung moc het han", Ticket.left(until, boot, boot, until) == 0);
        check("Sau khi het han", Ticket.left(until, boot, boot, until + 1) == 0);
        check("Khoi dong lai", Ticket.left(until, boot, boot + 1, start) == 0);
        check("Gio het han sai", Ticket.left(until + 1, boot, boot, start) == 0);
        check("Khong chan khi co ve", !Ticket.due(true, true, 1));
        check("Het han khi dung TikTok", Ticket.due(true, true, 0));
        check("Khong de len app khac", !Ticket.due(false, true, 0));
        check("Khong hien tren man hinh khoa", !Ticket.due(true, false, 0));
        check("Bo qua hen cu neu ve duoc gia han",
                !Ticket.due(true, true, Ticket.left(until + Ticket.LENGTH, boot, boot, until)));
        System.out.println(count + " checks passed");
    }
}
