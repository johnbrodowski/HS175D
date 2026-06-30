package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f3275a;

    static synchronized d a(Context context) {
        try {
            if (f3275a == null) {
                b1 b1Var = new b1(null);
                b1Var.b(new v3(y2.f.a(context)));
                f3275a = b1Var.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3275a;
    }
}
