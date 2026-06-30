package t5;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class u3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.s f11988b;

    static final class a extends AtomicBoolean implements i5.r, l5.b {
        private static final long serialVersionUID = 1015244841293359600L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.s f11990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11991c;

        /* JADX INFO: renamed from: t5.u3$a$a, reason: collision with other inner class name */
        final class RunnableC0150a implements Runnable {
            RunnableC0150a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f11991c.dispose();
            }
        }

        a(i5.r rVar, i5.s sVar) {
            this.f11989a = rVar;
            this.f11990b = sVar;
        }

        @Override // l5.b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f11990b.c(new RunnableC0150a());
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (get()) {
                return;
            }
            this.f11989a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (get()) {
                c6.a.s(th);
            } else {
                this.f11989a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (get()) {
                return;
            }
            this.f11989a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11991c, bVar)) {
                this.f11991c = bVar;
                this.f11989a.onSubscribe(this);
            }
        }
    }

    public u3(i5.p pVar, i5.s sVar) {
        super(pVar);
        this.f11988b = sVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11988b));
    }
}
