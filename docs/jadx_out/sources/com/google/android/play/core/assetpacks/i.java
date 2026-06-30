package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class i extends y2.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f3060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f3061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ i2.h f3062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f3063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ v f3064f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(v vVar, i2.h hVar, int i7, String str, i2.h hVar2, int i8) {
        super(hVar);
        this.f3060b = i7;
        this.f3061c = str;
        this.f3062d = hVar2;
        this.f3063e = i8;
        this.f3064f = vVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, y2.y] */
    @Override // y2.j0
    protected final void a() {
        try {
            this.f3064f.f3265d.e().P(this.f3064f.f3262a, v.x(this.f3060b, this.f3061c), v.g(), new t(this.f3064f, this.f3062d, this.f3060b, this.f3061c, this.f3063e));
        } catch (RemoteException e8) {
            v.f3260g.c(e8, "notifyModuleCompleted", new Object[0]);
        }
    }
}
