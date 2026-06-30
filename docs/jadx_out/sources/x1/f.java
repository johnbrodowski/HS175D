package x1;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f12791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f12792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f12793c;

    public static boolean a(Context context) {
        return e(context.getPackageManager());
    }

    public static boolean b(Context context) {
        if (a(context) && !i.f()) {
            return true;
        }
        if (c(context)) {
            return !i.g() || i.h();
        }
        return false;
    }

    public static boolean c(Context context) {
        if (f12792b == null) {
            boolean z7 = false;
            if (i.e() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z7 = true;
            }
            f12792b = Boolean.valueOf(z7);
        }
        return f12792b.booleanValue();
    }

    public static boolean d(Context context) {
        if (f12793c == null) {
            boolean z7 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z7 = false;
            }
            f12793c = Boolean.valueOf(z7);
        }
        return f12793c.booleanValue();
    }

    public static boolean e(PackageManager packageManager) {
        if (f12791a == null) {
            boolean z7 = false;
            if (i.d() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z7 = true;
            }
            f12791a = Boolean.valueOf(z7);
        }
        return f12791a.booleanValue();
    }
}
