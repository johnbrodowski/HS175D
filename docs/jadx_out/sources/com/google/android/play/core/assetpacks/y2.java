package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
final class y2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y2.i0 f3300c = new y2.i0("PackageStateCache");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3302b = -1;

    y2(Context context) {
        this.f3301a = context;
    }

    public final synchronized int a() {
        if (this.f3302b == -1) {
            try {
                this.f3302b = this.f3301a.getPackageManager().getPackageInfo(this.f3301a.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                f3300c.b("The current version of the app could not be retrieved", new Object[0]);
            }
        }
        return this.f3302b;
    }
}
