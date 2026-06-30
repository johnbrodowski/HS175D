package com.hy.syma.map;

import com.hy.syma.R$drawable;
import com.hy.syma.helper.f;
import k4.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class MapActivity extends MapBaseActivity implements f.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final boolean f5896c0 = true;

    public void G0() {
        this.f5914p = false;
        this.W = new a(this, R$drawable.dianbg, R$drawable.home_img);
        o0();
        this.W.m(null);
        this.f5903e.addView(this.W.i());
        MapBaseActivity.f5897b0 = true;
        u0(true);
        this.W.t(this.F, this.G);
        f fVarB = f.b(this);
        this.V = fVarB;
        if (fVarB.c() != 0.0d && this.V.d() != 0.0d) {
            m(this.V.a(), this.V.c(), this.V.d());
        }
        this.V.f(this);
    }
}
