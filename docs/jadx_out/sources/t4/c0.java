package t4;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SimpleDateFormat f10901a = new SimpleDateFormat("yyyy-MM-dd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SimpleDateFormat f10902b = new SimpleDateFormat("MM月dd日");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SimpleDateFormat f10903c = new SimpleDateFormat("yyyy-MM-dd");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static SimpleDateFormat f10904d = new SimpleDateFormat("yyyyMMdd_hhmmss");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static SimpleDateFormat f10905e = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static SimpleDateFormat f10906f = new SimpleDateFormat("yyyyMMdd-HHmmssSS");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SimpleDateFormat f10907g = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static SimpleDateFormat f10908h = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Date f10909i = new Date();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static long f10910j;

    public static String a(long j7) {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(j7));
    }

    public static String b(String str) {
        return str.substring(0, 4) + "-" + str.substring(4, 6) + "-" + str.substring(6, 8);
    }

    public static String c(long j7) {
        f10909i.setTime(j7);
        return f10902b.format(new Date(j7));
    }

    public static String d(long j7) {
        return f10905e.format(new Date(j7));
    }

    public static String e(long j7) {
        return f10906f.format(new Date(j7));
    }

    public static String f() {
        f10909i.setTime(System.currentTimeMillis());
        return f10903c.format(f10909i);
    }

    public static String g() {
        f10909i.setTime(System.currentTimeMillis());
        return f10904d.format(f10909i);
    }

    public static String h(Date date) {
        return f10907g.format(date);
    }

    public static long i() {
        long j7 = f10910j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f10910j = jCurrentTimeMillis;
        return jCurrentTimeMillis - j7;
    }

    public static String j(Date date) {
        return f10908h.format(date);
    }

    public static int k(String str) {
        if (e5.f.d(str)) {
            return 1;
        }
        try {
            Date date = f10901a.parse(str);
            if (date != null) {
                return Math.max(n(new Date()) - n(date), 0);
            }
            return 1;
        } catch (ParseException e8) {
            throw new RuntimeException(e8);
        }
    }

    public static void l() {
        f10910j = System.currentTimeMillis();
    }

    public static String m(int i7) {
        if (i7 <= 0) {
            return "00:00";
        }
        int i8 = i7 / 60;
        if (i8 < 60) {
            return o(i8) + ":" + o(i7 % 60);
        }
        int i9 = i8 / 60;
        if (i9 > 99) {
            return "99:59:59";
        }
        int i10 = i8 % 60;
        return o(i9) + ":" + o(i10) + ":" + o((i7 - (i9 * 3600)) - (i10 * 60));
    }

    private static int n(Date date) {
        int i7 = 0;
        int[] iArr = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int year = date.getYear() + 1900;
        int month = date.getMonth();
        int date2 = date.getDate();
        for (int i8 = 1; i8 < year; i8++) {
            i7 = ((i8 % 4 != 0 || i8 % 100 == 0) && i8 % 400 != 0) ? i7 + 365 : i7 + 366;
        }
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            iArr[2] = 29;
        }
        for (int i9 = 1; i9 < month; i9++) {
            i7 += iArr[i9];
        }
        return i7 + date2;
    }

    private static String o(int i7) {
        if (i7 < 0 || i7 >= 10) {
            return "" + i7;
        }
        return "0" + Integer.toString(i7);
    }
}
