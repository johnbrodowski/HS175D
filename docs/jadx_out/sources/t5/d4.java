package t5;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class d4 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p[] f11177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable f11178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.n f11179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f11180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f11181e;

    static final class a extends AtomicInteger implements l5.b {
        private static final long serialVersionUID = 2983708048395377667L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final b[] f11184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object[] f11185d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f11186e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f11187f;

        a(i5.r rVar, n5.n nVar, int i7, boolean z7) {
            this.f11182a = rVar;
            this.f11183b = nVar;
            this.f11184c = new b[i7];
            this.f11185d = new Object[i7];
            this.f11186e = z7;
        }

        void a() {
            d();
            b();
        }

        void b() {
            for (b bVar : this.f11184c) {
                bVar.a();
            }
        }

        boolean c(boolean z7, boolean z8, i5.r rVar, boolean z9, b bVar) {
            if (this.f11187f) {
                a();
                return true;
            }
            if (!z7) {
                return false;
            }
            if (z9) {
                if (!z8) {
                    return false;
                }
                Throwable th = bVar.f11191d;
                a();
                if (th != null) {
                    rVar.onError(th);
                } else {
                    rVar.onComplete();
                }
                return true;
            }
            Throwable th2 = bVar.f11191d;
            if (th2 != null) {
                a();
                rVar.onError(th2);
                return true;
            }
            if (!z8) {
                return false;
            }
            a();
            rVar.onComplete();
            return true;
        }

        void d() {
            for (b bVar : this.f11184c) {
                bVar.f11189b.clear();
            }
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11187f) {
                return;
            }
            this.f11187f = true;
            b();
            if (getAndIncrement() == 0) {
                d();
            }
        }

        public void e() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            b[] bVarArr = this.f11184c;
            i5.r rVar = this.f11182a;
            Object[] objArr = this.f11185d;
            boolean z7 = this.f11186e;
            int iAddAndGet = 1;
            while (true) {
                int i7 = 0;
                int i8 = 0;
                for (b bVar : bVarArr) {
                    if (objArr[i8] == null) {
                        boolean z8 = bVar.f11190c;
                        Object objPoll = bVar.f11189b.poll();
                        boolean z9 = objPoll == null;
                        if (c(z8, z9, rVar, z7, bVar)) {
                            return;
                        }
                        if (z9) {
                            i7++;
                        } else {
                            objArr[i8] = objPoll;
                        }
                    } else if (bVar.f11190c && !z7 && (th = bVar.f11191d) != null) {
                        a();
                        rVar.onError(th);
                        return;
                    }
                    i8++;
                }
                if (i7 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        rVar.onNext(p5.b.e(this.f11183b.apply(objArr.clone()), "The zipper returned a null value"));
                        Arrays.fill(objArr, (Object) null);
                    } catch (Throwable th2) {
                        m5.b.b(th2);
                        a();
                        rVar.onError(th2);
                        return;
                    }
                }
            }
        }

        public void f(i5.p[] pVarArr, int i7) {
            b[] bVarArr = this.f11184c;
            int length = bVarArr.length;
            for (int i8 = 0; i8 < length; i8++) {
                bVarArr[i8] = new b(this, i7);
            }
            lazySet(0);
            this.f11182a.onSubscribe(this);
            for (int i9 = 0; i9 < length && !this.f11187f; i9++) {
                pVarArr[i9].subscribe(bVarArr[i9]);
            }
        }
    }

    static final class b implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f11188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v5.c f11189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f11190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Throwable f11191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference f11192e = new AtomicReference();

        b(a aVar, int i7) {
            this.f11188a = aVar;
            this.f11189b = new v5.c(i7);
        }

        public void a() {
            o5.d.a(this.f11192e);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11190c = true;
            this.f11188a.e();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11191d = th;
            this.f11190c = true;
            this.f11188a.e();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11189b.offer(obj);
            this.f11188a.e();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this.f11192e, bVar);
        }
    }

    public d4(i5.p[] pVarArr, Iterable iterable, n5.n nVar, int i7, boolean z7) {
        this.f11177a = pVarArr;
        this.f11178b = iterable;
        this.f11179c = nVar;
        this.f11180d = i7;
        this.f11181e = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        int length;
        i5.p[] pVarArr = this.f11177a;
        if (pVarArr == null) {
            pVarArr = new i5.l[8];
            length = 0;
            for (i5.p pVar : this.f11178b) {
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
        if (length == 0) {
            o5.e.b(rVar);
        } else {
            new a(rVar, this.f11179c, length, this.f11181e).f(pVarArr, this.f11180d);
        }
    }
}
