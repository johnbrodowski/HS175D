package t5;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p[] f11343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable f11344b;

    static final class a implements l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b[] f11346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f11347c = new AtomicInteger();

        a(i5.r rVar, int i7) {
            this.f11345a = rVar;
            this.f11346b = new b[i7];
        }

        public void a(i5.p[] pVarArr) {
            b[] bVarArr = this.f11346b;
            int length = bVarArr.length;
            int i7 = 0;
            while (i7 < length) {
                int i8 = i7 + 1;
                bVarArr[i7] = new b(this, i8, this.f11345a);
                i7 = i8;
            }
            this.f11347c.lazySet(0);
            this.f11345a.onSubscribe(this);
            for (int i9 = 0; i9 < length && this.f11347c.get() == 0; i9++) {
                pVarArr[i9].subscribe(bVarArr[i9]);
            }
        }

        public boolean b(int i7) {
            int i8 = this.f11347c.get();
            int i9 = 0;
            if (i8 != 0) {
                return i8 == i7;
            }
            if (!this.f11347c.compareAndSet(0, i7)) {
                return false;
            }
            b[] bVarArr = this.f11346b;
            int length = bVarArr.length;
            while (i9 < length) {
                int i10 = i9 + 1;
                if (i10 != i7) {
                    bVarArr[i9].a();
                }
                i9 = i10;
            }
            return true;
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11347c.get() != -1) {
                this.f11347c.lazySet(-1);
                for (b bVar : this.f11346b) {
                    bVar.a();
                }
            }
        }
    }

    static final class b extends AtomicReference implements i5.r {
        private static final long serialVersionUID = -1185974347409665484L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f11348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5.r f11350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11351d;

        b(a aVar, int i7, i5.r rVar) {
            this.f11348a = aVar;
            this.f11349b = i7;
            this.f11350c = rVar;
        }

        public void a() {
            o5.d.a(this);
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11351d) {
                this.f11350c.onComplete();
            } else if (this.f11348a.b(this.f11349b)) {
                this.f11351d = true;
                this.f11350c.onComplete();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11351d) {
                this.f11350c.onError(th);
            } else if (!this.f11348a.b(this.f11349b)) {
                c6.a.s(th);
            } else {
                this.f11351d = true;
                this.f11350c.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11351d) {
                this.f11350c.onNext(obj);
            } else if (!this.f11348a.b(this.f11349b)) {
                ((l5.b) get()).dispose();
            } else {
                this.f11351d = true;
                this.f11350c.onNext(obj);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this, bVar);
        }
    }

    public h(i5.p[] pVarArr, Iterable iterable) {
        this.f11343a = pVarArr;
        this.f11344b = iterable;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        int length;
        i5.p[] pVarArr = this.f11343a;
        if (pVarArr == null) {
            pVarArr = new i5.l[8];
            try {
                length = 0;
                for (i5.p pVar : this.f11344b) {
                    if (pVar == null) {
                        o5.e.c(new NullPointerException("One of the sources is null"), rVar);
                        return;
                    }
                    if (length == pVarArr.length) {
                        i5.p[] pVarArr2 = new i5.p[(length >> 2) + length];
                        System.arraycopy(pVarArr, 0, pVarArr2, 0, length);
                        pVarArr = pVarArr2;
                    }
                    int i7 = length + 1;
                    pVarArr[length] = pVar;
                    length = i7;
                }
            } catch (Throwable th) {
                m5.b.b(th);
                o5.e.c(th, rVar);
                return;
            }
        } else {
            length = pVarArr.length;
        }
        if (length == 0) {
            o5.e.b(rVar);
        } else if (length == 1) {
            pVarArr[0].subscribe(rVar);
        } else {
            new a(rVar, length).a(pVarArr);
        }
    }
}
