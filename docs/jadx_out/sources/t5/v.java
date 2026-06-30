package t5;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class v extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final z5.i f11994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f11995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f11996e;

    static final class a extends AtomicInteger implements i5.r, l5.b, r5.o {
        private static final long serialVersionUID = 8080567949447303262L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11999c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f12000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final z5.i f12001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final z5.c f12002f = new z5.c();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final ArrayDeque f12003g = new ArrayDeque();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        q5.f f12004h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        l5.b f12005i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f12006j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f12007k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile boolean f12008l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        r5.n f12009m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f12010n;

        a(i5.r rVar, n5.n nVar, int i7, int i8, z5.i iVar) {
            this.f11997a = rVar;
            this.f11998b = nVar;
            this.f11999c = i7;
            this.f12000d = i8;
            this.f12001e = iVar;
        }

        @Override // r5.o
        public void a(r5.n nVar, Object obj) {
            nVar.b().offer(obj);
            c();
        }

        @Override // r5.o
        public void b(r5.n nVar) {
            nVar.c();
            c();
        }

        @Override // r5.o
        public void c() {
            Object objPoll;
            boolean z7;
            if (getAndIncrement() != 0) {
                return;
            }
            q5.f fVar = this.f12004h;
            ArrayDeque arrayDeque = this.f12003g;
            i5.r rVar = this.f11997a;
            z5.i iVar = this.f12001e;
            int iAddAndGet = 1;
            while (true) {
                int i7 = this.f12010n;
                while (i7 != this.f11999c) {
                    if (this.f12008l) {
                        fVar.clear();
                        e();
                        return;
                    }
                    if (iVar == z5.i.IMMEDIATE && ((Throwable) this.f12002f.get()) != null) {
                        fVar.clear();
                        e();
                        rVar.onError(this.f12002f.b());
                        return;
                    }
                    try {
                        Object objPoll2 = fVar.poll();
                        if (objPoll2 == null) {
                            break;
                        }
                        i5.p pVar = (i5.p) p5.b.e(this.f11998b.apply(objPoll2), "The mapper returned a null ObservableSource");
                        r5.n nVar = new r5.n(this, this.f12000d);
                        arrayDeque.offer(nVar);
                        pVar.subscribe(nVar);
                        i7++;
                    } catch (Throwable th) {
                        m5.b.b(th);
                        this.f12005i.dispose();
                        fVar.clear();
                        e();
                        this.f12002f.a(th);
                        rVar.onError(this.f12002f.b());
                        return;
                    }
                }
                this.f12010n = i7;
                if (this.f12008l) {
                    fVar.clear();
                    e();
                    return;
                }
                if (iVar == z5.i.IMMEDIATE && ((Throwable) this.f12002f.get()) != null) {
                    fVar.clear();
                    e();
                    rVar.onError(this.f12002f.b());
                    return;
                }
                r5.n nVar2 = this.f12009m;
                if (nVar2 == null) {
                    if (iVar == z5.i.BOUNDARY && ((Throwable) this.f12002f.get()) != null) {
                        fVar.clear();
                        e();
                        rVar.onError(this.f12002f.b());
                        return;
                    }
                    boolean z8 = this.f12006j;
                    r5.n nVar3 = (r5.n) arrayDeque.poll();
                    boolean z9 = nVar3 == null;
                    if (z8 && z9) {
                        if (((Throwable) this.f12002f.get()) == null) {
                            rVar.onComplete();
                            return;
                        }
                        fVar.clear();
                        e();
                        rVar.onError(this.f12002f.b());
                        return;
                    }
                    if (!z9) {
                        this.f12009m = nVar3;
                    }
                    nVar2 = nVar3;
                }
                if (nVar2 != null) {
                    q5.f fVarB = nVar2.b();
                    while (!this.f12008l) {
                        boolean zA = nVar2.a();
                        if (iVar == z5.i.IMMEDIATE && ((Throwable) this.f12002f.get()) != null) {
                            fVar.clear();
                            e();
                            rVar.onError(this.f12002f.b());
                            return;
                        }
                        try {
                            objPoll = fVarB.poll();
                            z7 = objPoll == null;
                        } catch (Throwable th2) {
                            m5.b.b(th2);
                            this.f12002f.a(th2);
                            this.f12009m = null;
                            this.f12010n--;
                        }
                        if (zA && z7) {
                            this.f12009m = null;
                            this.f12010n--;
                        } else if (!z7) {
                            rVar.onNext(objPoll);
                        }
                    }
                    fVar.clear();
                    e();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // r5.o
        public void d(r5.n nVar, Throwable th) {
            if (!this.f12002f.a(th)) {
                c6.a.s(th);
                return;
            }
            if (this.f12001e == z5.i.IMMEDIATE) {
                this.f12005i.dispose();
            }
            nVar.c();
            c();
        }

        @Override // l5.b
        public void dispose() {
            this.f12008l = true;
            if (getAndIncrement() == 0) {
                this.f12004h.clear();
                e();
            }
        }

        void e() {
            r5.n nVar = this.f12009m;
            if (nVar != null) {
                nVar.dispose();
            }
            while (true) {
                r5.n nVar2 = (r5.n) this.f12003g.poll();
                if (nVar2 == null) {
                    return;
                } else {
                    nVar2.dispose();
                }
            }
        }

        @Override // i5.r
        public void onComplete() {
            this.f12006j = true;
            c();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (!this.f12002f.a(th)) {
                c6.a.s(th);
            } else {
                this.f12006j = true;
                c();
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12007k == 0) {
                this.f12004h.offer(obj);
            }
            c();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12005i, bVar)) {
                this.f12005i = bVar;
                if (bVar instanceof q5.b) {
                    q5.b bVar2 = (q5.b) bVar;
                    int iA = bVar2.a(3);
                    if (iA == 1) {
                        this.f12007k = iA;
                        this.f12004h = bVar2;
                        this.f12006j = true;
                        this.f11997a.onSubscribe(this);
                        c();
                        return;
                    }
                    if (iA == 2) {
                        this.f12007k = iA;
                        this.f12004h = bVar2;
                        this.f11997a.onSubscribe(this);
                        return;
                    }
                }
                this.f12004h = z5.r.b(this.f12000d);
                this.f11997a.onSubscribe(this);
            }
        }
    }

    public v(i5.p pVar, n5.n nVar, z5.i iVar, int i7, int i8) {
        super(pVar);
        this.f11993b = nVar;
        this.f11994c = iVar;
        this.f11995d = i7;
        this.f11996e = i8;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11993b, this.f11995d, this.f11996e, this.f11994c));
    }
}
