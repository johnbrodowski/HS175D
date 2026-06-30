package t5;

import i5.s;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q3 extends t5.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final l5.b f11776f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f11778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i5.s f11779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final i5.p f11780e;

    static final class b extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = -8387234228317808253L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f11783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final s.c f11784d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f11785e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile long f11786f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f11787g;

        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f11788a;

            a(long j7) {
                this.f11788a = j7;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f11788a == b.this.f11786f) {
                    b.this.f11787g = true;
                    b.this.f11785e.dispose();
                    o5.d.a(b.this);
                    b.this.f11781a.onError(new TimeoutException());
                    b.this.f11784d.dispose();
                }
            }
        }

        b(i5.r rVar, long j7, TimeUnit timeUnit, s.c cVar) {
            this.f11781a = rVar;
            this.f11782b = j7;
            this.f11783c = timeUnit;
            this.f11784d = cVar;
        }

        void a(long j7) {
            l5.b bVar = (l5.b) get();
            if (bVar != null) {
                bVar.dispose();
            }
            if (compareAndSet(bVar, q3.f11776f)) {
                o5.d.c(this, this.f11784d.c(new a(j7), this.f11782b, this.f11783c));
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f11785e.dispose();
            this.f11784d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11787g) {
                return;
            }
            this.f11787g = true;
            this.f11781a.onComplete();
            dispose();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11787g) {
                c6.a.s(th);
                return;
            }
            this.f11787g = true;
            this.f11781a.onError(th);
            dispose();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11787g) {
                return;
            }
            long j7 = this.f11786f + 1;
            this.f11786f = j7;
            this.f11781a.onNext(obj);
            a(j7);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11785e, bVar)) {
                this.f11785e = bVar;
                this.f11781a.onSubscribe(this);
                a(0L);
            }
        }
    }

    static final class c extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = -4619702551964128179L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f11792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final s.c f11793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final i5.p f11794e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f11795f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final o5.j f11796g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile long f11797h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f11798i;

        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f11799a;

            a(long j7) {
                this.f11799a = j7;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f11799a == c.this.f11797h) {
                    c.this.f11798i = true;
                    c.this.f11795f.dispose();
                    o5.d.a(c.this);
                    c.this.b();
                    c.this.f11793d.dispose();
                }
            }
        }

        c(i5.r rVar, long j7, TimeUnit timeUnit, s.c cVar, i5.p pVar) {
            this.f11790a = rVar;
            this.f11791b = j7;
            this.f11792c = timeUnit;
            this.f11793d = cVar;
            this.f11794e = pVar;
            this.f11796g = new o5.j(rVar, this, 8);
        }

        void a(long j7) {
            l5.b bVar = (l5.b) get();
            if (bVar != null) {
                bVar.dispose();
            }
            if (compareAndSet(bVar, q3.f11776f)) {
                o5.d.c(this, this.f11793d.c(new a(j7), this.f11791b, this.f11792c));
            }
        }

        void b() {
            this.f11794e.subscribe(new r5.l(this.f11796g));
        }

        @Override // l5.b
        public void dispose() {
            this.f11795f.dispose();
            this.f11793d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11798i) {
                return;
            }
            this.f11798i = true;
            this.f11796g.c(this.f11795f);
            this.f11793d.dispose();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11798i) {
                c6.a.s(th);
                return;
            }
            this.f11798i = true;
            this.f11796g.d(th, this.f11795f);
            this.f11793d.dispose();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11798i) {
                return;
            }
            long j7 = this.f11797h + 1;
            this.f11797h = j7;
            if (this.f11796g.e(obj, this.f11795f)) {
                a(j7);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11795f, bVar)) {
                this.f11795f = bVar;
                if (this.f11796g.f(bVar)) {
                    this.f11790a.onSubscribe(this.f11796g);
                    a(0L);
                }
            }
        }
    }

    public q3(i5.p pVar, long j7, TimeUnit timeUnit, i5.s sVar, i5.p pVar2) {
        super(pVar);
        this.f11777b = j7;
        this.f11778c = timeUnit;
        this.f11779d = sVar;
        this.f11780e = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        if (this.f11780e == null) {
            this.f10983a.subscribe(new b(new b6.e(rVar), this.f11777b, this.f11778c, this.f11779d.a()));
        } else {
            this.f10983a.subscribe(new c(rVar, this.f11777b, this.f11778c, this.f11779d.a(), this.f11780e));
        }
    }

    static final class a implements l5.b {
        a() {
        }

        @Override // l5.b
        public void dispose() {
        }
    }
}
