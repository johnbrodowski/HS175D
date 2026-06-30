package t5;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class z1 extends a6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f12167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference f12168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final i5.p f12169c;

    static final class a extends AtomicReference implements l5.b {
        private static final long serialVersionUID = -1100270633763673112L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12170a;

        a(i5.r rVar) {
            this.f12170a = rVar;
        }

        void a(b bVar) {
            if (compareAndSet(null, bVar)) {
                return;
            }
            bVar.c(this);
        }

        @Override // l5.b
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((b) andSet).c(this);
        }
    }

    static final class b implements i5.r, l5.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final a[] f12171e = new a[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final a[] f12172f = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference f12173a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference f12176d = new AtomicReference();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference f12174b = new AtomicReference(f12171e);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicBoolean f12175c = new AtomicBoolean();

        b(AtomicReference atomicReference) {
            this.f12173a = atomicReference;
        }

        boolean a(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f12174b.get();
                if (aVarArr == f12172f) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!o5.c.a(this.f12174b, aVarArr, aVarArr2));
            return true;
        }

        public boolean b() {
            return this.f12174b.get() == f12172f;
        }

        void c(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f12174b.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        i7 = -1;
                        break;
                    } else if (aVarArr[i7].equals(aVar)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = f12171e;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i7);
                    System.arraycopy(aVarArr, i7 + 1, aVarArr3, i7, (length - i7) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!o5.c.a(this.f12174b, aVarArr, aVarArr2));
        }

        @Override // l5.b
        public void dispose() {
            Object obj = this.f12174b.get();
            Object obj2 = f12172f;
            if (obj == obj2 || ((a[]) this.f12174b.getAndSet(obj2)) == obj2) {
                return;
            }
            o5.c.a(this.f12173a, this, null);
            o5.d.a(this.f12176d);
        }

        @Override // i5.r
        public void onComplete() {
            o5.c.a(this.f12173a, this, null);
            for (a aVar : (a[]) this.f12174b.getAndSet(f12172f)) {
                aVar.f12170a.onComplete();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            o5.c.a(this.f12173a, this, null);
            a[] aVarArr = (a[]) this.f12174b.getAndSet(f12172f);
            if (aVarArr.length == 0) {
                c6.a.s(th);
                return;
            }
            for (a aVar : aVarArr) {
                aVar.f12170a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            for (a aVar : (a[]) this.f12174b.get()) {
                aVar.f12170a.onNext(obj);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this.f12176d, bVar);
        }
    }

    static final class c implements i5.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference f12177a;

        c(AtomicReference atomicReference) {
            this.f12177a = atomicReference;
        }

        @Override // i5.p
        public void subscribe(i5.r rVar) {
            a aVar = new a(rVar);
            rVar.onSubscribe(aVar);
            while (true) {
                b bVar = (b) this.f12177a.get();
                if (bVar == null || bVar.b()) {
                    b bVar2 = new b(this.f12177a);
                    if (o5.c.a(this.f12177a, bVar, bVar2)) {
                        bVar = bVar2;
                    } else {
                        continue;
                    }
                }
                if (bVar.a(aVar)) {
                    aVar.a(bVar);
                    return;
                }
            }
        }
    }

    private z1(i5.p pVar, i5.p pVar2, AtomicReference atomicReference) {
        this.f12169c = pVar;
        this.f12167a = pVar2;
        this.f12168b = atomicReference;
    }

    public static a6.a f(i5.p pVar) {
        AtomicReference atomicReference = new AtomicReference();
        return c6.a.k(new z1(new c(atomicReference), pVar, atomicReference));
    }

    @Override // a6.a
    public void d(n5.f fVar) {
        b bVar;
        while (true) {
            bVar = (b) this.f12168b.get();
            if (bVar != null && !bVar.b()) {
                break;
            }
            b bVar2 = new b(this.f12168b);
            if (o5.c.a(this.f12168b, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z7 = false;
        if (!bVar.f12175c.get() && bVar.f12175c.compareAndSet(false, true)) {
            z7 = true;
        }
        try {
            fVar.accept(bVar);
            if (z7) {
                this.f12167a.subscribe(bVar);
            }
        } catch (Throwable th) {
            m5.b.b(th);
            throw z5.j.c(th);
        }
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f12169c.subscribe(rVar);
    }
}
