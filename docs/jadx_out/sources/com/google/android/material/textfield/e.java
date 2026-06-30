package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextInputLayout f2801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f2802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CheckableImageButton f2803c;

    e(TextInputLayout textInputLayout) {
        this.f2801a = textInputLayout;
        this.f2802b = textInputLayout.getContext();
        this.f2803c = textInputLayout.getEndIconView();
    }

    abstract void a();

    boolean b(int i7) {
        return true;
    }

    void c(boolean z7) {
    }

    boolean d() {
        return false;
    }
}
