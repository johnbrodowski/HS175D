package t5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class u2 extends i5.t implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.d f11972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f11973d;

    static final class a extends AtomicInteger implements l5.b {
        private static final long serialVersionUID = -6178010334400373240L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f11974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.d f11975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o5.a f11976c = new o5.a(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final i5.p f11977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final i5.p f11978e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final b[] f11979f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f11980g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f11981h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f11982i;

        a(i5.u uVar, int i7, i5.p pVar, i5.p pVar2, n5.d dVar) {
            this.f11974a = uVar;
            this.f11977d = pVar;
            this.f11978e = pVar2;
            this.f11975b = dVar;
            this.f11979f = new b[]{new b(this, 0, i7), new b(this, 1, i7)};
        }

        void a(v5.c cVar, v5.c cVar2) {
            this.f11980g = true;
            cVar.clear();
            cVar2.clear();
        }

        void b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b[] bVarArr = this.f11979f;
            b bVar = bVarArr[0];
            v5.c cVar = bVar.f11984b;
            b bVar2 = bVarArr[1];
            v5.c cVar2 = bVar2.f11984b;
            int iAddAndGet = 1;
            while (!this.f11980g) {
                boolean z7 = bVar.f11986d;
                if (z7 && (th2 = bVar.f11987e) != null) {
                    a(cVar, cVar2);
                    this.f11974a.onError(th2);
                    return;
                }
                boolean z8 = bVar2.f11986d;
                if (z8 && (th = bVar2.f11987e) != null) {
                    a(cVar, cVar2);
                    this.f11974a.onError(th);
                    return;
                }
                if (this.f11981h == null) {
                    this.f11981h = cVar.poll();
                }
                boolean z9 = this.f11981h == null;
                if (this.f11982i == null) {
                    this.f11982i = cVar2.poll();
                }
                Object obj = this.f11982i;
                boolean z10 = obj == null;
                if (z7 && z8 && z9 && z10) {
                    this.f11974a.a(Boolean.TRUE);
                    return;
                }
                if (z7 && z8 && z9 != z10) {
                    a(cVar, cVar2);
                    this.f11974a.a(Boolean.FALSE);
                    return;
                }
                if (!z9 && !z10) {
                    try {
                        if (!this.f11975b.a(this.f11981h, obj)) {
                            a(cVar, cVar2);
                            this.f11974a.a(Boolean.FALSE);
                            return;
                        } else {
                            this.f11981h = null;
                            this.f11982i = null;
                        }
                    } catch (Throwable th3) {
                        m5.b.b(th3);
                        a(cVar, cVar2);
                        this.f11974a.onError(th3);
                        return;
                    }
                }
                if (z9 || z10) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.clear();
            cVar2.clear();
        }

        boolean c(l5.b bVar, int i7) {
            return this.f11976c.a(i7, bVar);
        }

        void d() {
            b[] bVarArr = this.f11979f;
            this.f11977d.subscribe(bVarArr[0]);
            this.f11978e.subscribe(bVarArr[1]);
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11980g) {
                return;
            }
            this.f11980g = true;
            this.f11976c.dispose();
            if (getAndIncrement() == 0) {
                b[] bVarArr = this.f11979f;
                bVarArr[0].f11984b.clear();
                bVarArr[1].f11984b.clear();
            }
        }
    }

    static final class b implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f11983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v5.c f11984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f11986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Throwable f11987e;

        b(a aVar, int i7, int i8) {
            this.f11983a = aVar;
            this.f11985c = i7;
            this.f11984b = new v5.c(i8);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11986d = true;
            this.f11983a.b();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11987e = th;
            this.f11986d = true;
            this.f11983a.b();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11984b.offer(obj);
            this.f11983a.b();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11983a.c(bVar, this.f11985c);
        }
    }

    public u2(i5.p pVar, i5.p pVar2, n5.d dVar, int i7) {
        this.f11970a = pVar;
        this.f11971b = pVar2;
        this.f11972c = dVar;
        this.f11973d = i7;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new t2(this.f11970a, this.f11971b, this.f11972c, this.f11973d));
    }

    @Override // i5.t
    public void e(i5.u uVar) {
        a aVar = new a(uVar, this.f11973d, this.f11970a, this.f11971b, this.f11972c);
        uVar.onSubscribe(aVar);
        aVar.d();
    }
}
