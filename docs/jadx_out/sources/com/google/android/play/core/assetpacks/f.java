package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class f extends y2.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f3019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ i2.h f3020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ v f3021d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(v vVar, i2.h hVar, List list, i2.h hVar2) {
        super(hVar);
        this.f3019b = list;
        this.f3020c = hVar2;
        this.f3021d = vVar;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [android.os.IInterface, y2.y] */
    @Override // y2.j0
    protected final void a() {
        try {
            this.f3021d.f3265d.e().m(this.f3021d.f3262a, v.t(this.f3019b), v.g(), new o(this.f3021d, this.f3020c));
        } catch (RemoteException e8) {
            v.f3260g.c(e8, "cancelDownloads(%s)", this.f3019b);
        }
    }
}
