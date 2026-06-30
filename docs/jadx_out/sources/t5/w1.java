package t5;

import i5.s;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.s f12048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f12049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f12050d;

    static final class a extends r5.b implements i5.r, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s.c f12052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f12053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f12054d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        q5.f f12055e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f12056f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Throwable f12057g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f12058h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f12059i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12060j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f12061k;

        a(i5.r rVar, s.c cVar, boolean z7, int i7) {
            this.f12051a = rVar;
            this.f12052b = cVar;
            this.f12053c = z7;
            this.f12054d = i7;
        }

        @Override // q5.c
        public int a(int i7) {
            if ((i7 & 2) == 0) {
                return 0;
            }
            this.f12061k = true;
            return 2;
        }

        boolean b(boolean z7, boolean z8, i5.r rVar) {
            if (this.f12059i) {
                this.f12055e.clear();
                return true;
            }
            if (!z7) {
                return false;
            }
            Throwable th = this.f12057g;
            if (this.f12053c) {
                if (!z8) {
                    return false;
                }
                if (th != null) {
                    rVar.onError(th);
                } else {
                    rVar.onComplete();
                }
                this.f12052b.dispose();
                return true;
            }
            if (th != null) {
                this.f12055e.clear();
                rVar.onError(th);
                this.f12052b.dispose();
                return true;
            }
            if (!z8) {
                return false;
            }
            rVar.onComplete();
            this.f12052b.dispose();
            return true;
        }

        void c() {
            int iAddAndGet = 1;
            while (!this.f12059i) {
                boolean z7 = this.f12058h;
                Throwable th = this.f12057g;
                if (!this.f12053c && z7 && th != null) {
                    this.f12051a.onError(th);
                    this.f12052b.dispose();
                    return;
                }
                this.f12051a.onNext(null);
                if (z7) {
                    Throwable th2 = this.f12057g;
                    if (th2 != null) {
                        this.f12051a.onError(th2);
                    } else {
                        this.f12051a.onComplete();
                    }
                    this.f12052b.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // q5.f
        public void clear() {
            this.f12055e.clear();
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            if (r3 != 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void d() {
            /*
                r7 = this;
                q5.f r0 = r7.f12055e
                i5.r r1 = r7.f12051a
                r2 = 1
                r3 = r2
            L6:
                boolean r4 = r7.f12058h
                boolean r5 = r0.isEmpty()
                boolean r4 = r7.b(r4, r5, r1)
                if (r4 == 0) goto L13
                return
            L13:
                boolean r4 = r7.f12058h
                java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L33
                if (r5 != 0) goto L1d
                r6 = r2
                goto L1e
            L1d:
                r6 = 0
            L1e:
                boolean r4 = r7.b(r4, r6, r1)
                if (r4 == 0) goto L25
                return
            L25:
                if (r6 == 0) goto L2f
                int r3 = -r3
                int r3 = r7.addAndGet(r3)
                if (r3 != 0) goto L6
                return
            L2f:
                r1.onNext(r5)
                goto L13
            L33:
                r2 = move-exception
                m5.b.b(r2)
                l5.b r3 = r7.f12056f
                r3.dispose()
                r0.clear()
                r1.onError(r2)
                i5.s$c r0 = r7.f12052b
                r0.dispose()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t5.w1.a.d():void");
        }

        @Override // l5.b
        public void dispose() {
            if (this.f12059i) {
                return;
            }
            this.f12059i = true;
            this.f12056f.dispose();
            this.f12052b.dispose();
            if (getAndIncrement() == 0) {
                this.f12055e.clear();
            }
        }

        void e() {
            if (getAndIncrement() == 0) {
                this.f12052b.b(this);
            }
        }

        @Override // q5.f
        public boolean isEmpty() {
            return this.f12055e.isEmpty();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f12058h) {
                return;
            }
            this.f12058h = true;
            e();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f12058h) {
                c6.a.s(th);
                return;
            }
            this.f12057g = th;
            this.f12058h = true;
            e();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12058h) {
                return;
            }
            if (this.f12060j != 2) {
                this.f12055e.offer(obj);
            }
            e();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12056f, bVar)) {
                this.f12056f = bVar;
                if (bVar instanceof q5.b) {
                    q5.b bVar2 = (q5.b) bVar;
                    int iA = bVar2.a(7);
                    if (iA == 1) {
                        this.f12060j = iA;
                        this.f12055e = bVar2;
                        this.f12058h = true;
                        this.f12051a.onSubscribe(this);
                        e();
                        return;
                    }
                    if (iA == 2) {
                        this.f12060j = iA;
                        this.f12055e = bVar2;
                        this.f12051a.onSubscribe(this);
                        return;
                    }
                }
                this.f12055e = new v5.c(this.f12054d);
                this.f12051a.onSubscribe(this);
            }
        }

        @Override // q5.f
        public Object poll() {
            return this.f12055e.poll();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12061k) {
                c();
            } else {
                d();
            }
        }
    }

    public w1(i5.p pVar, i5.s sVar, boolean z7, int i7) {
        super(pVar);
        this.f12048b = sVar;
        this.f12049c = z7;
        this.f12050d = i7;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        i5.s sVar = this.f12048b;
        if (sVar instanceof w5.m) {
            this.f10983a.subscribe(rVar);
        } else {
            this.f10983a.subscribe(new a(rVar, sVar.a(), this.f12049c, this.f12050d));
        }
    }
}
