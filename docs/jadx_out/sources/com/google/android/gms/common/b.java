package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f1033a = d.f1036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f1034b = new b();

    b() {
    }

    public static b e() {
        return f1034b;
    }

    public Intent a(Context context, int i7, String str) {
        if (i7 != 1 && i7 != 2) {
            if (i7 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && x1.f.b(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f1033a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(y1.b.a(context).c(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    public PendingIntent b(Context context, int i7, int i8) {
        return c(context, i7, i8, null);
    }

    public PendingIntent c(Context context, int i7, int i8, String str) {
        Intent intentA = a(context, i7, str);
        if (intentA == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i8, intentA, c2.d.f432a | 134217728);
    }

    public String d(int i7) {
        return d.a(i7);
    }

    public int f(Context context) {
        return g(context, f1033a);
    }

    public int g(Context context, int i7) {
        int iD = d.d(context, i7);
        if (d.e(context, iD)) {
            return 18;
        }
        return iD;
    }

    public boolean h(int i7) {
        return d.g(i7);
    }
}
