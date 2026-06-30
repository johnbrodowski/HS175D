package com.hy.syma.helper;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f5831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Supplier f5832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5834d;

    public h(Supplier supplier, int i7, int i8, int i9) {
        if (supplier == null || i7 < 0 || i8 <= 0 || i7 > i8) {
            throw new IllegalArgumentException("Invalid parameters for Object Pool");
        }
        this.f5831a = new ConcurrentLinkedQueue();
        this.f5832b = supplier;
        this.f5833c = i8;
        this.f5834d = i9;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f5831a.add(supplier.get());
        }
    }

    public Object a() {
        Object objPoll = this.f5831a.poll();
        return objPoll != null ? objPoll : this.f5832b.get();
    }

    public void b() {
        this.f5831a.clear();
    }

    public int c() {
        return this.f5834d;
    }

    public void d(Object obj) {
        if (obj != null && this.f5831a.size() < this.f5833c) {
            this.f5831a.offer(obj);
        }
    }
}
