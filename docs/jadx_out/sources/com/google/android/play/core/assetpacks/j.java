package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class j extends y2.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f3078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ i2.h f3079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ v f3080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(v vVar, i2.h hVar, int i7, i2.h hVar2) {
        super(hVar);
        this.f3078b = i7;
        this.f3079c = hVar2;
        this.f3080d = vVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, y2.y] */
    @Override // y2.j0
    protected final void a() {
        try {
            this.f3080d.f3265d.e().A(this.f3080d.f3262a, v.h(this.f3078b), v.g(), new u(this.f3080d, this.f3079c));
        } catch (RemoteException e8) {
            v.f3260g.c(e8, "notifySessionFailed", new Object[0]);
        }
    }
}
