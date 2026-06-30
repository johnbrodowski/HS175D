package w5;

import i5.s;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class b extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C0164b f12674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final g f12675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f12676f = f(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final c f12677g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadFactory f12678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference f12679c;

    static final class a extends s.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o5.i f12680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l5.a f12681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o5.i f12682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f12683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f12684e;

        a(c cVar) {
            this.f12683d = cVar;
            o5.i iVar = new o5.i();
            this.f12680a = iVar;
            l5.a aVar = new l5.a();
            this.f12681b = aVar;
            o5.i iVar2 = new o5.i();
            this.f12682c = iVar2;
            iVar2.c(iVar);
            iVar2.c(aVar);
        }

        @Override // i5.s.c
        public l5.b b(Runnable runnable) {
            return this.f12684e ? o5.e.INSTANCE : this.f12683d.e(runnable, 0L, TimeUnit.MILLISECONDS, this.f12680a);
        }

        @Override // i5.s.c
        public l5.b c(Runnable runnable, long j7, TimeUnit timeUnit) {
            return this.f12684e ? o5.e.INSTANCE : this.f12683d.e(runnable, j7, timeUnit, this.f12681b);
        }

        @Override // l5.b
        public void dispose() {
            if (this.f12684e) {
                return;
            }
            this.f12684e = true;
            this.f12682c.dispose();
        }
    }

    /* JADX INFO: renamed from: w5.b$b, reason: collision with other inner class name */
    static final class C0164b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f12685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c[] f12686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f12687c;

        C0164b(int i7, ThreadFactory threadFactory) {
            this.f12685a = i7;
            this.f12686b = new c[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                this.f12686b[i8] = new c(threadFactory);
            }
        }

        public c a() {
            int i7 = this.f12685a;
            if (i7 == 0) {
                return b.f12677g;
            }
            c[] cVarArr = this.f12686b;
            long j7 = this.f12687c;
            this.f12687c = 1 + j7;
            return cVarArr[(int) (j7 % ((long) i7))];
        }

        public void b() {
            for (c cVar : this.f12686b) {
                cVar.dispose();
            }
        }
    }

    static final class c extends e {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new g("RxComputationShutdown"));
        f12677g = cVar;
        cVar.dispose();
        g gVar = new g("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f12675e = gVar;
        C0164b c0164b = new C0164b(0, gVar);
        f12674d = c0164b;
        c0164b.b();
    }

    public b() {
        this(f12675e);
    }

    static int f(int i7, int i8) {
        return (i8 <= 0 || i8 > i7) ? i7 : i8;
    }

    @Override // i5.s
    public s.c a() {
        return new a(((C0164b) this.f12679c.get()).a());
    }

    @Override // i5.s
    public l5.b d(Runnable runnable, long j7, TimeUnit timeUnit) {
        return ((C0164b) this.f12679c.get()).a().f(runnable, j7, timeUnit);
    }

    @Override // i5.s
    public l5.b e(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        return ((C0164b) this.f12679c.get()).a().g(runnable, j7, j8, timeUnit);
    }

    public void g() {
        C0164b c0164b = new C0164b(f12676f, this.f12678b);
        if (o5.c.a(this.f12679c, f12674d, c0164b)) {
            return;
        }
        c0164b.b();
    }

    public b(ThreadFactory threadFactory) {
        this.f12678b = threadFactory;
        this.f12679c = new AtomicReference(f12674d);
        g();
    }
}
