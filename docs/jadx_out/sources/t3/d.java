package t3;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f10877a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String[] f10878b = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.RECORD_AUDIO", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADMIN", "android.permission.CALL_PHONE", "android.permission.CAMERA"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String[] f10879c = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    public static String[] a() {
        return Build.VERSION.SDK_INT > 31 ? f10878b : f10879c;
    }
}
