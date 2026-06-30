package t5;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.n f11732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i5.p f11733d;

    interface a {
        void a(Throwable th);

        void b(long j7);
    }

    static final class b extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a f11734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f11735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11736d;

        b(a aVar, long j7) {
            this.f11734b = aVar;
            this.f11735c = j7;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11736d) {
                return;
            }
            this.f11736d = true;
            this.f11734b.b(this.f11735c);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11736d) {
                c6.a.s(th);
            } else {
                this.f11736d = true;
                this.f11734b.a(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11736d) {
                return;
            }
            this.f11736d = true;
            dispose();
            this.f11734b.b(this.f11735c);
        }
    }

    static final class c extends AtomicReference implements i5.r, l5.b, a {
        private static final long serialVersionUID = 2672739326310051084L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.p f11738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.n f11739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11740d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f11741e;

        c(i5.r rVar, i5.p pVar, n5.n nVar) {
            this.f11737a = rVar;
            this.f11738b = pVar;
            this.f11739c = nVar;
        }

        @Override // t5.p3.a
        public void a(Throwable th) {
            this.f11740d.dispose();
            this.f11737a.onError(th);
        }

        @Override // t5.p3.a
        public void b(long j7) {
            if (j7 == this.f11741e) {
                dispose();
                this.f11737a.onError(new TimeoutException());
            }
        }

        @Override // l5.b
        public void dispose() {
            if (o5.d.a(this)) {
                this.f11740d.dispose();
            }
        }

        @Override // i5.r
        public void onComplete() {
            o5.d.a(this);
            this.f11737a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            o5.d.a(this);
            this.f11737a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            long j7 = this.f11741e + 1;
            this.f11741e = j7;
            this.f11737a.onNext(obj);
            l5.b bVar = (l5.b) get();
            if (bVar != null) {
                bVar.dispose();
            }
            try {
                i5.p pVar = (i5.p) p5.b.e(this.f11739c.apply(obj), "The ObservableSource returned is null");
                b bVar2 = new b(this, j7);
                if (compareAndSet(bVar, bVar2)) {
                    pVar.subscribe(bVar2);
                }
            } catch (Throwable th) {
                m5.b.b(th);
                dispose();
                this.f11737a.onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11740d, bVar)) {
                this.f11740d = bVar;
                i5.r rVar = this.f11737a;
                i5.p pVar = this.f11738b;
                if (pVar == null) {
                    rVar.onSubscribe(this);
                    return;
                }
                b bVar2 = new b(this, 0L);
                if (compareAndSet(null, bVar2)) {
                    rVar.onSubscribe(this);
                    pVar.subscribe(bVar2);
                }
            }
        }
    }

    static final class d extends AtomicReference implements i5.r, l5.b, a {
        private static final long serialVersionUID = -1957813281749686898L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.p f11743b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.n f11744c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final i5.p f11745d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final o5.j f11746e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f11747f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f11748g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile long f11749h;

        d(i5.r rVar, i5.p pVar, n5.n nVar, i5.p pVar2) {
            this.f11742a = rVar;
            this.f11743b = pVar;
            this.f11744c = nVar;
            this.f11745d = pVar2;
            this.f11746e = new o5.j(rVar, this, 8);
        }

        @Override // t5.p3.a
        public void a(Throwable th) {
            this.f11747f.dispose();
            this.f11742a.onError(th);
        }

        @Override // t5.p3.a
        public void b(long j7) {
            if (j7 == this.f11749h) {
                dispose();
                this.f11745d.subscribe(new r5.l(this.f11746e));
            }
        }

        @Override // l5.b
        public void dispose() {
            if (o5.d.a(this)) {
                this.f11747f.dispose();
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11748g) {
                return;
            }
            this.f11748g = true;
            dispose();
            this.f11746e.c(this.f11747f);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11748g) {
                c6.a.s(th);
                return;
            }
            this.f11748g = true;
            dispose();
            this.f11746e.d(th, this.f11747f);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11748g) {
                return;
            }
            long j7 = this.f11749h + 1;
            this.f11749h = j7;
            if (this.f11746e.e(obj, this.f11747f)) {
                l5.b bVar = (l5.b) get();
                if (bVar != null) {
                    bVar.dispose();
                }
                try {
                    i5.p pVar = (i5.p) p5.b.e(this.f11744c.apply(obj), "The ObservableSource returned is null");
                    b bVar2 = new b(this, j7);
                    if (compareAndSet(bVar, bVar2)) {
                        pVar.subscribe(bVar2);
                    }
                } catch (Throwable th) {
                    m5.b.b(th);
                    this.f11742a.onError(th);
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11747f, bVar)) {
                this.f11747f = bVar;
                this.f11746e.f(bVar);
                i5.r rVar = this.f11742a;
                i5.p pVar = this.f11743b;
                if (pVar == null) {
                    rVar.onSubscribe(this.f11746e);
                    return;
                }
                b bVar2 = new b(this, 0L);
                if (compareAndSet(null, bVar2)) {
                    rVar.onSubscribe(this.f11746e);
                    pVar.subscribe(bVar2);
                }
            }
        }
    }

    public p3(i5.p pVar, i5.p pVar2, n5.n nVar, i5.p pVar3) {
        super(pVar);
        this.f11731b = pVar2;
        this.f11732c = nVar;
        this.f11733d = pVar3;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        if (this.f11733d == null) {
            this.f10983a.subscribe(new c(new b6.e(rVar), this.f11731b, this.f11732c));
        } else {
            this.f10983a.subscribe(new d(rVar, this.f11731b, this.f11732c, this.f11733d));
        }
    }
}
