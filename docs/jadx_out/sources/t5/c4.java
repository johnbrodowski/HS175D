package t5;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class c4 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p[] f11138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Iterable f11139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final n5.n f11140d;

    final class a implements n5.n {
        a() {
        }

        @Override // n5.n
        public Object apply(Object obj) {
            return c4.this.f11140d.apply(new Object[]{obj});
        }
    }

    static final class b extends AtomicInteger implements i5.r, l5.b {
        private static final long serialVersionUID = 1577321883966341961L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c[] f11144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceArray f11145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference f11146e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final z5.c f11147f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f11148g;

        b(i5.r rVar, n5.n nVar, int i7) {
            this.f11142a = rVar;
            this.f11143b = nVar;
            c[] cVarArr = new c[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                cVarArr[i8] = new c(this, i8);
            }
            this.f11144c = cVarArr;
            this.f11145d = new AtomicReferenceArray(i7);
            this.f11146e = new AtomicReference();
            this.f11147f = new z5.c();
        }

        void a(int i7) {
            c[] cVarArr = this.f11144c;
            for (int i8 = 0; i8 < cVarArr.length; i8++) {
                if (i8 != i7) {
                    cVarArr[i8].a();
                }
            }
        }

        void b(int i7, boolean z7) {
            if (z7) {
                return;
            }
            this.f11148g = true;
            a(i7);
            z5.k.b(this.f11142a, this, this.f11147f);
        }

        void c(int i7, Throwable th) {
            this.f11148g = true;
            o5.d.a(this.f11146e);
            a(i7);
            z5.k.d(this.f11142a, th, this, this.f11147f);
        }

        void d(int i7, Object obj) {
            this.f11145d.set(i7, obj);
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this.f11146e);
            for (c cVar : this.f11144c) {
                cVar.a();
            }
        }

        void e(i5.p[] pVarArr, int i7) {
            c[] cVarArr = this.f11144c;
            AtomicReference atomicReference = this.f11146e;
            for (int i8 = 0; i8 < i7 && !o5.d.b((l5.b) atomicReference.get()) && !this.f11148g; i8++) {
                pVarArr[i8].subscribe(cVarArr[i8]);
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11148g) {
                return;
            }
            this.f11148g = true;
            a(-1);
            z5.k.b(this.f11142a, this, this.f11147f);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11148g) {
                c6.a.s(th);
                return;
            }
            this.f11148g = true;
            a(-1);
            z5.k.d(this.f11142a, th, this, this.f11147f);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11148g) {
                return;
            }
            AtomicReferenceArray atomicReferenceArray = this.f11145d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i7 = 0;
            objArr[0] = obj;
            while (i7 < length) {
                Object obj2 = atomicReferenceArray.get(i7);
                if (obj2 == null) {
                    return;
                }
                i7++;
                objArr[i7] = obj2;
            }
            try {
                z5.k.f(this.f11142a, p5.b.e(this.f11143b.apply(objArr), "combiner returned a null value"), this, this.f11147f);
            } catch (Throwable th) {
                m5.b.b(th);
                dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this.f11146e, bVar);
        }
    }

    static final class c extends AtomicReference implements i5.r {
        private static final long serialVersionUID = 3256684027868224024L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f11149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11151c;

        c(b bVar, int i7) {
            this.f11149a = bVar;
            this.f11150b = i7;
        }

        public void a() {
            o5.d.a(this);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11149a.b(this.f11150b, this.f11151c);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11149a.c(this.f11150b, th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (!this.f11151c) {
                this.f11151c = true;
            }
            this.f11149a.d(this.f11150b, obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this, bVar);
        }
    }

    public c4(i5.p pVar, i5.p[] pVarArr, n5.n nVar) {
        super(pVar);
        this.f11138b = pVarArr;
        this.f11139c = null;
        this.f11140d = nVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        int length;
        i5.p[] pVarArr = this.f11138b;
        if (pVarArr == null) {
            pVarArr = new i5.p[8];
            try {
                length = 0;
                for (i5.p pVar : this.f11139c) {
                    if (length == pVarArr.length) {
                        pVarArr = (i5.p[]) Arrays.copyOf(pVarArr, (length >> 1) + length);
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
            new s1(this.f10983a, new a()).subscribeActual(rVar);
            return;
        }
        b bVar = new b(rVar, this.f11140d, length);
        rVar.onSubscribe(bVar);
        bVar.e(pVarArr, length);
        this.f10983a.subscribe(bVar);
    }

    public c4(i5.p pVar, Iterable iterable, n5.n nVar) {
        super(pVar);
        this.f11138b = null;
        this.f11139c = iterable;
        this.f11140d = nVar;
    }
}
