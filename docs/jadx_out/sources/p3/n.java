package p3;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f10063a;

    public static long a() {
        long jCurrentTimeMillis = System.currentTimeMillis() - f10063a;
        f10063a = System.currentTimeMillis();
        return jCurrentTimeMillis;
    }
}
