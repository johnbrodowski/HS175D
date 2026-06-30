package t5;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f11270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f11271d;

    static final class a extends AtomicReference implements i5.r {
        private static final long serialVersionUID = 3837284832786408377L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f11272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final v5.c f11274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f11275d;

        a(b bVar, long j7, int i7) {
            this.f11272a = bVar;
            this.f11273b = j7;
            this.f11274c = new v5.c(i7);
        }

        public void a() {
            o5.d.a(this);
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11273b == this.f11272a.f11286j) {
                this.f11275d = true;
                this.f11272a.b();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11272a.c(this, th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11273b == this.f11272a.f11286j) {
                this.f11274c.offer(obj);
                this.f11272a.b();
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this, bVar);
        }
    }

    static final class b extends AtomicInteger implements i5.r, l5.b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final a f11276k;
        private static final long serialVersionUID = -3491074160481096299L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f11280d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f11282f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f11283g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        l5.b f11284h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile long f11286j;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicReference f11285i = new AtomicReference();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final z5.c f11281e = new z5.c();

        static {
            a aVar = new a(null, -1L, 1);
            f11276k = aVar;
            aVar.a();
        }

        b(i5.r rVar, n5.n nVar, int i7, boolean z7) {
            this.f11277a = rVar;
            this.f11278b = nVar;
            this.f11279c = i7;
            this.f11280d = z7;
        }

        void a() {
            a aVar;
            a aVar2 = (a) this.f11285i.get();
            a aVar3 = f11276k;
            if (aVar2 == aVar3 || (aVar = (a) this.f11285i.getAndSet(aVar3)) == aVar3 || aVar == null) {
                return;
            }
            aVar.a();
        }

        /* JADX WARN: Code restructure failed: missing block: B:89:0x000b, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void b() {
            /*
                Method dump skipped, instruction units count: 220
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: t5.f3.b.b():void");
        }

        void c(a aVar, Throwable th) {
            if (aVar.f11273b != this.f11286j || !this.f11281e.a(th)) {
                c6.a.s(th);
                return;
            }
            if (!this.f11280d) {
                this.f11284h.dispose();
            }
            aVar.f11275d = true;
            b();
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11283g) {
                return;
            }
            this.f11283g = true;
            this.f11284h.dispose();
            a();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11282f) {
                return;
            }
            this.f11282f = true;
            b();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (!this.f11282f && this.f11281e.a(th)) {
                this.f11282f = true;
                b();
            } else {
                if (!this.f11280d) {
                    a();
                }
                c6.a.s(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            a aVar;
            long j7 = this.f11286j + 1;
            this.f11286j = j7;
            a aVar2 = (a) this.f11285i.get();
            if (aVar2 != null) {
                aVar2.a();
            }
            try {
                i5.p pVar = (i5.p) p5.b.e(this.f11278b.apply(obj), "The ObservableSource returned is null");
                a aVar3 = new a(this, j7, this.f11279c);
                do {
                    aVar = (a) this.f11285i.get();
                    if (aVar == f11276k) {
                        return;
                    }
                } while (!o5.c.a(this.f11285i, aVar, aVar3));
                pVar.subscribe(aVar3);
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11284h.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11284h, bVar)) {
                this.f11284h = bVar;
                this.f11277a.onSubscribe(this);
            }
        }
    }

    public f3(i5.p pVar, n5.n nVar, int i7, boolean z7) {
        super(pVar);
        this.f11269b = nVar;
        this.f11270c = i7;
        this.f11271d = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        if (q2.b(this.f10983a, rVar, this.f11269b)) {
            return;
        }
        this.f10983a.subscribe(new b(rVar, this.f11269b, this.f11270c, this.f11271d));
    }
}
