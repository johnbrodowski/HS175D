package t5;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f11829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f11830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f11831e;

    static final class a extends AtomicReference implements i5.r {
        private static final long serialVersionUID = -4606175640614850599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f11832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b f11833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f11834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile q5.f f11835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11836e;

        a(b bVar, long j7) {
            this.f11832a = j7;
            this.f11833b = bVar;
        }

        public void a() {
            o5.d.a(this);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11834c = true;
            this.f11833b.d();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (!this.f11833b.f11846h.a(th)) {
                c6.a.s(th);
                return;
            }
            b bVar = this.f11833b;
            if (!bVar.f11841c) {
                bVar.c();
            }
            this.f11834c = true;
            this.f11833b.d();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11836e == 0) {
                this.f11833b.h(obj, this);
            } else {
                this.f11833b.d();
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.f(this, bVar) && (bVar instanceof q5.b)) {
                q5.b bVar2 = (q5.b) bVar;
                int iA = bVar2.a(7);
                if (iA == 1) {
                    this.f11836e = iA;
                    this.f11835d = bVar2;
                    this.f11834c = true;
                    this.f11833b.d();
                    return;
                }
                if (iA == 2) {
                    this.f11836e = iA;
                    this.f11835d = bVar2;
                }
            }
        }
    }

    static final class b extends AtomicInteger implements l5.b, i5.r {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final a[] f11837q = new a[0];

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final a[] f11838r = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f11841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f11842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f11843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile q5.e f11844f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f11845g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final z5.c f11846h = new z5.c();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f11847i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicReference f11848j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        l5.b f11849k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f11850l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f11851m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f11852n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Queue f11853o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11854p;

        b(i5.r rVar, n5.n nVar, boolean z7, int i7, int i8) {
            this.f11839a = rVar;
            this.f11840b = nVar;
            this.f11841c = z7;
            this.f11842d = i7;
            this.f11843e = i8;
            if (i7 != Integer.MAX_VALUE) {
                this.f11853o = new ArrayDeque(i7);
            }
            this.f11848j = new AtomicReference(f11837q);
        }

        boolean a(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f11848j.get();
                if (aVarArr == f11838r) {
                    aVar.a();
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!o5.c.a(this.f11848j, aVarArr, aVarArr2));
            return true;
        }

        boolean b() {
            if (this.f11847i) {
                return true;
            }
            Throwable th = (Throwable) this.f11846h.get();
            if (this.f11841c || th == null) {
                return false;
            }
            c();
            Throwable thB = this.f11846h.b();
            if (thB != z5.j.f13290a) {
                this.f11839a.onError(thB);
            }
            return true;
        }

        boolean c() {
            a[] aVarArr;
            this.f11849k.dispose();
            a[] aVarArr2 = (a[]) this.f11848j.get();
            a[] aVarArr3 = f11838r;
            if (aVarArr2 == aVarArr3 || (aVarArr = (a[]) this.f11848j.getAndSet(aVarArr3)) == aVarArr3) {
                return false;
            }
            for (a aVar : aVarArr) {
                aVar.a();
            }
            return true;
        }

        void d() {
            if (getAndIncrement() == 0) {
                e();
            }
        }

        @Override // l5.b
        public void dispose() {
            Throwable thB;
            if (this.f11847i) {
                return;
            }
            this.f11847i = true;
            if (!c() || (thB = this.f11846h.b()) == null || thB == z5.j.f13290a) {
                return;
            }
            c6.a.s(thB);
        }

        void e() {
            i5.r rVar = this.f11839a;
            int iAddAndGet = 1;
            while (!b()) {
                q5.e eVar = this.f11844f;
                if (eVar != null) {
                    while (!b()) {
                        Object objPoll = eVar.poll();
                        if (objPoll != null) {
                            rVar.onNext(objPoll);
                        } else if (objPoll == null) {
                        }
                    }
                    return;
                }
                boolean z7 = this.f11845g;
                q5.e eVar2 = this.f11844f;
                a[] aVarArr = (a[]) this.f11848j.get();
                int length = aVarArr.length;
                if (z7 && ((eVar2 == null || eVar2.isEmpty()) && length == 0)) {
                    Throwable thB = this.f11846h.b();
                    if (thB != z5.j.f13290a) {
                        if (thB == null) {
                            rVar.onComplete();
                            return;
                        } else {
                            rVar.onError(thB);
                            return;
                        }
                    }
                    return;
                }
                boolean z8 = false;
                if (length != 0) {
                    long j7 = this.f11851m;
                    int i7 = this.f11852n;
                    if (length <= i7 || aVarArr[i7].f11832a != j7) {
                        if (length <= i7) {
                            i7 = 0;
                        }
                        for (int i8 = 0; i8 < length && aVarArr[i7].f11832a != j7; i8++) {
                            i7++;
                            if (i7 == length) {
                                i7 = 0;
                            }
                        }
                        this.f11852n = i7;
                        this.f11851m = aVarArr[i7].f11832a;
                    }
                    int i9 = 0;
                    boolean z9 = false;
                    while (i9 < length) {
                        if (b()) {
                            return;
                        }
                        a aVar = aVarArr[i7];
                        while (!b()) {
                            q5.f fVar = aVar.f11835d;
                            if (fVar != null) {
                                do {
                                    try {
                                        Object objPoll2 = fVar.poll();
                                        if (objPoll2 != null) {
                                            rVar.onNext(objPoll2);
                                        } else if (objPoll2 == null) {
                                        }
                                    } catch (Throwable th) {
                                        m5.b.b(th);
                                        aVar.a();
                                        this.f11846h.a(th);
                                        if (b()) {
                                            return;
                                        }
                                        f(aVar);
                                        i9++;
                                        z9 = true;
                                    }
                                } while (!b());
                                return;
                            }
                            boolean z10 = aVar.f11834c;
                            q5.f fVar2 = aVar.f11835d;
                            if (z10 && (fVar2 == null || fVar2.isEmpty())) {
                                f(aVar);
                                if (b()) {
                                    return;
                                } else {
                                    z9 = true;
                                }
                            }
                            i7++;
                            if (i7 == length) {
                                i7 = 0;
                            }
                            i9++;
                        }
                        return;
                    }
                    this.f11852n = i7;
                    this.f11851m = aVarArr[i7].f11832a;
                    z8 = z9;
                }
                if (!z8) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (this.f11842d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            i5.p pVar = (i5.p) this.f11853o.poll();
                            if (pVar == null) {
                                this.f11854p--;
                            } else {
                                g(pVar);
                            }
                        } finally {
                        }
                    }
                } else {
                    continue;
                }
            }
        }

        void f(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f11848j.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        i7 = -1;
                        break;
                    } else if (aVarArr[i7] == aVar) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = f11837q;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i7);
                    System.arraycopy(aVarArr, i7 + 1, aVarArr3, i7, (length - i7) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!o5.c.a(this.f11848j, aVarArr, aVarArr2));
        }

        void g(i5.p pVar) {
            while (pVar instanceof Callable) {
                i((Callable) pVar);
                if (this.f11842d == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        pVar = (i5.p) this.f11853o.poll();
                        if (pVar == null) {
                            this.f11854p--;
                            return;
                        }
                    } finally {
                    }
                }
            }
            long j7 = this.f11850l;
            this.f11850l = 1 + j7;
            a aVar = new a(this, j7);
            if (a(aVar)) {
                pVar.subscribe(aVar);
            }
        }

        void h(Object obj, a aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f11839a.onNext(obj);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                q5.f cVar = aVar.f11835d;
                if (cVar == null) {
                    cVar = new v5.c(this.f11843e);
                    aVar.f11835d = cVar;
                }
                cVar.offer(obj);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            e();
        }

        void i(Callable callable) {
            try {
                Object objCall = callable.call();
                if (objCall == null) {
                    return;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.f11839a.onNext(objCall);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    q5.e cVar = this.f11844f;
                    if (cVar == null) {
                        cVar = this.f11842d == Integer.MAX_VALUE ? new v5.c(this.f11843e) : new v5.b(this.f11842d);
                        this.f11844f = cVar;
                    }
                    if (!cVar.offer(objCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    } else if (getAndIncrement() != 0) {
                        return;
                    }
                }
                e();
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11846h.a(th);
                d();
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11845g) {
                return;
            }
            this.f11845g = true;
            d();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11845g) {
                c6.a.s(th);
            } else if (!this.f11846h.a(th)) {
                c6.a.s(th);
            } else {
                this.f11845g = true;
                d();
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11845g) {
                return;
            }
            try {
                i5.p pVar = (i5.p) p5.b.e(this.f11840b.apply(obj), "The mapper returned a null ObservableSource");
                if (this.f11842d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i7 = this.f11854p;
                            if (i7 == this.f11842d) {
                                this.f11853o.offer(pVar);
                                return;
                            }
                            this.f11854p = i7 + 1;
                        } finally {
                        }
                    }
                }
                g(pVar);
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11849k.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11849k, bVar)) {
                this.f11849k = bVar;
                this.f11839a.onSubscribe(this);
            }
        }
    }

    public s0(i5.p pVar, n5.n nVar, boolean z7, int i7, int i8) {
        super(pVar);
        this.f11828b = nVar;
        this.f11829c = z7;
        this.f11830d = i7;
        this.f11831e = i8;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        if (q2.b(this.f10983a, rVar, this.f11828b)) {
            return;
        }
        this.f10983a.subscribe(new b(rVar, this.f11828b, this.f11829c, this.f11830d, this.f11831e));
    }
}
