package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class k2 implements y2.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y2.t f3118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y2.t f3119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y2.t f3120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y2.t f3121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y2.t f3122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y2.t f3123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y2.t f3124g;

    public k2(y2.t tVar, y2.t tVar2, y2.t tVar3, y2.t tVar4, y2.t tVar5, y2.t tVar6, y2.t tVar7) {
        this.f3118a = tVar;
        this.f3119b = tVar2;
        this.f3120c = tVar3;
        this.f3121d = tVar4;
        this.f3122e = tVar5;
        this.f3123f = tVar6;
        this.f3124g = tVar7;
    }

    @Override // y2.t
    public final /* bridge */ /* synthetic */ Object a() {
        String str = (String) this.f3118a.a();
        Object objA = this.f3119b.a();
        Object objA2 = this.f3120c.a();
        Context contextB = ((a4) this.f3121d).b();
        Object objA3 = this.f3122e.a();
        return new j2(str != null ? new File(contextB.getExternalFilesDir(null), str) : contextB.getExternalFilesDir(null), (b0) objA, (m1) objA2, contextB, (y2) objA3, y2.o.c(y2.s.a(this.f3123f)), (w2) this.f3124g.a());
    }
}
