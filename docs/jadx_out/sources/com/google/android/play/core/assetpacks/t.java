package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class t extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f3234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f3235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f3236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ v f3237f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t(v vVar, i2.h hVar, int i7, String str, int i8) {
        super(vVar, hVar);
        this.f3237f = vVar;
        this.f3234c = i7;
        this.f3235d = str;
        this.f3236e = i8;
    }

    @Override // com.google.android.play.core.assetpacks.n, y2.a0
    public final void F(Bundle bundle) {
        this.f3237f.f3265d.u(this.f3162a);
        v.f3260g.b("onError(%d), retrying notifyModuleCompleted...", Integer.valueOf(bundle.getInt("error_code")));
        int i7 = this.f3236e;
        if (i7 > 0) {
            this.f3237f.j(this.f3234c, this.f3235d, i7 - 1);
        }
    }
}
