package t5;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable f11296c;

    static final class a extends r5.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Collection f11297f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final n5.n f11298g;

        a(i5.r rVar, n5.n nVar, Collection collection) {
            super(rVar);
            this.f11298g = nVar;
            this.f11297f = collection;
        }

        @Override // q5.c
        public int a(int i7) {
            return e(i7);
        }

        @Override // r5.a, q5.f
        public void clear() {
            this.f11297f.clear();
            super.clear();
        }

        @Override // r5.a, i5.r
        public void onComplete() {
            if (this.f10381d) {
                return;
            }
            this.f10381d = true;
            this.f11297f.clear();
            this.f10378a.onComplete();
        }

        @Override // r5.a, i5.r
        public void onError(Throwable th) {
            if (this.f10381d) {
                c6.a.s(th);
                return;
            }
            this.f10381d = true;
            this.f11297f.clear();
            this.f10378a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f10381d) {
                return;
            }
            if (this.f10382e != 0) {
                this.f10378a.onNext(null);
                return;
            }
            try {
                if (this.f11297f.add(p5.b.e(this.f11298g.apply(obj), "The keySelector returned a null key"))) {
                    this.f10378a.onNext(obj);
                }
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // q5.f
        public Object poll() {
            Object objPoll;
            do {
                objPoll = this.f10380c.poll();
                if (objPoll == null) {
                    break;
                }
            } while (!this.f11297f.add(p5.b.e(this.f11298g.apply(objPoll), "The keySelector returned a null key")));
            return objPoll;
        }
    }

    public g0(i5.p pVar, n5.n nVar, Callable callable) {
        super(pVar);
        this.f11295b = nVar;
        this.f11296c = callable;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        try {
            this.f10983a.subscribe(new a(rVar, this.f11295b, (Collection) p5.b.e(this.f11296c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.c(th, rVar);
        }
    }
}
