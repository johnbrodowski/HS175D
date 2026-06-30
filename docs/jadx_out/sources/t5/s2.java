package t5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class s2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.c f11857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable f11858c;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.c f11860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f11861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11863e;

        a(i5.r rVar, n5.c cVar, Object obj) {
            this.f11859a = rVar;
            this.f11860b = cVar;
            this.f11861c = obj;
        }

        @Override // l5.b
        public void dispose() {
            this.f11862d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11863e) {
                return;
            }
            this.f11863e = true;
            this.f11859a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11863e) {
                c6.a.s(th);
            } else {
                this.f11863e = true;
                this.f11859a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11863e) {
                return;
            }
            try {
                Object objE = p5.b.e(this.f11860b.apply(this.f11861c, obj), "The accumulator returned a null value");
                this.f11861c = objE;
                this.f11859a.onNext(objE);
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11862d.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11862d, bVar)) {
                this.f11862d = bVar;
                this.f11859a.onSubscribe(this);
                this.f11859a.onNext(this.f11861c);
            }
        }
    }

    public s2(i5.p pVar, Callable callable, n5.c cVar) {
        super(pVar);
        this.f11857b = cVar;
        this.f11858c = callable;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            this.f10983a.subscribe(new a(rVar, this.f11857b, p5.b.e(this.f11858c.call(), "The seed supplied is null")));
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.c(th, rVar);
        }
    }
}
