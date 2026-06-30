package t5;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends a6.a implements l5.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final b f11464e = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference f11466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f11467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i5.p f11468d;

    interface b {
        h call();
    }

    static final class c implements n5.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f4 f11471a;

        c(f4 f4Var) {
            this.f11471a = f4Var;
        }

        @Override // n5.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(l5.b bVar) {
            this.f11471a.a(bVar);
        }
    }

    static final class d extends AtomicInteger implements l5.b {
        private static final long serialVersionUID = 2728361546769921047L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j f11472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.r f11473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f11474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f11475d;

        d(j jVar, i5.r rVar) {
            this.f11472a = jVar;
            this.f11473b = rVar;
        }

        Object a() {
            return this.f11474c;
        }

        public boolean b() {
            return this.f11475d;
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11475d) {
                return;
            }
            this.f11475d = true;
            this.f11472a.c(this);
        }
    }

    static final class e extends i5.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Callable f11476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n5.n f11477b;

        e(Callable callable, n5.n nVar) {
            this.f11476a = callable;
            this.f11477b = nVar;
        }

        @Override // i5.l
        protected void subscribeActual(i5.r rVar) {
            try {
                a6.a aVar = (a6.a) this.f11476a.call();
                i5.p pVar = (i5.p) this.f11477b.apply(aVar);
                f4 f4Var = new f4(rVar);
                pVar.subscribe(f4Var);
                aVar.d(new c(f4Var));
            } catch (Throwable th) {
                m5.b.b(th);
                o5.e.c(th, rVar);
            }
        }
    }

    static final class f extends AtomicReference {
        private static final long serialVersionUID = 245354315435971818L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f11478a;

        f(Object obj) {
            this.f11478a = obj;
        }
    }

    static final class g extends a6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a6.a f11479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i5.l f11480b;

        g(a6.a aVar, i5.l lVar) {
            this.f11479a = aVar;
            this.f11480b = lVar;
        }

        @Override // a6.a
        public void d(n5.f fVar) {
            this.f11479a.d(fVar);
        }

        @Override // i5.l
        protected void subscribeActual(i5.r rVar) {
            this.f11480b.subscribe(rVar);
        }
    }

    interface h {
        void a(d dVar);

        void complete();

        void error(Throwable th);

        void next(Object obj);
    }

    static final class i implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11481a;

        i(int i7) {
            this.f11481a = i7;
        }

        @Override // t5.k2.b
        public h call() {
            return new n(this.f11481a);
        }
    }

    static final class j extends AtomicReference implements i5.r, l5.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final d[] f11482e = new d[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final d[] f11483f = new d[0];
        private static final long serialVersionUID = -533785617179540163L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f11484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f11485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference f11486c = new AtomicReference(f11482e);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f11487d = new AtomicBoolean();

        j(h hVar) {
            this.f11484a = hVar;
        }

        boolean a(d dVar) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = (d[]) this.f11486c.get();
                if (dVarArr == f11483f) {
                    return false;
                }
                int length = dVarArr.length;
                dVarArr2 = new d[length + 1];
                System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                dVarArr2[length] = dVar;
            } while (!o5.c.a(this.f11486c, dVarArr, dVarArr2));
            return true;
        }

        public boolean b() {
            return this.f11486c.get() == f11483f;
        }

        void c(d dVar) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = (d[]) this.f11486c.get();
                int length = dVarArr.length;
                if (length == 0) {
                    return;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        i7 = -1;
                        break;
                    } else if (dVarArr[i7].equals(dVar)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 < 0) {
                    return;
                }
                if (length == 1) {
                    dVarArr2 = f11482e;
                } else {
                    d[] dVarArr3 = new d[length - 1];
                    System.arraycopy(dVarArr, 0, dVarArr3, 0, i7);
                    System.arraycopy(dVarArr, i7 + 1, dVarArr3, i7, (length - i7) - 1);
                    dVarArr2 = dVarArr3;
                }
            } while (!o5.c.a(this.f11486c, dVarArr, dVarArr2));
        }

        void d() {
            for (d dVar : (d[]) this.f11486c.get()) {
                this.f11484a.a(dVar);
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f11486c.set(f11483f);
            o5.d.a(this);
        }

        void e() {
            for (d dVar : (d[]) this.f11486c.getAndSet(f11483f)) {
                this.f11484a.a(dVar);
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11485b) {
                return;
            }
            this.f11485b = true;
            this.f11484a.complete();
            e();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11485b) {
                c6.a.s(th);
                return;
            }
            this.f11485b = true;
            this.f11484a.error(th);
            e();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11485b) {
                return;
            }
            this.f11484a.next(obj);
            d();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.f(this, bVar)) {
                d();
            }
        }
    }

    static final class k implements i5.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference f11488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f11489b;

        k(AtomicReference atomicReference, b bVar) {
            this.f11488a = atomicReference;
            this.f11489b = bVar;
        }

        @Override // i5.p
        public void subscribe(i5.r rVar) {
            j jVar;
            while (true) {
                jVar = (j) this.f11488a.get();
                if (jVar != null) {
                    break;
                }
                j jVar2 = new j(this.f11489b.call());
                if (o5.c.a(this.f11488a, null, jVar2)) {
                    jVar = jVar2;
                    break;
                }
            }
            d dVar = new d(jVar, rVar);
            rVar.onSubscribe(dVar);
            jVar.a(dVar);
            if (dVar.b()) {
                jVar.c(dVar);
            } else {
                jVar.f11484a.a(dVar);
            }
        }
    }

    static final class l implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f11491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TimeUnit f11492c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i5.s f11493d;

        l(int i7, long j7, TimeUnit timeUnit, i5.s sVar) {
            this.f11490a = i7;
            this.f11491b = j7;
            this.f11492c = timeUnit;
            this.f11493d = sVar;
        }

        @Override // t5.k2.b
        public h call() {
            return new m(this.f11490a, this.f11491b, this.f11492c, this.f11493d);
        }
    }

    static final class m extends a {
        private static final long serialVersionUID = 3457957419649567404L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5.s f11494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f11495d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final TimeUnit f11496e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f11497f;

        m(int i7, long j7, TimeUnit timeUnit, i5.s sVar) {
            this.f11494c = sVar;
            this.f11497f = i7;
            this.f11495d = j7;
            this.f11496e = timeUnit;
        }

        @Override // t5.k2.a
        Object c(Object obj) {
            return new d6.b(obj, this.f11494c.b(this.f11496e), this.f11496e);
        }

        @Override // t5.k2.a
        f d() {
            f fVar;
            long jB = this.f11494c.b(this.f11496e) - this.f11495d;
            f fVar2 = (f) get();
            Object obj = fVar2.get();
            while (true) {
                f fVar3 = (f) obj;
                fVar = fVar2;
                fVar2 = fVar3;
                if (fVar2 == null) {
                    break;
                }
                d6.b bVar = (d6.b) fVar2.f11478a;
                if (z5.n.i(bVar.b()) || z5.n.k(bVar.b()) || bVar.a() > jB) {
                    break;
                }
                obj = fVar2.get();
            }
            return fVar;
        }

        @Override // t5.k2.a
        Object e(Object obj) {
            return ((d6.b) obj).b();
        }

        @Override // t5.k2.a
        void h() {
            f fVar;
            long jB = this.f11494c.b(this.f11496e) - this.f11495d;
            f fVar2 = (f) get();
            f fVar3 = (f) fVar2.get();
            int i7 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 != null) {
                    int i8 = this.f11470b;
                    if (i8 <= this.f11497f) {
                        if (((d6.b) fVar2.f11478a).a() > jB) {
                            break;
                        }
                        i7++;
                        this.f11470b--;
                        fVar3 = (f) fVar2.get();
                    } else {
                        i7++;
                        this.f11470b = i8 - 1;
                        fVar3 = (f) fVar2.get();
                    }
                } else {
                    break;
                }
            }
            if (i7 != 0) {
                g(fVar);
            }
        }

        @Override // t5.k2.a
        void i() {
            f fVar;
            long jB = this.f11494c.b(this.f11496e) - this.f11495d;
            f fVar2 = (f) get();
            f fVar3 = (f) fVar2.get();
            int i7 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null || this.f11470b <= 1 || ((d6.b) fVar2.f11478a).a() > jB) {
                    break;
                }
                i7++;
                this.f11470b--;
                fVar3 = (f) fVar2.get();
            }
            if (i7 != 0) {
                g(fVar);
            }
        }
    }

    static final class n extends a {
        private static final long serialVersionUID = -5898283885385201806L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11498c;

        n(int i7) {
            this.f11498c = i7;
        }

        @Override // t5.k2.a
        void h() {
            if (this.f11470b > this.f11498c) {
                f();
            }
        }
    }

    static final class o implements b {
        o() {
        }

        @Override // t5.k2.b
        public h call() {
            return new p(16);
        }
    }

    static final class p extends ArrayList implements h {
        private static final long serialVersionUID = 7063189396499112664L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile int f11499a;

        p(int i7) {
            super(i7);
        }

        @Override // t5.k2.h
        public void a(d dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            i5.r rVar = dVar.f11473b;
            int iAddAndGet = 1;
            while (!dVar.b()) {
                int i7 = this.f11499a;
                Integer num = (Integer) dVar.a();
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i7) {
                    if (z5.n.a(get(iIntValue), rVar) || dVar.b()) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                dVar.f11474c = Integer.valueOf(iIntValue);
                iAddAndGet = dVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // t5.k2.h
        public void complete() {
            add(z5.n.c());
            this.f11499a++;
        }

        @Override // t5.k2.h
        public void error(Throwable th) {
            add(z5.n.e(th));
            this.f11499a++;
        }

        @Override // t5.k2.h
        public void next(Object obj) {
            add(z5.n.l(obj));
            this.f11499a++;
        }
    }

    private k2(i5.p pVar, i5.p pVar2, AtomicReference atomicReference, b bVar) {
        this.f11468d = pVar;
        this.f11465a = pVar2;
        this.f11466b = atomicReference;
        this.f11467c = bVar;
    }

    public static a6.a f(i5.p pVar, int i7) {
        return i7 == Integer.MAX_VALUE ? j(pVar) : i(pVar, new i(i7));
    }

    public static a6.a g(i5.p pVar, long j7, TimeUnit timeUnit, i5.s sVar) {
        return h(pVar, j7, timeUnit, sVar, Integer.MAX_VALUE);
    }

    public static a6.a h(i5.p pVar, long j7, TimeUnit timeUnit, i5.s sVar, int i7) {
        return i(pVar, new l(i7, j7, timeUnit, sVar));
    }

    static a6.a i(i5.p pVar, b bVar) {
        AtomicReference atomicReference = new AtomicReference();
        return c6.a.k(new k2(new k(atomicReference, bVar), pVar, atomicReference, bVar));
    }

    public static a6.a j(i5.p pVar) {
        return i(pVar, f11464e);
    }

    public static i5.l k(Callable callable, n5.n nVar) {
        return c6.a.o(new e(callable, nVar));
    }

    public static a6.a l(a6.a aVar, i5.s sVar) {
        return c6.a.k(new g(aVar, aVar.observeOn(sVar)));
    }

    @Override // a6.a
    public void d(n5.f fVar) {
        j jVar;
        while (true) {
            jVar = (j) this.f11466b.get();
            if (jVar != null && !jVar.b()) {
                break;
            }
            j jVar2 = new j(this.f11467c.call());
            if (o5.c.a(this.f11466b, jVar, jVar2)) {
                jVar = jVar2;
                break;
            }
        }
        boolean z7 = !jVar.f11487d.get() && jVar.f11487d.compareAndSet(false, true);
        try {
            fVar.accept(jVar);
            if (z7) {
                this.f11465a.subscribe(jVar);
            }
        } catch (Throwable th) {
            if (z7) {
                jVar.f11487d.compareAndSet(true, false);
            }
            m5.b.b(th);
            throw z5.j.c(th);
        }
    }

    @Override // l5.b
    public void dispose() {
        this.f11466b.lazySet(null);
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f11468d.subscribe(rVar);
    }

    static abstract class a extends AtomicReference implements h {
        private static final long serialVersionUID = 2346567790059478686L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f f11469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11470b;

        a() {
            f fVar = new f(null);
            this.f11469a = fVar;
            set(fVar);
        }

        @Override // t5.k2.h
        public final void a(d dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                f fVarD = (f) dVar.a();
                if (fVarD == null) {
                    fVarD = d();
                    dVar.f11474c = fVarD;
                }
                while (!dVar.b()) {
                    f fVar = (f) fVarD.get();
                    if (fVar == null) {
                        dVar.f11474c = fVarD;
                        iAddAndGet = dVar.addAndGet(-iAddAndGet);
                    } else {
                        if (z5.n.a(e(fVar.f11478a), dVar.f11473b)) {
                            dVar.f11474c = null;
                            return;
                        }
                        fVarD = fVar;
                    }
                }
                return;
            } while (iAddAndGet != 0);
        }

        final void b(f fVar) {
            this.f11469a.set(fVar);
            this.f11469a = fVar;
            this.f11470b++;
        }

        @Override // t5.k2.h
        public final void complete() {
            b(new f(c(z5.n.c())));
            i();
        }

        f d() {
            return (f) get();
        }

        @Override // t5.k2.h
        public final void error(Throwable th) {
            b(new f(c(z5.n.e(th))));
            i();
        }

        final void f() {
            this.f11470b--;
            g((f) ((f) get()).get());
        }

        final void g(f fVar) {
            set(fVar);
        }

        abstract void h();

        @Override // t5.k2.h
        public final void next(Object obj) {
            b(new f(c(z5.n.l(obj))));
            h();
        }

        void i() {
        }

        Object c(Object obj) {
            return obj;
        }

        Object e(Object obj) {
            return obj;
        }
    }
}
