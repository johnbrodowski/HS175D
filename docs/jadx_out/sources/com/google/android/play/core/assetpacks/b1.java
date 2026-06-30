package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v3 f2958a;

    /* synthetic */ b1(a1 a1Var) {
    }

    public final d a() {
        v3 v3Var = this.f2958a;
        if (v3Var != null) {
            return new z0(v3Var, null);
        }
        throw new IllegalStateException(String.valueOf(v3.class.getCanonicalName()).concat(" must be set"));
    }

    public final b1 b(v3 v3Var) {
        this.f2958a = v3Var;
        return this;
    }
}
