package t5;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable f11864b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Collection f11865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.r f11866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11867c;

        a(i5.r rVar, Collection collection) {
            this.f11866b = rVar;
            this.f11865a = collection;
        }

        @Override // l5.b
        public void dispose() {
            this.f11867c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            Collection collection = this.f11865a;
            this.f11865a = null;
            this.f11866b.onNext(collection);
            this.f11866b.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11865a = null;
            this.f11866b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11865a.add(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11867c, bVar)) {
                this.f11867c = bVar;
                this.f11866b.onSubscribe(this);
            }
        }
    }

    public s3(i5.p pVar, int i7) {
        super(pVar);
        this.f11864b = p5.a.e(i7);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            this.f10983a.subscribe(new a(rVar, (Collection) p5.b.e(this.f11864b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.c(th, rVar);
        }
    }

    public s3(i5.p pVar, Callable callable) {
        super(pVar);
        this.f11864b = callable;
    }
}
