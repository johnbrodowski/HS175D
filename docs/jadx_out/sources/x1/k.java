package x1;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static boolean a() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
