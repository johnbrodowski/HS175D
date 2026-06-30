package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes.dex */
class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewOverlay f2293a;

    o(View view) {
        this.f2293a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.p
    public void add(Drawable drawable) {
        this.f2293a.add(drawable);
    }

    @Override // com.google.android.material.internal.p
    public void remove(Drawable drawable) {
        this.f2293a.remove(drawable);
    }
}
