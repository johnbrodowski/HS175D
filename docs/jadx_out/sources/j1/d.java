package j1;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f8588a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double a(long j7) {
        return (b() - j7) * f8588a;
    }

    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
