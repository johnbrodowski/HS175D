package t5;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f12091b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f12093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f12094c;

        a(i5.r rVar, n5.n nVar) {
            this.f12092a = rVar;
            this.f12093b = nVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f12094c.dispose();
            this.f12094c = o5.d.DISPOSED;
        }

        @Override // i5.r
        public void onComplete() {
            l5.b bVar = this.f12094c;
            o5.d dVar = o5.d.DISPOSED;
            if (bVar == dVar) {
                return;
            }
            this.f12094c = dVar;
            this.f12092a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            l5.b bVar = this.f12094c;
            o5.d dVar = o5.d.DISPOSED;
            if (bVar == dVar) {
                c6.a.s(th);
            } else {
                this.f12094c = dVar;
                this.f12092a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12094c == o5.d.DISPOSED) {
                return;
            }
            try {
                Iterator it = ((Iterable) this.f12093b.apply(obj)).iterator();
                i5.r rVar = this.f12092a;
                while (it.hasNext()) {
                    try {
                        try {
                            rVar.onNext(p5.b.e(it.next(), "The iterator returned a null value"));
                        } catch (Throwable th) {
                            m5.b.b(th);
                            this.f12094c.dispose();
                            onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        m5.b.b(th2);
                        this.f12094c.dispose();
                        onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                m5.b.b(th3);
                this.f12094c.dispose();
                onError(th3);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12094c, bVar)) {
                this.f12094c = bVar;
                this.f12092a.onSubscribe(this);
            }
        }
    }

    public x0(i5.p pVar, n5.n nVar) {
        super(pVar);
        this.f12091b = nVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f12091b));
    }
}
