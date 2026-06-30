package t5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f11066b;

    static final class a extends AtomicReference implements i5.r, Iterator, l5.b {
        private static final long serialVersionUID = 6695226475494099826L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v5.c f11067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Lock f11068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Condition f11069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f11070d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Throwable f11071e;

        a(int i7) {
            this.f11067a = new v5.c(i7);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f11068b = reentrantLock;
            this.f11069c = reentrantLock.newCondition();
        }

        void a() {
            this.f11068b.lock();
            try {
                this.f11069c.signalAll();
            } finally {
                this.f11068b.unlock();
            }
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (true) {
                boolean z7 = this.f11070d;
                boolean zIsEmpty = this.f11067a.isEmpty();
                if (z7) {
                    Throwable th = this.f11071e;
                    if (th != null) {
                        throw z5.j.c(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                try {
                    z5.e.b();
                    this.f11068b.lock();
                    while (!this.f11070d && this.f11067a.isEmpty()) {
                        try {
                            this.f11069c.await();
                        } finally {
                        }
                    }
                    this.f11068b.unlock();
                } catch (InterruptedException e8) {
                    o5.d.a(this);
                    a();
                    throw z5.j.c(e8);
                }
            }
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                return this.f11067a.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11070d = true;
            a();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11071e = th;
            this.f11070d = true;
            a();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11067a.offer(obj);
            a();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this, bVar);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public b(i5.p pVar, int i7) {
        this.f11065a = pVar;
        this.f11066b = i7;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f11066b);
        this.f11065a.subscribe(aVar);
        return aVar;
    }
}
