package i5;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f8521a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    static final class a implements Runnable, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f8522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f8523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Thread f8524c;

        a(Runnable runnable, c cVar) {
            this.f8522a = runnable;
            this.f8523b = cVar;
        }

        @Override // l5.b
        public void dispose() {
            if (this.f8524c == Thread.currentThread()) {
                c cVar = this.f8523b;
                if (cVar instanceof w5.e) {
                    ((w5.e) cVar).h();
                    return;
                }
            }
            this.f8523b.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8524c = Thread.currentThread();
            try {
                this.f8522a.run();
            } finally {
                dispose();
                this.f8524c = null;
            }
        }
    }

    static class b implements Runnable, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f8525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f8526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f8527c;

        b(Runnable runnable, c cVar) {
            this.f8525a = runnable;
            this.f8526b = cVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f8527c = true;
            this.f8526b.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8527c) {
                return;
            }
            try {
                this.f8525a.run();
            } catch (Throwable th) {
                m5.b.b(th);
                this.f8526b.dispose();
                throw z5.j.c(th);
            }
        }
    }

    public static abstract class c implements l5.b {

        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Runnable f8528a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final o5.k f8529b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final long f8530c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f8531d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            long f8532e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            long f8533f;

            a(long j7, Runnable runnable, long j8, o5.k kVar, long j9) {
                this.f8528a = runnable;
                this.f8529b = kVar;
                this.f8530c = j9;
                this.f8532e = j8;
                this.f8533f = j7;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r12 = this;
                    java.lang.Runnable r0 = r12.f8528a
                    r0.run()
                    o5.k r0 = r12.f8529b
                    boolean r0 = r0.a()
                    if (r0 != 0) goto L51
                    i5.s$c r0 = i5.s.c.this
                    java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
                    long r2 = r0.a(r1)
                    long r4 = i5.s.f8521a
                    long r6 = r2 + r4
                    long r8 = r12.f8532e
                    int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    r6 = 1
                    if (r0 < 0) goto L34
                    long r10 = r12.f8530c
                    long r8 = r8 + r10
                    long r8 = r8 + r4
                    int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                    if (r0 < 0) goto L2a
                    goto L34
                L2a:
                    long r4 = r12.f8533f
                    long r8 = r12.f8531d
                    long r8 = r8 + r6
                    r12.f8531d = r8
                    long r8 = r8 * r10
                    long r4 = r4 + r8
                    goto L43
                L34:
                    long r4 = r12.f8530c
                    long r8 = r2 + r4
                    long r10 = r12.f8531d
                    long r10 = r10 + r6
                    r12.f8531d = r10
                    long r4 = r4 * r10
                    long r4 = r8 - r4
                    r12.f8533f = r4
                    r4 = r8
                L43:
                    r12.f8532e = r2
                    long r4 = r4 - r2
                    o5.k r0 = r12.f8529b
                    i5.s$c r2 = i5.s.c.this
                    l5.b r1 = r2.c(r12, r4, r1)
                    r0.b(r1)
                L51:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: i5.s.c.a.run():void");
            }
        }

        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public l5.b b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract l5.b c(Runnable runnable, long j7, TimeUnit timeUnit);

        public l5.b d(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
            o5.k kVar = new o5.k();
            o5.k kVar2 = new o5.k(kVar);
            Runnable runnableU = c6.a.u(runnable);
            long nanos = timeUnit.toNanos(j8);
            long jA = a(TimeUnit.NANOSECONDS);
            l5.b bVarC = c(new a(jA + timeUnit.toNanos(j7), runnableU, jA, kVar2, nanos), j7, timeUnit);
            if (bVarC == o5.e.INSTANCE) {
                return bVarC;
            }
            kVar.b(bVarC);
            return kVar2;
        }
    }

    public abstract c a();

    public long b(TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public l5.b c(Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public l5.b d(Runnable runnable, long j7, TimeUnit timeUnit) {
        c cVarA = a();
        a aVar = new a(c6.a.u(runnable), cVarA);
        cVarA.c(aVar, j7, timeUnit);
        return aVar;
    }

    public l5.b e(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        c cVarA = a();
        b bVar = new b(c6.a.u(runnable), cVarA);
        l5.b bVarD = cVarA.d(bVar, j7, j8, timeUnit);
        return bVarD == o5.e.INSTANCE ? bVarD : bVar;
    }
}
