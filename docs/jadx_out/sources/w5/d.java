package w5;

import i5.s;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class d extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f12706c = new g("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadFactory f12707b;

    public d() {
        this(f12706c);
    }

    @Override // i5.s
    public s.c a() {
        return new e(this.f12707b);
    }

    public d(ThreadFactory threadFactory) {
        this.f12707b = threadFactory;
    }
}
