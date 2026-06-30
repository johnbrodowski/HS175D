package t5;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class t3 extends i5.t implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable f11923b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f11924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection f11925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11926c;

        a(i5.u uVar, Collection collection) {
            this.f11924a = uVar;
            this.f11925b = collection;
        }

        @Override // l5.b
        public void dispose() {
            this.f11926c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            Collection collection = this.f11925b;
            this.f11925b = null;
            this.f11924a.a(collection);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11925b = null;
            this.f11924a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11925b.add(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11926c, bVar)) {
                this.f11926c = bVar;
                this.f11924a.onSubscribe(this);
            }
        }
    }

    public t3(i5.p pVar, int i7) {
        this.f11922a = pVar;
        this.f11923b = p5.a.e(i7);
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new s3(this.f11922a, this.f11923b));
    }

    @Override // i5.t
    public void e(i5.u uVar) {
        try {
            this.f11922a.subscribe(new a(uVar, (Collection) p5.b.e(this.f11923b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.d(th, uVar);
        }
    }

    public t3(i5.p pVar, Callable callable) {
        this.f11922a = pVar;
        this.f11923b = callable;
    }
}
