package w5;

import i5.s;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class l extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final g f12720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ScheduledExecutorService f12721e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadFactory f12722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference f12723c;

    static final class a extends s.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ScheduledExecutorService f12724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l5.a f12725b = new l5.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f12726c;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.f12724a = scheduledExecutorService;
        }

        @Override // i5.s.c
        public l5.b c(Runnable runnable, long j7, TimeUnit timeUnit) {
            if (this.f12726c) {
                return o5.e.INSTANCE;
            }
            j jVar = new j(c6.a.u(runnable), this.f12725b);
            this.f12725b.c(jVar);
            try {
                jVar.a(j7 <= 0 ? this.f12724a.submit((Callable) jVar) : this.f12724a.schedule((Callable) jVar, j7, timeUnit));
                return jVar;
            } catch (RejectedExecutionException e8) {
                dispose();
                c6.a.s(e8);
                return o5.e.INSTANCE;
            }
        }

        @Override // l5.b
        public void dispose() {
            if (this.f12726c) {
                return;
            }
            this.f12726c = true;
            this.f12725b.dispose();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f12721e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f12720d = new g("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public l() {
        this(f12720d);
    }

    static ScheduledExecutorService f(ThreadFactory threadFactory) {
        return k.a(threadFactory);
    }

    @Override // i5.s
    public s.c a() {
        return new a((ScheduledExecutorService) this.f12723c.get());
    }

    @Override // i5.s
    public l5.b d(Runnable runnable, long j7, TimeUnit timeUnit) {
        i iVar = new i(c6.a.u(runnable));
        try {
            iVar.a(j7 <= 0 ? ((ScheduledExecutorService) this.f12723c.get()).submit(iVar) : ((ScheduledExecutorService) this.f12723c.get()).schedule(iVar, j7, timeUnit));
            return iVar;
        } catch (RejectedExecutionException e8) {
            c6.a.s(e8);
            return o5.e.INSTANCE;
        }
    }

    @Override // i5.s
    public l5.b e(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        h hVar = new h(c6.a.u(runnable));
        try {
            hVar.a(((ScheduledExecutorService) this.f12723c.get()).scheduleAtFixedRate(hVar, j7, j8, timeUnit));
            return hVar;
        } catch (RejectedExecutionException e8) {
            c6.a.s(e8);
            return o5.e.INSTANCE;
        }
    }

    public l(ThreadFactory threadFactory) {
        AtomicReference atomicReference = new AtomicReference();
        this.f12723c = atomicReference;
        this.f12722b = threadFactory;
        atomicReference.lazySet(f(threadFactory));
    }
}
