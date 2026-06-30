package t5;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e4 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.l f11228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable f11229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.c f11230c;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator f11232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.c f11233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11235e;

        a(i5.r rVar, Iterator it, n5.c cVar) {
            this.f11231a = rVar;
            this.f11232b = it;
            this.f11233c = cVar;
        }

        void a(Throwable th) {
            this.f11235e = true;
            this.f11234d.dispose();
            this.f11231a.onError(th);
        }

        @Override // l5.b
        public void dispose() {
            this.f11234d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11235e) {
                return;
            }
            this.f11235e = true;
            this.f11231a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11235e) {
                c6.a.s(th);
            } else {
                this.f11235e = true;
                this.f11231a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11235e) {
                return;
            }
            try {
                try {
                    this.f11231a.onNext(p5.b.e(this.f11233c.apply(obj, p5.b.e(this.f11232b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.f11232b.hasNext()) {
                            return;
                        }
                        this.f11235e = true;
                        this.f11234d.dispose();
                        this.f11231a.onComplete();
                    } catch (Throwable th) {
                        m5.b.b(th);
                        a(th);
                    }
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    a(th2);
                }
            } catch (Throwable th3) {
                m5.b.b(th3);
                a(th3);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11234d, bVar)) {
                this.f11234d = bVar;
                this.f11231a.onSubscribe(this);
            }
        }
    }

    public e4(i5.l lVar, Iterable iterable, n5.c cVar) {
        this.f11228a = lVar;
        this.f11229b = iterable;
        this.f11230c = cVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            Iterator it = (Iterator) p5.b.e(this.f11229b.iterator(), "The iterator returned by other is null");
            try {
                if (it.hasNext()) {
                    this.f11228a.subscribe(new a(rVar, it, this.f11230c));
                } else {
                    o5.e.b(rVar);
                }
            } catch (Throwable th) {
                m5.b.b(th);
                o5.e.c(th, rVar);
            }
        } catch (Throwable th2) {
            m5.b.b(th2);
            o5.e.c(th2, rVar);
        }
    }
}
