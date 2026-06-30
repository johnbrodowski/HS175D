package com.google.android.play.core.assetpacks;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class q extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ v f3196c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q(v vVar, i2.h hVar) {
        super(vVar, hVar);
        this.f3196c = vVar;
    }

    @Override // com.google.android.play.core.assetpacks.n, y2.a0
    public final void L(List list) {
        super.L(list);
        this.f3162a.e(v.u(this.f3196c, list));
    }
}
