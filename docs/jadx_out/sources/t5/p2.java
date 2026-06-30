package t5;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f11723c;

    static final class a extends c {
        private static final long serialVersionUID = -3029755663834015785L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicInteger f11724e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f11725f;

        a(i5.r rVar, i5.p pVar) {
            super(rVar, pVar);
            this.f11724e = new AtomicInteger();
        }

        @Override // t5.p2.c
        void b() {
            this.f11725f = true;
            if (this.f11724e.getAndIncrement() == 0) {
                d();
                this.f11726a.onComplete();
            }
        }

        @Override // t5.p2.c
        void c() {
            this.f11725f = true;
            if (this.f11724e.getAndIncrement() == 0) {
                d();
                this.f11726a.onComplete();
            }
        }

        @Override // t5.p2.c
        void f() {
            if (this.f11724e.getAndIncrement() == 0) {
                do {
                    boolean z7 = this.f11725f;
                    d();
                    if (z7) {
                        this.f11726a.onComplete();
                        return;
                    }
                } while (this.f11724e.decrementAndGet() != 0);
            }
        }
    }

    static final class b extends c {
        private static final long serialVersionUID = -3029755663834015785L;

        b(i5.r rVar, i5.p pVar) {
            super(rVar, pVar);
        }

        @Override // t5.p2.c
        void b() {
            this.f11726a.onComplete();
        }

        @Override // t5.p2.c
        void c() {
            this.f11726a.onComplete();
        }

        @Override // t5.p2.c
        void f() {
            d();
        }
    }

    static abstract class c extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = -3517602651313910099L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.p f11727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference f11728c = new AtomicReference();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11729d;

        c(i5.r rVar, i5.p pVar) {
            this.f11726a = rVar;
            this.f11727b = pVar;
        }

        public void a() {
            this.f11729d.dispose();
            c();
        }

        abstract void b();

        abstract void c();

        void d() {
            Object andSet = getAndSet(null);
            if (andSet != null) {
                this.f11726a.onNext(andSet);
            }
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this.f11728c);
            this.f11729d.dispose();
        }

        public void e(Throwable th) {
            this.f11729d.dispose();
            this.f11726a.onError(th);
        }

        abstract void f();

        boolean g(l5.b bVar) {
            return o5.d.f(this.f11728c, bVar);
        }

        @Override // i5.r
        public void onComplete() {
            o5.d.a(this.f11728c);
            b();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            o5.d.a(this.f11728c);
            this.f11726a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            lazySet(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11729d, bVar)) {
                this.f11729d = bVar;
                this.f11726a.onSubscribe(this);
                if (this.f11728c.get() == null) {
                    this.f11727b.subscribe(new d(this));
                }
            }
        }
    }

    static final class d implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f11730a;

        d(c cVar) {
            this.f11730a = cVar;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11730a.a();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11730a.e(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11730a.f();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11730a.g(bVar);
        }
    }

    public p2(i5.p pVar, i5.p pVar2, boolean z7) {
        super(pVar);
        this.f11722b = pVar2;
        this.f11723c = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        b6.e eVar = new b6.e(rVar);
        if (this.f11723c) {
            this.f10983a.subscribe(new a(eVar, this.f11722b));
        } else {
            this.f10983a.subscribe(new b(eVar, this.f11722b));
        }
    }
}
