package t5;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.a f11391b;

    static final class a extends r5.b implements i5.r {
        private static final long serialVersionUID = 4109457741734051389L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.a f11393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        q5.b f11395d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11396e;

        a(i5.r rVar, n5.a aVar) {
            this.f11392a = rVar;
            this.f11393b = aVar;
        }

        @Override // q5.c
        public int a(int i7) {
            q5.b bVar = this.f11395d;
            if (bVar == null || (i7 & 4) != 0) {
                return 0;
            }
            int iA = bVar.a(i7);
            if (iA != 0) {
                this.f11396e = iA == 1;
            }
            return iA;
        }

        void b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f11393b.run();
                } catch (Throwable th) {
                    m5.b.b(th);
                    c6.a.s(th);
                }
            }
        }

        @Override // q5.f
        public void clear() {
            this.f11395d.clear();
        }

        @Override // l5.b
        public void dispose() {
            this.f11394c.dispose();
            b();
        }

        @Override // q5.f
        public boolean isEmpty() {
            return this.f11395d.isEmpty();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11392a.onComplete();
            b();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11392a.onError(th);
            b();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11392a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11394c, bVar)) {
                this.f11394c = bVar;
                if (bVar instanceof q5.b) {
                    this.f11395d = (q5.b) bVar;
                }
                this.f11392a.onSubscribe(this);
            }
        }

        @Override // q5.f
        public Object poll() {
            Object objPoll = this.f11395d.poll();
            if (objPoll == null && this.f11396e) {
                b();
            }
            return objPoll;
        }
    }

    public j0(i5.p pVar, n5.a aVar) {
        super(pVar);
        this.f11391b = aVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11391b));
    }
}
