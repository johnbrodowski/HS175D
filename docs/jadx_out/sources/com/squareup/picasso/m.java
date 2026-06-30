package com.squareup.picasso;

/* JADX INFO: loaded from: classes.dex */
public enum m {
    NO_CACHE(1),
    NO_STORE(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f6994a;

    m(int i7) {
        this.f6994a = i7;
    }

    static boolean a(int i7) {
        return (i7 & NO_CACHE.f6994a) == 0;
    }

    static boolean b(int i7) {
        return (i7 & NO_STORE.f6994a) == 0;
    }
}
