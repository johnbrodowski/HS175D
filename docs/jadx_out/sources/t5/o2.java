package t5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f11664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i5.s f11665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f11666e;

    static final class a extends c {
        private static final long serialVersionUID = -7139995637533111443L;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicInteger f11667g;

        a(i5.r rVar, long j7, TimeUnit timeUnit, i5.s sVar) {
            super(rVar, j7, timeUnit, sVar);
            this.f11667g = new AtomicInteger(1);
        }

        @Override // t5.o2.c
        void b() {
            c();
            if (this.f11667g.decrementAndGet() == 0) {
                this.f11668a.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11667g.incrementAndGet() == 2) {
                c();
                if (this.f11667g.decrementAndGet() == 0) {
                    this.f11668a.onComplete();
                }
            }
        }
    }

    static final class b extends c {
        private static final long serialVersionUID = -7139995637533111443L;

        b(i5.r rVar, long j7, TimeUnit timeUnit, i5.s sVar) {
            super(rVar, j7, timeUnit, sVar);
        }

        @Override // t5.o2.c
        void b() {
            this.f11668a.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            c();
        }
    }

    static abstract class c extends AtomicReference implements i5.r, l5.b, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f11670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final i5.s f11671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference f11672e = new AtomicReference();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f11673f;

        c(i5.r rVar, long j7, TimeUnit timeUnit, i5.s sVar) {
            this.f11668a = rVar;
            this.f11669b = j7;
            this.f11670c = timeUnit;
            this.f11671d = sVar;
        }

        void a() {
            o5.d.a(this.f11672e);
        }

        abstract void b();

        void c() {
            Object andSet = getAndSet(null);
            if (andSet != null) {
                this.f11668a.onNext(andSet);
            }
        }

        @Override // l5.b
        public void dispose() {
            a();
            this.f11673f.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            a();
            b();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            a();
            this.f11668a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            lazySet(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11673f, bVar)) {
                this.f11673f = bVar;
                this.f11668a.onSubscribe(this);
                i5.s sVar = this.f11671d;
                long j7 = this.f11669b;
                o5.d.c(this.f11672e, sVar.e(this, j7, j7, this.f11670c));
            }
        }
    }

    public o2(i5.p pVar, long j7, TimeUnit timeUnit, i5.s sVar, boolean z7) {
        super(pVar);
        this.f11663b = j7;
        this.f11664c = timeUnit;
        this.f11665d = sVar;
        this.f11666e = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        b6.e eVar = new b6.e(rVar);
        if (this.f11666e) {
            this.f10983a.subscribe(new a(eVar, this.f11663b, this.f11664c, this.f11665d));
        } else {
            this.f10983a.subscribe(new b(eVar, this.f11663b, this.f11664c, this.f11665d));
        }
    }
}
