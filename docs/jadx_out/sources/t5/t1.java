package t5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.n f11897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Callable f11898d;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.n f11901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Callable f11902d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f11903e;

        a(i5.r rVar, n5.n nVar, n5.n nVar2, Callable callable) {
            this.f11899a = rVar;
            this.f11900b = nVar;
            this.f11901c = nVar2;
            this.f11902d = callable;
        }

        @Override // l5.b
        public void dispose() {
            this.f11903e.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            try {
                this.f11899a.onNext((i5.p) p5.b.e(this.f11902d.call(), "The onComplete ObservableSource returned is null"));
                this.f11899a.onComplete();
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11899a.onError(th);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            try {
                this.f11899a.onNext((i5.p) p5.b.e(this.f11901c.apply(th), "The onError ObservableSource returned is null"));
                this.f11899a.onComplete();
            } catch (Throwable th2) {
                m5.b.b(th2);
                this.f11899a.onError(th2);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            try {
                this.f11899a.onNext((i5.p) p5.b.e(this.f11900b.apply(obj), "The onNext ObservableSource returned is null"));
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11899a.onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11903e, bVar)) {
                this.f11903e = bVar;
                this.f11899a.onSubscribe(this);
            }
        }
    }

    public t1(i5.p pVar, n5.n nVar, n5.n nVar2, Callable callable) {
        super(pVar);
        this.f11896b = nVar;
        this.f11897c = nVar2;
        this.f11898d = callable;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11896b, this.f11897c, this.f11898d));
    }
}
