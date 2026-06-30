package e3;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Handler f7760a;

    public static void a(Runnable runnable) {
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            runnable.run();
            return;
        }
        if (f7760a == null) {
            f7760a = new Handler(Looper.getMainLooper());
        }
        f7760a.post(runnable);
    }
}
