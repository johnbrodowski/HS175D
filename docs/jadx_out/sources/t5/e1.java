package t5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable f11206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.c f11207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.f f11208c;

    static final class a implements i5.e, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.c f11210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.f f11211c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f11212d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f11213e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f11214f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f11215g;

        a(i5.r rVar, n5.c cVar, n5.f fVar, Object obj) {
            this.f11209a = rVar;
            this.f11210b = cVar;
            this.f11211c = fVar;
            this.f11212d = obj;
        }

        private void a(Object obj) {
            try {
                this.f11211c.accept(obj);
            } catch (Throwable th) {
                m5.b.b(th);
                c6.a.s(th);
            }
        }

        public void b(Throwable th) {
            if (this.f11214f) {
                c6.a.s(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f11214f = true;
            this.f11209a.onError(th);
        }

        public void c() {
            Object objApply = this.f11212d;
            if (this.f11213e) {
                this.f11212d = null;
                a(objApply);
                return;
            }
            n5.c cVar = this.f11210b;
            while (!this.f11213e) {
                this.f11215g = false;
                try {
                    objApply = cVar.apply(objApply, this);
                    if (this.f11214f) {
                        this.f11213e = true;
                        this.f11212d = null;
                        a(objApply);
                        return;
                    }
                } catch (Throwable th) {
                    m5.b.b(th);
                    this.f11212d = null;
                    this.f11213e = true;
                    b(th);
                    a(objApply);
                    return;
                }
            }
            this.f11212d = null;
            a(objApply);
        }

        @Override // l5.b
        public void dispose() {
            this.f11213e = true;
        }
    }

    public e1(Callable callable, n5.c cVar, n5.f fVar) {
        this.f11206a = callable;
        this.f11207b = cVar;
        this.f11208c = fVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            a aVar = new a(rVar, this.f11207b, this.f11208c, this.f11206a.call());
            rVar.onSubscribe(aVar);
            aVar.c();
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.c(th, rVar);
        }
    }
}
