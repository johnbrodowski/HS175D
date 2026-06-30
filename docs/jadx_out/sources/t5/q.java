package t5;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f11750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicBoolean f11751c;

    static final class a extends z5.m implements i5.r {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final b[] f11752k = new b[0];

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final b[] f11753l = new b[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final i5.l f11754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final o5.k f11755g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicReference f11756h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f11757i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f11758j;

        a(i5.l lVar, int i7) {
            super(i7);
            this.f11754f = lVar;
            this.f11756h = new AtomicReference(f11752k);
            this.f11755g = new o5.k();
        }

        public boolean d(b bVar) {
            b[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = (b[]) this.f11756h.get();
                if (bVarArr == f11753l) {
                    return false;
                }
                int length = bVarArr.length;
                bVarArr2 = new b[length + 1];
                System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                bVarArr2[length] = bVar;
            } while (!o5.c.a(this.f11756h, bVarArr, bVarArr2));
            return true;
        }

        public void e() {
            this.f11754f.subscribe(this);
            this.f11757i = true;
        }

        public void f(b bVar) {
            b[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = (b[]) this.f11756h.get();
                int length = bVarArr.length;
                if (length == 0) {
                    return;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        i7 = -1;
                        break;
                    } else if (bVarArr[i7].equals(bVar)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 < 0) {
                    return;
                }
                if (length == 1) {
                    bVarArr2 = f11752k;
                } else {
                    b[] bVarArr3 = new b[length - 1];
                    System.arraycopy(bVarArr, 0, bVarArr3, 0, i7);
                    System.arraycopy(bVarArr, i7 + 1, bVarArr3, i7, (length - i7) - 1);
                    bVarArr2 = bVarArr3;
                }
            } while (!o5.c.a(this.f11756h, bVarArr, bVarArr2));
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11758j) {
                return;
            }
            this.f11758j = true;
            a(z5.n.c());
            this.f11755g.dispose();
            for (b bVar : (b[]) this.f11756h.getAndSet(f11753l)) {
                bVar.a();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11758j) {
                return;
            }
            this.f11758j = true;
            a(z5.n.e(th));
            this.f11755g.dispose();
            for (b bVar : (b[]) this.f11756h.getAndSet(f11753l)) {
                bVar.a();
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11758j) {
                return;
            }
            a(z5.n.l(obj));
            for (b bVar : (b[]) this.f11756h.get()) {
                bVar.a();
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11755g.c(bVar);
        }
    }

    static final class b extends AtomicInteger implements l5.b {
        private static final long serialVersionUID = 7058506693698832024L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a f11760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object[] f11761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f11762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f11764f;

        b(i5.r rVar, a aVar) {
            this.f11759a = rVar;
            this.f11760b = aVar;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            i5.r rVar = this.f11759a;
            int iAddAndGet = 1;
            while (!this.f11764f) {
                int iC = this.f11760b.c();
                if (iC != 0) {
                    Object[] objArrB = this.f11761c;
                    if (objArrB == null) {
                        objArrB = this.f11760b.b();
                        this.f11761c = objArrB;
                    }
                    int length = objArrB.length - 1;
                    int i7 = this.f11763e;
                    int i8 = this.f11762d;
                    while (i7 < iC) {
                        if (this.f11764f) {
                            return;
                        }
                        if (i8 == length) {
                            objArrB = (Object[]) objArrB[length];
                            i8 = 0;
                        }
                        if (z5.n.a(objArrB[i8], rVar)) {
                            return;
                        }
                        i8++;
                        i7++;
                    }
                    if (this.f11764f) {
                        return;
                    }
                    this.f11763e = i7;
                    this.f11762d = i8;
                    this.f11761c = objArrB;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11764f) {
                return;
            }
            this.f11764f = true;
            this.f11760b.f(this);
        }
    }

    private q(i5.l lVar, a aVar) {
        super(lVar);
        this.f11750b = aVar;
        this.f11751c = new AtomicBoolean();
    }

    public static i5.l d(i5.l lVar) {
        return e(lVar, 16);
    }

    public static i5.l e(i5.l lVar, int i7) {
        p5.b.f(i7, "capacityHint");
        return c6.a.o(new q(lVar, new a(lVar, i7)));
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        b bVar = new b(rVar, this.f11750b);
        rVar.onSubscribe(bVar);
        this.f11750b.d(bVar);
        if (!this.f11751c.get() && this.f11751c.compareAndSet(false, true)) {
            this.f11750b.e();
        }
        bVar.a();
    }
}
