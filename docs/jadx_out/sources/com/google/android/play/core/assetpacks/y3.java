package com.google.android.play.core.assetpacks;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class y3 implements y2.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y2.t f3303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y2.t f3304b;

    public y3(y2.t tVar, y2.t tVar2) {
        this.f3303a = tVar;
        this.f3304b = tVar2;
    }

    @Override // y2.t
    public final /* bridge */ /* synthetic */ Object a() {
        Object objA = this.f3303a.a();
        Context contextB = ((a4) this.f3304b).b();
        r3 r3Var = (r3) objA;
        y2.e.a(contextB.getPackageManager(), new ComponentName(contextB.getPackageName(), "com.google.android.play.core.assetpacks.AssetPackExtractionService"), 4);
        y2.e.a(contextB.getPackageManager(), new ComponentName(contextB.getPackageName(), "com.google.android.play.core.assetpacks.ExtractionForegroundService"), 4);
        y2.p.a(r3Var);
        return r3Var;
    }
}
