package t5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class t2 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.d f11906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f11907d;

    static final class a extends AtomicInteger implements l5.b {
        private static final long serialVersionUID = -6178010334400373240L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.d f11909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o5.a f11910c = new o5.a(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final i5.p f11911d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final i5.p f11912e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final b[] f11913f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f11914g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f11915h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f11916i;

        a(i5.r rVar, int i7, i5.p pVar, i5.p pVar2, n5.d dVar) {
            this.f11908a = rVar;
            this.f11911d = pVar;
            this.f11912e = pVar2;
            this.f11909b = dVar;
            this.f11913f = new b[]{new b(this, 0, i7), new b(this, 1, i7)};
        }

        void a(v5.c cVar, v5.c cVar2) {
            this.f11914g = true;
            cVar.clear();
            cVar2.clear();
        }

        void b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b[] bVarArr = this.f11913f;
            b bVar = bVarArr[0];
            v5.c cVar = bVar.f11918b;
            b bVar2 = bVarArr[1];
            v5.c cVar2 = bVar2.f11918b;
            int iAddAndGet = 1;
            while (!this.f11914g) {
                boolean z7 = bVar.f11920d;
                if (z7 && (th2 = bVar.f11921e) != null) {
                    a(cVar, cVar2);
                    this.f11908a.onError(th2);
                    return;
                }
                boolean z8 = bVar2.f11920d;
                if (z8 && (th = bVar2.f11921e) != null) {
                    a(cVar, cVar2);
                    this.f11908a.onError(th);
                    return;
                }
                if (this.f11915h == null) {
                    this.f11915h = cVar.poll();
                }
                boolean z9 = this.f11915h == null;
                if (this.f11916i == null) {
                    this.f11916i = cVar2.poll();
                }
                Object obj = this.f11916i;
                boolean z10 = obj == null;
                if (z7 && z8 && z9 && z10) {
                    this.f11908a.onNext(Boolean.TRUE);
                    this.f11908a.onComplete();
                    return;
                }
                if (z7 && z8 && z9 != z10) {
                    a(cVar, cVar2);
                    this.f11908a.onNext(Boolean.FALSE);
                    this.f11908a.onComplete();
                    return;
                }
                if (!z9 && !z10) {
                    try {
                        if (!this.f11909b.a(this.f11915h, obj)) {
                            a(cVar, cVar2);
                            this.f11908a.onNext(Boolean.FALSE);
                            this.f11908a.onComplete();
                            return;
                        }
                        this.f11915h = null;
                        this.f11916i = null;
                    } catch (Throwable th3) {
                        m5.b.b(th3);
                        a(cVar, cVar2);
                        this.f11908a.onError(th3);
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
            return this.f11910c.a(i7, bVar);
        }

        void d() {
            b[] bVarArr = this.f11913f;
            this.f11911d.subscribe(bVarArr[0]);
            this.f11912e.subscribe(bVarArr[1]);
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11914g) {
                return;
            }
            this.f11914g = true;
            this.f11910c.dispose();
            if (getAndIncrement() == 0) {
                b[] bVarArr = this.f11913f;
                bVarArr[0].f11918b.clear();
                bVarArr[1].f11918b.clear();
            }
        }
    }

    static final class b implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f11917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v5.c f11918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f11920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Throwable f11921e;

        b(a aVar, int i7, int i8) {
            this.f11917a = aVar;
            this.f11919c = i7;
            this.f11918b = new v5.c(i8);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11920d = true;
            this.f11917a.b();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11921e = th;
            this.f11920d = true;
            this.f11917a.b();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11918b.offer(obj);
            this.f11917a.b();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11917a.c(bVar, this.f11919c);
        }
    }

    public t2(i5.p pVar, i5.p pVar2, n5.d dVar, int i7) {
        this.f11904a = pVar;
        this.f11905b = pVar2;
        this.f11906c = dVar;
        this.f11907d = i7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar, this.f11907d, this.f11904a, this.f11905b, this.f11906c);
        rVar.onSubscribe(aVar);
        aVar.d();
    }
}
