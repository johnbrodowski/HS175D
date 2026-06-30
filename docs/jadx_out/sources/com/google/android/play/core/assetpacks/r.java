package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class r extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ v f3202c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r(v vVar, i2.h hVar) {
        super(vVar, hVar);
        this.f3202c = vVar;
    }

    @Override // com.google.android.play.core.assetpacks.n, y2.a0
    public final void C(Bundle bundle, Bundle bundle2) {
        super.C(bundle, bundle2);
        if (!this.f3202c.f3267f.compareAndSet(true, false)) {
            v.f3260g.e("Expected keepingAlive to be true, but was false.", new Object[0]);
        }
        if (bundle.getBoolean("keep_alive")) {
            this.f3202c.f();
        }
    }

    @Override // com.google.android.play.core.assetpacks.n, y2.a0
    public final void F(Bundle bundle) {
        this.f3202c.f3266e.u(this.f3162a);
        int i7 = bundle.getInt("error_code");
        v.f3260g.b("onError(%d)", Integer.valueOf(i7));
        this.f3162a.d(new a(i7));
    }
}
