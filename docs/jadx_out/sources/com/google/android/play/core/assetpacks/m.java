package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class m extends y2.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i2.h f3146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ v f3147c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(v vVar, i2.h hVar, i2.h hVar2) {
        super(hVar);
        this.f3146b = hVar2;
        this.f3147c = vVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, y2.y] */
    @Override // y2.j0
    protected final void a() {
        try {
            this.f3147c.f3266e.e().f0(this.f3147c.f3262a, v.g(), new r(this.f3147c, this.f3146b));
        } catch (RemoteException e8) {
            v.f3260g.c(e8, "keepAlive", new Object[0]);
        }
    }
}
