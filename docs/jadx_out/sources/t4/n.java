package t4;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static double f10961a = 6371.393d;

    public static float a(double d8, double d9, double d10, double d11) {
        double dB = b(d8);
        double dB2 = b(d10);
        return Math.round(Math.asin(Math.sqrt(Math.pow(Math.sin((dB - dB2) / 2.0d), 2.0d) + (Math.cos(dB) * Math.cos(dB2) * Math.pow(Math.sin((b(d9) - b(d11)) / 2.0d), 2.0d)))) * 2.0d * f10961a * 1000.0d);
    }

    private static double b(double d8) {
        return (d8 * 3.141592653589793d) / 180.0d;
    }
}
