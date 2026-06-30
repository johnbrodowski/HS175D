package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class h extends y2.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f3045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f3046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f3047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f3048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ i2.h f3049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ v f3050g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(v vVar, i2.h hVar, int i7, String str, String str2, int i8, i2.h hVar2) {
        super(hVar);
        this.f3045b = i7;
        this.f3046c = str;
        this.f3047d = str2;
        this.f3048e = i8;
        this.f3049f = hVar2;
        this.f3050g = vVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, y2.y] */
    @Override // y2.j0
    protected final void a() {
        try {
            this.f3050g.f3265d.e().g0(this.f3050g.f3262a, v.k(this.f3045b, this.f3046c, this.f3047d, this.f3048e), v.g(), new s(this.f3050g, this.f3049f));
        } catch (RemoteException e8) {
            v.f3260g.c(e8, "notifyChunkTransferred", new Object[0]);
        }
    }
}
