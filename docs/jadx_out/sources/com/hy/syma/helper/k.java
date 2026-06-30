package com.hy.syma.helper;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static k f5863b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f5864a = Executors.newCachedThreadPool();

    public static k a() {
        if (f5863b == null) {
            f5863b = new k();
        }
        return f5863b;
    }

    public void b(Thread thread) {
        this.f5864a.submit(thread);
    }
}
