package t5;

import i5.s;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f11110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i5.s f11111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f11112e;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f11115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final s.c f11116d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f11117e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f11118f;

        /* JADX INFO: renamed from: t5.c0$a$a, reason: collision with other inner class name */
        final class RunnableC0142a implements Runnable {
            RunnableC0142a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f11113a.onComplete();
                } finally {
                    a.this.f11116d.dispose();
                }
            }
        }

        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f11120a;

            b(Throwable th) {
                this.f11120a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f11113a.onError(this.f11120a);
                } finally {
                    a.this.f11116d.dispose();
                }
            }
        }

        final class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f11122a;

            c(Object obj) {
                this.f11122a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f11113a.onNext(this.f11122a);
            }
        }

        a(i5.r rVar, long j7, TimeUnit timeUnit, s.c cVar, boolean z7) {
            this.f11113a = rVar;
            this.f11114b = j7;
            this.f11115c = timeUnit;
            this.f11116d = cVar;
            this.f11117e = z7;
        }

        @Override // l5.b
        public void dispose() {
            this.f11118f.dispose();
            this.f11116d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11116d.c(new RunnableC0142a(), this.f11114b, this.f11115c);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11116d.c(new b(th), this.f11117e ? this.f11114b : 0L, this.f11115c);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11116d.c(new c(obj), this.f11114b, this.f11115c);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11118f, bVar)) {
                this.f11118f = bVar;
                this.f11113a.onSubscribe(this);
            }
        }
    }

    public c0(i5.p pVar, long j7, TimeUnit timeUnit, i5.s sVar, boolean z7) {
        super(pVar);
        this.f11109b = j7;
        this.f11110c = timeUnit;
        this.f11111d = sVar;
        this.f11112e = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(this.f11112e ? rVar : new b6.e(rVar), this.f11109b, this.f11110c, this.f11111d.a(), this.f11112e));
    }
}
