package t5;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class z3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable f12182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f12183c;

    static final class a extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b f12184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12185c;

        a(b bVar) {
            this.f12184b = bVar;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f12185c) {
                return;
            }
            this.f12185c = true;
            this.f12184b.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f12185c) {
                c6.a.s(th);
            } else {
                this.f12185c = true;
                this.f12184b.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12185c) {
                return;
            }
            this.f12185c = true;
            dispose();
            this.f12184b.j();
        }
    }

    static final class b extends r5.q implements l5.b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final Object f12186m = new Object();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Callable f12187g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final int f12188h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        l5.b f12189i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicReference f12190j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        e6.d f12191k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final AtomicLong f12192l;

        b(i5.r rVar, Callable callable, int i7) {
            super(rVar, new v5.a());
            this.f12190j = new AtomicReference();
            AtomicLong atomicLong = new AtomicLong();
            this.f12192l = atomicLong;
            this.f12187g = callable;
            this.f12188h = i7;
            atomicLong.lazySet(1L);
        }

        @Override // l5.b
        public void dispose() {
            this.f10419d = true;
        }

        void i() {
            v5.a aVar = (v5.a) this.f10418c;
            i5.r rVar = this.f10417b;
            e6.d dVar = this.f12191k;
            int iA = 1;
            while (true) {
                boolean z7 = this.f10420e;
                Object objPoll = aVar.poll();
                boolean z8 = objPoll == null;
                if (z7 && z8) {
                    o5.d.a(this.f12190j);
                    Throwable th = this.f10421f;
                    if (th != null) {
                        dVar.onError(th);
                        return;
                    } else {
                        dVar.onComplete();
                        return;
                    }
                }
                if (z8) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (objPoll == f12186m) {
                    dVar.onComplete();
                    if (this.f12192l.decrementAndGet() == 0) {
                        o5.d.a(this.f12190j);
                        return;
                    }
                    if (this.f10419d) {
                        continue;
                    } else {
                        try {
                            i5.p pVar = (i5.p) p5.b.e(this.f12187g.call(), "The ObservableSource supplied is null");
                            e6.d dVarF = e6.d.f(this.f12188h);
                            this.f12192l.getAndIncrement();
                            this.f12191k = dVarF;
                            rVar.onNext(dVarF);
                            a aVar2 = new a(this);
                            AtomicReference atomicReference = this.f12190j;
                            if (o5.c.a(atomicReference, atomicReference.get(), aVar2)) {
                                pVar.subscribe(aVar2);
                            }
                            dVar = dVarF;
                        } catch (Throwable th2) {
                            m5.b.b(th2);
                            o5.d.a(this.f12190j);
                            rVar.onError(th2);
                            return;
                        }
                    }
                } else {
                    dVar.onNext(z5.n.h(objPoll));
                }
            }
        }

        void j() {
            this.f10418c.offer(f12186m);
            if (e()) {
                i();
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f10420e) {
                return;
            }
            this.f10420e = true;
            if (e()) {
                i();
            }
            if (this.f12192l.decrementAndGet() == 0) {
                o5.d.a(this.f12190j);
            }
            this.f10417b.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f10420e) {
                c6.a.s(th);
                return;
            }
            this.f10421f = th;
            this.f10420e = true;
            if (e()) {
                i();
            }
            if (this.f12192l.decrementAndGet() == 0) {
                o5.d.a(this.f12190j);
            }
            this.f10417b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (f()) {
                this.f12191k.onNext(obj);
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f10418c.offer(z5.n.l(obj));
                if (!e()) {
                    return;
                }
            }
            i();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12189i, bVar)) {
                this.f12189i = bVar;
                i5.r rVar = this.f10417b;
                rVar.onSubscribe(this);
                if (this.f10419d) {
                    return;
                }
                try {
                    i5.p pVar = (i5.p) p5.b.e(this.f12187g.call(), "The first window ObservableSource supplied is null");
                    e6.d dVarF = e6.d.f(this.f12188h);
                    this.f12191k = dVarF;
                    rVar.onNext(dVarF);
                    a aVar = new a(this);
                    if (o5.c.a(this.f12190j, null, aVar)) {
                        this.f12192l.getAndIncrement();
                        pVar.subscribe(aVar);
                    }
                } catch (Throwable th) {
                    m5.b.b(th);
                    bVar.dispose();
                    rVar.onError(th);
                }
            }
        }
    }

    public z3(i5.p pVar, Callable callable, int i7) {
        super(pVar);
        this.f12182b = callable;
        this.f12183c = i7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new b(new b6.e(rVar), this.f12182b, this.f12183c));
    }
}
