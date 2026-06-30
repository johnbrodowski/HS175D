package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class AssetPackState {
    public static AssetPackState a(String str, int i7, int i8, long j7, long j8, double d8, int i9, String str2, String str3) {
        return new m0(str, i7, i8, j7, j8, (int) Math.rint(100.0d * d8), i9, str2, str3);
    }

    static AssetPackState c(Bundle bundle, String str, m1 m1Var, w2 w2Var, e0 e0Var) {
        int iA = e0Var.a(bundle.getInt(z2.b.a(NotificationCompat.CATEGORY_STATUS, str)), str);
        int i7 = bundle.getInt(z2.b.a("error_code", str));
        long j7 = bundle.getLong(z2.b.a("bytes_downloaded", str));
        long j8 = bundle.getLong(z2.b.a("total_bytes_to_download", str));
        double dA = m1Var.a(str);
        long j9 = bundle.getLong(z2.b.a("pack_version", str));
        long j10 = bundle.getLong(z2.b.a("pack_base_version", str));
        int i8 = 1;
        int i9 = 4;
        if (iA != 4) {
            i9 = iA;
        } else if (j10 != 0 && j10 != j9) {
            i8 = 2;
        }
        return a(str, i9, i7, j7, j8, dA, i8, bundle.getString(z2.b.a("pack_version_tag", str), String.valueOf(bundle.getInt("app_version_code"))), w2Var.a(str));
    }

    public abstract String b();

    public abstract long d();

    public abstract int e();

    public abstract String f();

    public abstract String g();

    public abstract int h();

    public abstract long i();

    public abstract int j();

    public abstract int k();
}
