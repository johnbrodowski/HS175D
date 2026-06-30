package t5;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p[] f11868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable f11869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.n f11870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f11871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f11872e;

    static final class a implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f11873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference f11875c = new AtomicReference();

        a(b bVar, int i7) {
            this.f11873a = bVar;
            this.f11874b = i7;
        }

        public void a() {
            o5.d.a(this.f11875c);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11873a.e(null, this.f11874b);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11873a.g(th);
            this.f11873a.e(null, this.f11874b);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11873a.e(obj, this.f11874b);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this.f11875c, bVar);
        }
    }

    static final class b extends AtomicInteger implements l5.b {
        private static final long serialVersionUID = 8567835998786448817L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a[] f11878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object[] f11879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final v5.c f11880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f11881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f11882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f11883h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final z5.c f11884i = new z5.c();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f11885j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f11886k;

        b(i5.r rVar, n5.n nVar, int i7, int i8, boolean z7) {
            this.f11876a = rVar;
            this.f11877b = nVar;
            this.f11881f = z7;
            this.f11879d = new Object[i7];
            this.f11878c = new a[i7];
            this.f11880e = new v5.c(i8);
        }

        void a(v5.c cVar) {
            d(cVar);
            b();
        }

        void b() {
            for (a aVar : this.f11878c) {
                aVar.a();
            }
        }

        boolean c(boolean z7, boolean z8, i5.r rVar, v5.c cVar, boolean z9) {
            if (this.f11882g) {
                a(cVar);
                return true;
            }
            if (!z7) {
                return false;
            }
            if (z9) {
                if (!z8) {
                    return false;
                }
                a(cVar);
                Throwable thB = this.f11884i.b();
                if (thB != null) {
                    rVar.onError(thB);
                } else {
                    rVar.onComplete();
                }
                return true;
            }
            if (((Throwable) this.f11884i.get()) != null) {
                a(cVar);
                rVar.onError(this.f11884i.b());
                return true;
            }
            if (!z8) {
                return false;
            }
            d(this.f11880e);
            rVar.onComplete();
            return true;
        }

        void d(v5.c cVar) {
            synchronized (this) {
                Arrays.fill(this.f11879d, (Object) null);
            }
            cVar.clear();
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11882g) {
                return;
            }
            this.f11882g = true;
            b();
            if (getAndIncrement() == 0) {
                d(this.f11880e);
            }
        }

        void e(Object obj, int i7) {
            a aVar = this.f11878c[i7];
            synchronized (this) {
                try {
                    if (this.f11882g) {
                        return;
                    }
                    Object[] objArr = this.f11879d;
                    int length = objArr.length;
                    Object obj2 = objArr[i7];
                    int i8 = this.f11885j;
                    if (obj2 == null) {
                        i8++;
                        this.f11885j = i8;
                    }
                    int i9 = this.f11886k;
                    if (obj == null) {
                        i9++;
                        this.f11886k = i9;
                    } else {
                        objArr[i7] = obj;
                    }
                    boolean z7 = i8 == length;
                    if (i9 == length || (obj == null && obj2 == null)) {
                        this.f11883h = true;
                    } else if (obj != null && z7) {
                        this.f11880e.m(aVar, objArr.clone());
                    } else if (obj == null && this.f11884i.get() != null) {
                        this.f11883h = true;
                    }
                    if (z7 || obj == null) {
                        f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        
            r10 = addAndGet(-r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        
            if (r10 != 0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void f() {
            /*
                r12 = this;
                int r0 = r12.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                v5.c r0 = r12.f11880e
                i5.r r7 = r12.f11876a
                boolean r8 = r12.f11881f
                r9 = 1
                r10 = r9
            Lf:
                boolean r2 = r12.f11883h
                boolean r3 = r0.isEmpty()
                r1 = r12
                r4 = r7
                r5 = r0
                r6 = r8
                boolean r1 = r1.c(r2, r3, r4, r5, r6)
                if (r1 == 0) goto L20
                return
            L20:
                boolean r2 = r12.f11883h
                java.lang.Object r1 = r0.poll()
                t5.t$a r1 = (t5.t.a) r1
                if (r1 != 0) goto L2c
                r11 = r9
                goto L2e
            L2c:
                r1 = 0
                r11 = r1
            L2e:
                r1 = r12
                r3 = r11
                r4 = r7
                r5 = r0
                r6 = r8
                boolean r1 = r1.c(r2, r3, r4, r5, r6)
                if (r1 == 0) goto L3a
                return
            L3a:
                if (r11 == 0) goto L44
                int r1 = -r10
                int r10 = r12.addAndGet(r1)
                if (r10 != 0) goto Lf
                return
            L44:
                java.lang.Object r1 = r0.poll()
                java.lang.Object[] r1 = (java.lang.Object[]) r1
                n5.n r2 = r12.f11877b     // Catch: java.lang.Throwable -> L5a
                java.lang.Object r1 = r2.apply(r1)     // Catch: java.lang.Throwable -> L5a
                java.lang.String r2 = "The combiner returned a null"
                java.lang.Object r1 = p5.b.e(r1, r2)     // Catch: java.lang.Throwable -> L5a
                r7.onNext(r1)
                goto L20
            L5a:
                r1 = move-exception
                m5.b.b(r1)
                r12.f11882g = r9
                r12.a(r0)
                r7.onError(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t5.t.b.f():void");
        }

        void g(Throwable th) {
            if (this.f11884i.a(th)) {
                return;
            }
            c6.a.s(th);
        }

        public void h(i5.p[] pVarArr) {
            a[] aVarArr = this.f11878c;
            int length = aVarArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                aVarArr[i7] = new a(this, i7);
            }
            lazySet(0);
            this.f11876a.onSubscribe(this);
            for (int i8 = 0; i8 < length && !this.f11883h && !this.f11882g; i8++) {
                pVarArr[i8].subscribe(aVarArr[i8]);
            }
        }
    }

    public t(i5.p[] pVarArr, Iterable iterable, n5.n nVar, int i7, boolean z7) {
        this.f11868a = pVarArr;
        this.f11869b = iterable;
        this.f11870c = nVar;
        this.f11871d = i7;
        this.f11872e = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        int length;
        i5.p[] pVarArr = this.f11868a;
        if (pVarArr == null) {
            pVarArr = new i5.l[8];
            length = 0;
            for (i5.p pVar : this.f11869b) {
                if (length == pVarArr.length) {
                    i5.p[] pVarArr2 = new i5.p[(length >> 2) + length];
                    System.arraycopy(pVarArr, 0, pVarArr2, 0, length);
                    pVarArr = pVarArr2;
                }
                pVarArr[length] = pVar;
                length++;
            }
        } else {
            length = pVarArr.length;
        }
        int i7 = length;
        if (i7 == 0) {
            o5.e.b(rVar);
        } else {
            new b(rVar, this.f11870c, i7, this.f11871d, this.f11872e).h(pVarArr);
        }
    }
}
