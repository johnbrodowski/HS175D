package w5;

import i5.s;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class m extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m f12727b = new m();

    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f12728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f12729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f12730c;

        a(Runnable runnable, c cVar, long j7) {
            this.f12728a = runnable;
            this.f12729b = cVar;
            this.f12730c = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12729b.f12738d) {
                return;
            }
            long jA = this.f12729b.a(TimeUnit.MILLISECONDS);
            long j7 = this.f12730c;
            if (j7 > jA) {
                long j8 = j7 - jA;
                if (j8 > 0) {
                    try {
                        Thread.sleep(j8);
                    } catch (InterruptedException e8) {
                        Thread.currentThread().interrupt();
                        c6.a.s(e8);
                        return;
                    }
                }
            }
            if (this.f12729b.f12738d) {
                return;
            }
            this.f12728a.run();
        }
    }

    static final class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f12731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f12732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f12733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f12734d;

        b(Runnable runnable, Long l7, int i7) {
            this.f12731a = runnable;
            this.f12732b = l7.longValue();
            this.f12733c = i7;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iB = p5.b.b(this.f12732b, bVar.f12732b);
            return iB == 0 ? p5.b.a(this.f12733c, bVar.f12733c) : iB;
        }
    }

    static final class c extends s.c implements l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final PriorityBlockingQueue f12735a = new PriorityBlockingQueue();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f12736b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f12737c = new AtomicInteger();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f12738d;

        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f12739a;

            a(b bVar) {
                this.f12739a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f12739a.f12734d = true;
                c.this.f12735a.remove(this.f12739a);
            }
        }

        c() {
        }

        @Override // i5.s.c
        public l5.b b(Runnable runnable) {
            return e(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // i5.s.c
        public l5.b c(Runnable runnable, long j7, TimeUnit timeUnit) {
            long jA = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j7);
            return e(new a(runnable, this, jA), jA);
        }

        @Override // l5.b
        public void dispose() {
            this.f12738d = true;
        }

        l5.b e(Runnable runnable, long j7) {
            if (this.f12738d) {
                return o5.e.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j7), this.f12737c.incrementAndGet());
            this.f12735a.add(bVar);
            if (this.f12736b.getAndIncrement() != 0) {
                return l5.c.b(new a(bVar));
            }
            int iAddAndGet = 1;
            while (true) {
                b bVar2 = (b) this.f12735a.poll();
                if (bVar2 == null) {
                    iAddAndGet = this.f12736b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return o5.e.INSTANCE;
                    }
                } else if (!bVar2.f12734d) {
                    bVar2.f12731a.run();
                }
            }
        }
    }

    m() {
    }

    public static m f() {
        return f12727b;
    }

    @Override // i5.s
    public s.c a() {
        return new c();
    }

    @Override // i5.s
    public l5.b c(Runnable runnable) {
        runnable.run();
        return o5.e.INSTANCE;
    }

    @Override // i5.s
    public l5.b d(Runnable runnable, long j7, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j7);
            runnable.run();
        } catch (InterruptedException e8) {
            Thread.currentThread().interrupt();
            c6.a.s(e8);
        }
        return o5.e.INSTANCE;
    }
}
