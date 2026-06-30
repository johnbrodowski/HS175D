package t5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable f11801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.b f11802c;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.b f11804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f11805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11806d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11807e;

        a(i5.r rVar, Object obj, n5.b bVar) {
            this.f11803a = rVar;
            this.f11804b = bVar;
            this.f11805c = obj;
        }

        @Override // l5.b
        public void dispose() {
            this.f11806d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11807e) {
                return;
            }
            this.f11807e = true;
            this.f11803a.onNext(this.f11805c);
            this.f11803a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11807e) {
                c6.a.s(th);
            } else {
                this.f11807e = true;
                this.f11803a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11807e) {
                return;
            }
            try {
                this.f11804b.a(this.f11805c, obj);
            } catch (Throwable th) {
                this.f11806d.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11806d, bVar)) {
                this.f11806d = bVar;
                this.f11803a.onSubscribe(this);
            }
        }
    }

    public r(i5.p pVar, Callable callable, n5.b bVar) {
        super(pVar);
        this.f11801b = callable;
        this.f11802c = bVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        try {
            this.f10983a.subscribe(new a(rVar, p5.b.e(this.f11801b.call(), "The initialSupplier returned a null value"), this.f11802c));
        } catch (Throwable th) {
            o5.e.c(th, rVar);
        }
    }
}
