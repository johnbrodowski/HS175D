package t5;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class v3 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable f12024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f12025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.f f12026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f12027d;

    static final class a extends AtomicBoolean implements i5.r, l5.b {
        private static final long serialVersionUID = 5904473792286235046L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f12029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.f f12030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f12031d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f12032e;

        a(i5.r rVar, Object obj, n5.f fVar, boolean z7) {
            this.f12028a = rVar;
            this.f12029b = obj;
            this.f12030c = fVar;
            this.f12031d = z7;
        }

        void a() {
            if (compareAndSet(false, true)) {
                try {
                    this.f12030c.accept(this.f12029b);
                } catch (Throwable th) {
                    m5.b.b(th);
                    c6.a.s(th);
                }
            }
        }

        @Override // l5.b
        public void dispose() {
            a();
            this.f12032e.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (!this.f12031d) {
                this.f12028a.onComplete();
                this.f12032e.dispose();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f12030c.accept(this.f12029b);
                } catch (Throwable th) {
                    m5.b.b(th);
                    this.f12028a.onError(th);
                    return;
                }
            }
            this.f12032e.dispose();
            this.f12028a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (!this.f12031d) {
                this.f12028a.onError(th);
                this.f12032e.dispose();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f12030c.accept(this.f12029b);
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    th = new m5.a(th, th2);
                }
            }
            this.f12032e.dispose();
            this.f12028a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f12028a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12032e, bVar)) {
                this.f12032e = bVar;
                this.f12028a.onSubscribe(this);
            }
        }
    }

    public v3(Callable callable, n5.n nVar, n5.f fVar, boolean z7) {
        this.f12024a = callable;
        this.f12025b = nVar;
        this.f12026c = fVar;
        this.f12027d = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            Object objCall = this.f12024a.call();
            try {
                ((i5.p) this.f12025b.apply(objCall)).subscribe(new a(rVar, objCall, this.f12026c, this.f12027d));
            } catch (Throwable th) {
                m5.b.b(th);
                try {
                    this.f12026c.accept(objCall);
                    o5.e.c(th, rVar);
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    o5.e.c(new m5.a(th, th2), rVar);
                }
            }
        } catch (Throwable th3) {
            m5.b.b(th3);
            o5.e.c(th3, rVar);
        }
    }
}
