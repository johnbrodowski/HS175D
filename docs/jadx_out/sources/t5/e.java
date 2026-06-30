package t5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11193a;

    static final class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f11194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i5.p f11195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f11196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11197d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11198e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Throwable f11199f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f11200g;

        a(i5.p pVar, b bVar) {
            this.f11195b = pVar;
            this.f11194a = bVar;
        }

        private boolean a() {
            if (!this.f11200g) {
                this.f11200g = true;
                this.f11194a.c();
                new u1(this.f11195b).subscribe(this.f11194a);
            }
            try {
                i5.k kVarD = this.f11194a.d();
                if (kVarD.h()) {
                    this.f11198e = false;
                    this.f11196c = kVarD.e();
                    return true;
                }
                this.f11197d = false;
                if (kVarD.f()) {
                    return false;
                }
                Throwable thD = kVarD.d();
                this.f11199f = thD;
                throw z5.j.c(thD);
            } catch (InterruptedException e8) {
                this.f11194a.dispose();
                this.f11199f = e8;
                throw z5.j.c(e8);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f11199f;
            if (th != null) {
                throw z5.j.c(th);
            }
            if (this.f11197d) {
                return !this.f11198e || a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            Throwable th = this.f11199f;
            if (th != null) {
                throw z5.j.c(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f11198e = true;
            return this.f11196c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    public e(i5.p pVar) {
        this.f11193a = pVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new a(this.f11193a, new b());
    }

    static final class b extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BlockingQueue f11201b = new ArrayBlockingQueue(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f11202c = new AtomicInteger();

        b() {
        }

        @Override // i5.r
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(i5.k kVar) {
            if (this.f11202c.getAndSet(0) == 1 || !kVar.h()) {
                while (!this.f11201b.offer(kVar)) {
                    i5.k kVar2 = (i5.k) this.f11201b.poll();
                    if (kVar2 != null && !kVar2.h()) {
                        kVar = kVar2;
                    }
                }
            }
        }

        void c() {
            this.f11202c.set(1);
        }

        public i5.k d() {
            c();
            z5.e.b();
            return (i5.k) this.f11201b.take();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            c6.a.s(th);
        }

        @Override // i5.r
        public void onComplete() {
        }
    }
}
