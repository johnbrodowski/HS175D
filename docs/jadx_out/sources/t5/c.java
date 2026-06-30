package t5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11105a;

    public c(i5.p pVar) {
        this.f11105a = pVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a();
        i5.l.wrap(this.f11105a).materialize().subscribe(aVar);
        return aVar;
    }

    static final class a extends b6.c implements Iterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i5.k f11106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Semaphore f11107c = new Semaphore(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference f11108d = new AtomicReference();

        a() {
        }

        @Override // i5.r
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(i5.k kVar) {
            if (this.f11108d.getAndSet(kVar) == null) {
                this.f11107c.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            i5.k kVar = this.f11106b;
            if (kVar != null && kVar.g()) {
                throw z5.j.c(this.f11106b.d());
            }
            if (this.f11106b == null) {
                try {
                    z5.e.b();
                    this.f11107c.acquire();
                    i5.k kVar2 = (i5.k) this.f11108d.getAndSet(null);
                    this.f11106b = kVar2;
                    if (kVar2.g()) {
                        throw z5.j.c(kVar2.d());
                    }
                } catch (InterruptedException e8) {
                    dispose();
                    this.f11106b = i5.k.b(e8);
                    throw z5.j.c(e8);
                }
            }
            return this.f11106b.h();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objE = this.f11106b.e();
            this.f11106b = null;
            return objE;
        }

        @Override // i5.r
        public void onError(Throwable th) {
            c6.a.s(th);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // i5.r
        public void onComplete() {
        }
    }
}
