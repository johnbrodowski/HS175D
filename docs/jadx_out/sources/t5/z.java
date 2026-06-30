package t5;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class z extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f12154b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f12156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f12157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference f12158d = new AtomicReference();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f12159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12160f;

        /* JADX INFO: renamed from: t5.z$a$a, reason: collision with other inner class name */
        static final class C0153a extends b6.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a f12161b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final long f12162c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final Object f12163d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            boolean f12164e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final AtomicBoolean f12165f = new AtomicBoolean();

            C0153a(a aVar, long j7, Object obj) {
                this.f12161b = aVar;
                this.f12162c = j7;
                this.f12163d = obj;
            }

            void b() {
                if (this.f12165f.compareAndSet(false, true)) {
                    this.f12161b.a(this.f12162c, this.f12163d);
                }
            }

            @Override // i5.r
            public void onComplete() {
                if (this.f12164e) {
                    return;
                }
                this.f12164e = true;
                b();
            }

            @Override // i5.r
            public void onError(Throwable th) {
                if (this.f12164e) {
                    c6.a.s(th);
                } else {
                    this.f12164e = true;
                    this.f12161b.onError(th);
                }
            }

            @Override // i5.r
            public void onNext(Object obj) {
                if (this.f12164e) {
                    return;
                }
                this.f12164e = true;
                dispose();
                b();
            }
        }

        a(i5.r rVar, n5.n nVar) {
            this.f12155a = rVar;
            this.f12156b = nVar;
        }

        void a(long j7, Object obj) {
            if (j7 == this.f12159e) {
                this.f12155a.onNext(obj);
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f12157c.dispose();
            o5.d.a(this.f12158d);
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f12160f) {
                return;
            }
            this.f12160f = true;
            l5.b bVar = (l5.b) this.f12158d.get();
            if (bVar != o5.d.DISPOSED) {
                ((C0153a) bVar).b();
                o5.d.a(this.f12158d);
                this.f12155a.onComplete();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            o5.d.a(this.f12158d);
            this.f12155a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12160f) {
                return;
            }
            long j7 = this.f12159e + 1;
            this.f12159e = j7;
            l5.b bVar = (l5.b) this.f12158d.get();
            if (bVar != null) {
                bVar.dispose();
            }
            try {
                i5.p pVar = (i5.p) p5.b.e(this.f12156b.apply(obj), "The ObservableSource supplied is null");
                C0153a c0153a = new C0153a(this, j7, obj);
                if (o5.c.a(this.f12158d, bVar, c0153a)) {
                    pVar.subscribe(c0153a);
                }
            } catch (Throwable th) {
                m5.b.b(th);
                dispose();
                this.f12155a.onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12157c, bVar)) {
                this.f12157c = bVar;
                this.f12155a.onSubscribe(this);
            }
        }
    }

    public z(i5.p pVar, n5.n nVar) {
        super(pVar);
        this.f12154b = nVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(new b6.e(rVar), this.f12154b));
    }
}
