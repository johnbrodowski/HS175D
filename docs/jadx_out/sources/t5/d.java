package t5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f11153b;

    static final class a extends b6.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile Object f11154b;

        /* JADX INFO: renamed from: t5.d$a$a, reason: collision with other inner class name */
        final class C0143a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Object f11155a;

            C0143a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f11155a = a.this.f11154b;
                return !z5.n.i(r0);
            }

            @Override // java.util.Iterator
            public Object next() {
                try {
                    if (this.f11155a == null) {
                        this.f11155a = a.this.f11154b;
                    }
                    if (z5.n.i(this.f11155a)) {
                        throw new NoSuchElementException();
                    }
                    if (z5.n.k(this.f11155a)) {
                        throw z5.j.c(z5.n.g(this.f11155a));
                    }
                    Object objH = z5.n.h(this.f11155a);
                    this.f11155a = null;
                    return objH;
                } catch (Throwable th) {
                    this.f11155a = null;
                    throw th;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        a(Object obj) {
            this.f11154b = z5.n.l(obj);
        }

        public C0143a b() {
            return new C0143a();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11154b = z5.n.c();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11154b = z5.n.e(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11154b = z5.n.l(obj);
        }
    }

    public d(i5.p pVar, Object obj) {
        this.f11152a = pVar;
        this.f11153b = obj;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f11153b);
        this.f11152a.subscribe(aVar);
        return aVar.b();
    }
}
