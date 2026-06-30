package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f1062b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1063a;

    public e(Context context) {
        this.f1063a = context.getApplicationContext();
    }

    public static e a(Context context) {
        u1.g.j(context);
        synchronized (e.class) {
            try {
                if (f1062b == null) {
                    p.a(context);
                    f1062b = new e(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1062b;
    }

    static final l b(PackageInfo packageInfo, l... lVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            m mVar = new m(packageInfo.signatures[0].toByteArray());
            for (int i7 = 0; i7 < lVarArr.length; i7++) {
                if (lVarArr[i7].equals(mVar)) {
                    return lVarArr[i7];
                }
            }
        }
        return null;
    }

    public static final boolean c(PackageInfo packageInfo, boolean z7) {
        PackageInfo packageInfo2;
        if (!z7) {
            packageInfo2 = packageInfo;
        } else if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z7 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z7 ? b(packageInfo2, o.f1137a) : b(packageInfo2, o.f1137a[0])) != null) {
                return true;
            }
        }
        return false;
    }
}
