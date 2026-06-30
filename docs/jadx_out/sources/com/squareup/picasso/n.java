package com.squareup.picasso;

/* JADX INFO: loaded from: classes.dex */
public enum n {
    NO_CACHE(1),
    NO_STORE(2),
    OFFLINE(4);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f6999a;

    n(int i7) {
        this.f6999a = i7;
    }

    public static boolean a(int i7) {
        return (i7 & OFFLINE.f6999a) != 0;
    }

    public static boolean b(int i7) {
        return (i7 & NO_CACHE.f6999a) == 0;
    }

    public static boolean c(int i7) {
        return (i7 & NO_STORE.f6999a) == 0;
    }
}
