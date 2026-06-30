package t5;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class x3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f12110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f12111c;

    static final class a extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b f12112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12113c;

        a(b bVar) {
            this.f12112b = bVar;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f12113c) {
                return;
            }
            this.f12113c = true;
            this.f12112b.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f12113c) {
                c6.a.s(th);
            } else {
                this.f12113c = true;
                this.f12112b.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12113c) {
                return;
            }
            this.f12112b.j();
        }
    }

    static final class b extends r5.q implements l5.b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final Object f12114m = new Object();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final i5.p f12115g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final int f12116h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        l5.b f12117i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicReference f12118j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        e6.d f12119k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final AtomicLong f12120l;

        b(i5.r rVar, i5.p pVar, int i7) {
            super(rVar, new v5.a());
            this.f12118j = new AtomicReference();
            AtomicLong atomicLong = new AtomicLong();
            this.f12120l = atomicLong;
            this.f12115g = pVar;
            this.f12116h = i7;
            atomicLong.lazySet(1L);
        }

        @Override // l5.b
        public void dispose() {
            this.f10419d = true;
        }

        void i() {
            v5.a aVar = (v5.a) this.f10418c;
            i5.r rVar = this.f10417b;
            e6.d dVarF = this.f12119k;
            int iA = 1;
            while (true) {
                boolean z7 = this.f10420e;
                Object objPoll = aVar.poll();
                boolean z8 = objPoll == null;
                if (z7 && z8) {
                    o5.d.a(this.f12118j);
                    Throwable th = this.f10421f;
                    if (th != null) {
                        dVarF.onError(th);
                        return;
                    } else {
                        dVarF.onComplete();
                        return;
                    }
                }
                if (z8) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (objPoll == f12114m) {
                    dVarF.onComplete();
                    if (this.f12120l.decrementAndGet() == 0) {
                        o5.d.a(this.f12118j);
                        return;
                    } else if (!this.f10419d) {
                        dVarF = e6.d.f(this.f12116h);
                        this.f12120l.getAndIncrement();
                        this.f12119k = dVarF;
                        rVar.onNext(dVarF);
                    }
                } else {
                    dVarF.onNext(z5.n.h(objPoll));
                }
            }
        }

        void j() {
            this.f10418c.offer(f12114m);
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
            if (this.f12120l.decrementAndGet() == 0) {
                o5.d.a(this.f12118j);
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
            if (this.f12120l.decrementAndGet() == 0) {
                o5.d.a(this.f12118j);
            }
            this.f10417b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (f()) {
                this.f12119k.onNext(obj);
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
            if (o5.d.h(this.f12117i, bVar)) {
                this.f12117i = bVar;
                i5.r rVar = this.f10417b;
                rVar.onSubscribe(this);
                if (this.f10419d) {
                    return;
                }
                e6.d dVarF = e6.d.f(this.f12116h);
                this.f12119k = dVarF;
                rVar.onNext(dVarF);
                a aVar = new a(this);
                if (o5.c.a(this.f12118j, null, aVar)) {
                    this.f12120l.getAndIncrement();
                    this.f12115g.subscribe(aVar);
                }
            }
        }
    }

    public x3(i5.p pVar, i5.p pVar2, int i7) {
        super(pVar);
        this.f12110b = pVar2;
        this.f12111c = i7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new b(new b6.e(rVar), this.f12110b, this.f12111c));
    }
}
