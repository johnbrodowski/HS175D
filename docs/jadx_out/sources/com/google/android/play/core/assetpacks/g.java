package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class g extends y2.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f3031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ i2.h f3032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ v f3033d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(v vVar, i2.h hVar, Map map, i2.h hVar2) {
        super(hVar);
        this.f3031b = map;
        this.f3032c = hVar2;
        this.f3033d = vVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, y2.y] */
    @Override // y2.j0
    protected final void a() {
        try {
            this.f3033d.f3265d.e().O(this.f3033d.f3262a, v.n(this.f3031b), new q(this.f3033d, this.f3032c));
        } catch (RemoteException e8) {
            v.f3260g.c(e8, "syncPacks", new Object[0]);
            this.f3032c.d(new RuntimeException(e8));
        }
    }
}
