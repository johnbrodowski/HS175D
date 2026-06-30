package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class l extends y2.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f3126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f3127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f3128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f3129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ i2.h f3130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ v f3131g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l(v vVar, i2.h hVar, int i7, String str, String str2, int i8, i2.h hVar2) {
        super(hVar);
        this.f3126b = i7;
        this.f3127c = str;
        this.f3128d = str2;
        this.f3129e = i8;
        this.f3130f = hVar2;
        this.f3131g = vVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, y2.y] */
    @Override // y2.j0
    protected final void a() {
        try {
            this.f3131g.f3265d.e().e0(this.f3131g.f3262a, v.k(this.f3126b, this.f3127c, this.f3128d, this.f3129e), v.g(), new p(this.f3131g, this.f3130f));
        } catch (RemoteException e8) {
            v.f3260g.b("getChunkFileDescriptor(%s, %s, %d, session=%d)", this.f3127c, this.f3128d, Integer.valueOf(this.f3129e), Integer.valueOf(this.f3126b));
            this.f3130f.d(new RuntimeException(e8));
        }
    }
}
