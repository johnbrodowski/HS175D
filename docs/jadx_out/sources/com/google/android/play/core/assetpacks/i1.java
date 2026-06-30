package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes.dex */
final class i1 extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f3067a;

    i1(String str) {
        super(str);
        this.f3067a = -1;
    }

    i1(String str, int i7) {
        super(str);
        this.f3067a = i7;
    }

    i1(String str, Exception exc) {
        super(str, exc);
        this.f3067a = -1;
    }

    i1(String str, Exception exc, int i7) {
        super(str, exc);
        this.f3067a = i7;
    }
}
