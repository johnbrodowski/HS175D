package t4;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f10962a;

    public static boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f10962a < 1000) {
            return true;
        }
        f10962a = jCurrentTimeMillis;
        return false;
    }

    public static boolean b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f10962a < 2000) {
            return true;
        }
        f10962a = jCurrentTimeMillis;
        return false;
    }
}
