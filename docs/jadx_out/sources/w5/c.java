package w5;

import i5.s;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final g f12688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final g f12689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final TimeUnit f12690f = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final C0165c f12691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f12692h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadFactory f12693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference f12694c;

    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f12695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ConcurrentLinkedQueue f12696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final l5.a f12697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ScheduledExecutorService f12698d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Future f12699e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ThreadFactory f12700f;

        a(long j7, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j7) : 0L;
            this.f12695a = nanos;
            this.f12696b = new ConcurrentLinkedQueue();
            this.f12697c = new l5.a();
            this.f12700f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, c.f12689e);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f12698d = scheduledExecutorServiceNewScheduledThreadPool;
            this.f12699e = scheduledFutureScheduleWithFixedDelay;
        }

        void a() {
            if (this.f12696b.isEmpty()) {
                return;
            }
            long jC = c();
            for (C0165c c0165c : this.f12696b) {
                if (c0165c.i() > jC) {
                    return;
                }
                if (this.f12696b.remove(c0165c)) {
                    this.f12697c.a(c0165c);
                }
            }
        }

        C0165c b() {
            if (this.f12697c.e()) {
                return c.f12691g;
            }
            while (!this.f12696b.isEmpty()) {
                C0165c c0165c = (C0165c) this.f12696b.poll();
                if (c0165c != null) {
                    return c0165c;
                }
            }
            C0165c c0165c2 = new C0165c(this.f12700f);
            this.f12697c.c(c0165c2);
            return c0165c2;
        }

        long c() {
            return System.nanoTime();
        }

        void d(C0165c c0165c) {
            c0165c.j(c() + this.f12695a);
            this.f12696b.offer(c0165c);
        }

        void e() {
            this.f12697c.dispose();
            Future future = this.f12699e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f12698d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    static final class b extends s.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f12702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C0165c f12703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f12704d = new AtomicBoolean();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l5.a f12701a = new l5.a();

        b(a aVar) {
            this.f12702b = aVar;
            this.f12703c = aVar.b();
        }

        @Override // i5.s.c
        public l5.b c(Runnable runnable, long j7, TimeUnit timeUnit) {
            return this.f12701a.e() ? o5.e.INSTANCE : this.f12703c.e(runnable, j7, timeUnit, this.f12701a);
        }

        @Override // l5.b
        public void dispose() {
            if (this.f12704d.compareAndSet(false, true)) {
                this.f12701a.dispose();
                this.f12702b.d(this.f12703c);
            }
        }
    }

    /* JADX INFO: renamed from: w5.c$c, reason: collision with other inner class name */
    static final class C0165c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f12705c;

        C0165c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f12705c = 0L;
        }

        public long i() {
            return this.f12705c;
        }

        public void j(long j7) {
            this.f12705c = j7;
        }
    }

    static {
        C0165c c0165c = new C0165c(new g("RxCachedThreadSchedulerShutdown"));
        f12691g = c0165c;
        c0165c.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        g gVar = new g("RxCachedThreadScheduler", iMax);
        f12688d = gVar;
        f12689e = new g("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, gVar);
        f12692h = aVar;
        aVar.e();
    }

    public c() {
        this(f12688d);
    }

    @Override // i5.s
    public s.c a() {
        return new b((a) this.f12694c.get());
    }

    public void f() {
        a aVar = new a(60L, f12690f, this.f12693b);
        if (o5.c.a(this.f12694c, f12692h, aVar)) {
            return;
        }
        aVar.e();
    }

    public c(ThreadFactory threadFactory) {
        this.f12693b = threadFactory;
        this.f12694c = new AtomicReference(f12692h);
        f();
    }
}
