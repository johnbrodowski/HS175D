package t5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class y3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f12137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.n f12138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f12139d;

    static final class a extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f12140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e6.d f12141c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12142d;

        a(c cVar, e6.d dVar) {
            this.f12140b = cVar;
            this.f12141c = dVar;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f12142d) {
                return;
            }
            this.f12142d = true;
            this.f12140b.i(this);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f12142d) {
                c6.a.s(th);
            } else {
                this.f12142d = true;
                this.f12140b.l(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12142d) {
                return;
            }
            this.f12142d = true;
            dispose();
            this.f12140b.i(this);
        }
    }

    static final class b extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f12143b;

        b(c cVar) {
            this.f12143b = cVar;
        }

        @Override // i5.r
        public void onComplete() {
            this.f12143b.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f12143b.l(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f12143b.m(obj);
        }
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e6.d f12152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f12153b;

        d(e6.d dVar, Object obj) {
            this.f12152a = dVar;
            this.f12153b = obj;
        }
    }

    public y3(i5.p pVar, i5.p pVar2, n5.n nVar, int i7) {
        super(pVar);
        this.f12137b = pVar2;
        this.f12138c = nVar;
        this.f12139d = i7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new c(new b6.e(rVar), this.f12137b, this.f12138c, this.f12139d));
    }

    static final class c extends r5.q implements l5.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final i5.p f12144g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final n5.n f12145h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final int f12146i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final l5.a f12147j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        l5.b f12148k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final AtomicReference f12149l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final List f12150m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final AtomicLong f12151n;

        c(i5.r rVar, i5.p pVar, n5.n nVar, int i7) {
            super(rVar, new v5.a());
            this.f12149l = new AtomicReference();
            AtomicLong atomicLong = new AtomicLong();
            this.f12151n = atomicLong;
            this.f12144g = pVar;
            this.f12145h = nVar;
            this.f12146i = i7;
            this.f12147j = new l5.a();
            this.f12150m = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // l5.b
        public void dispose() {
            this.f10419d = true;
        }

        void i(a aVar) {
            this.f12147j.b(aVar);
            this.f10418c.offer(new d(aVar.f12141c, null));
            if (e()) {
                k();
            }
        }

        void j() {
            this.f12147j.dispose();
            o5.d.a(this.f12149l);
        }

        void k() {
            v5.a aVar = (v5.a) this.f10418c;
            i5.r rVar = this.f10417b;
            List list = this.f12150m;
            int iA = 1;
            while (true) {
                boolean z7 = this.f10420e;
                Object objPoll = aVar.poll();
                boolean z8 = objPoll == null;
                if (z7 && z8) {
                    j();
                    Throwable th = this.f10421f;
                    if (th != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((e6.d) it.next()).onError(th);
                        }
                    } else {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((e6.d) it2.next()).onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (z8) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (objPoll instanceof d) {
                    d dVar = (d) objPoll;
                    e6.d dVar2 = dVar.f12152a;
                    if (dVar2 != null) {
                        if (list.remove(dVar2)) {
                            dVar.f12152a.onComplete();
                            if (this.f12151n.decrementAndGet() == 0) {
                                j();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f10419d) {
                        e6.d dVarF = e6.d.f(this.f12146i);
                        list.add(dVarF);
                        rVar.onNext(dVarF);
                        try {
                            i5.p pVar = (i5.p) p5.b.e(this.f12145h.apply(dVar.f12153b), "The ObservableSource supplied is null");
                            a aVar2 = new a(this, dVarF);
                            if (this.f12147j.c(aVar2)) {
                                this.f12151n.getAndIncrement();
                                pVar.subscribe(aVar2);
                            }
                        } catch (Throwable th2) {
                            m5.b.b(th2);
                            this.f10419d = true;
                            rVar.onError(th2);
                        }
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((e6.d) it3.next()).onNext(z5.n.h(objPoll));
                    }
                }
            }
        }

        void l(Throwable th) {
            this.f12148k.dispose();
            this.f12147j.dispose();
            onError(th);
        }

        void m(Object obj) {
            this.f10418c.offer(new d(null, obj));
            if (e()) {
                k();
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f10420e) {
                return;
            }
            this.f10420e = true;
            if (e()) {
                k();
            }
            if (this.f12151n.decrementAndGet() == 0) {
                this.f12147j.dispose();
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
                k();
            }
            if (this.f12151n.decrementAndGet() == 0) {
                this.f12147j.dispose();
            }
            this.f10417b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (f()) {
                Iterator it = this.f12150m.iterator();
                while (it.hasNext()) {
                    ((e6.d) it.next()).onNext(obj);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f10418c.offer(z5.n.l(obj));
                if (!e()) {
                    return;
                }
            }
            k();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12148k, bVar)) {
                this.f12148k = bVar;
                this.f10417b.onSubscribe(this);
                if (this.f10419d) {
                    return;
                }
                b bVar2 = new b(this);
                if (o5.c.a(this.f12149l, null, bVar2)) {
                    this.f12151n.getAndIncrement();
                    this.f12144g.subscribe(bVar2);
                }
            }
        }

        @Override // r5.q, z5.o
        public void c(i5.r rVar, Object obj) {
        }
    }
}
