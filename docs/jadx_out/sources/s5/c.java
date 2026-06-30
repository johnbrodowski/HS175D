package s5;

import i5.g;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f10572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f10573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f10574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final n5.a f10575f;

    static final class a extends y5.a implements g {
        private static final long serialVersionUID = -2514538129242366402L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b7.b f10576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final q5.e f10577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f10578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final n5.a f10579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        b7.c f10580e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f10581f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f10582g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Throwable f10583h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicLong f10584i = new AtomicLong();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f10585j;

        a(b7.b bVar, int i7, boolean z7, boolean z8, n5.a aVar) {
            this.f10576a = bVar;
            this.f10579d = aVar;
            this.f10578c = z8;
            this.f10577b = z7 ? new v5.c(i7) : new v5.b(i7);
        }

        @Override // b7.b
        public void b(b7.c cVar) {
            if (y5.b.g(this.f10580e, cVar)) {
                this.f10580e = cVar;
                this.f10576a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        boolean c(boolean z7, boolean z8, b7.b bVar) {
            if (this.f10581f) {
                this.f10577b.clear();
                return true;
            }
            if (!z7) {
                return false;
            }
            if (this.f10578c) {
                if (!z8) {
                    return false;
                }
                Throwable th = this.f10583h;
                if (th != null) {
                    bVar.onError(th);
                } else {
                    bVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f10583h;
            if (th2 != null) {
                this.f10577b.clear();
                bVar.onError(th2);
                return true;
            }
            if (!z8) {
                return false;
            }
            bVar.onComplete();
            return true;
        }

        @Override // b7.c
        public void cancel() {
            if (this.f10581f) {
                return;
            }
            this.f10581f = true;
            this.f10580e.cancel();
            if (getAndIncrement() == 0) {
                this.f10577b.clear();
            }
        }

        @Override // q5.f
        public void clear() {
            this.f10577b.clear();
        }

        void d() {
            if (getAndIncrement() == 0) {
                q5.e eVar = this.f10577b;
                b7.b bVar = this.f10576a;
                int iAddAndGet = 1;
                while (!c(this.f10582g, eVar.isEmpty(), bVar)) {
                    long j7 = this.f10584i.get();
                    long j8 = 0;
                    while (j8 != j7) {
                        boolean z7 = this.f10582g;
                        Object objPoll = eVar.poll();
                        boolean z8 = objPoll == null;
                        if (c(z7, z8, bVar)) {
                            return;
                        }
                        if (z8) {
                            break;
                        }
                        bVar.onNext(objPoll);
                        j8++;
                    }
                    if (j8 == j7 && c(this.f10582g, eVar.isEmpty(), bVar)) {
                        return;
                    }
                    if (j8 != 0 && j7 != Long.MAX_VALUE) {
                        this.f10584i.addAndGet(-j8);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // q5.f
        public boolean isEmpty() {
            return this.f10577b.isEmpty();
        }

        @Override // b7.b
        public void onComplete() {
            this.f10582g = true;
            if (this.f10585j) {
                this.f10576a.onComplete();
            } else {
                d();
            }
        }

        @Override // b7.b
        public void onError(Throwable th) {
            this.f10583h = th;
            this.f10582g = true;
            if (this.f10585j) {
                this.f10576a.onError(th);
            } else {
                d();
            }
        }

        @Override // b7.b
        public void onNext(Object obj) {
            if (this.f10577b.offer(obj)) {
                if (this.f10585j) {
                    this.f10576a.onNext(null);
                    return;
                } else {
                    d();
                    return;
                }
            }
            this.f10580e.cancel();
            m5.c cVar = new m5.c("Buffer is full");
            try {
                this.f10579d.run();
            } catch (Throwable th) {
                m5.b.b(th);
                cVar.initCause(th);
            }
            onError(cVar);
        }

        @Override // q5.f
        public Object poll() {
            return this.f10577b.poll();
        }

        @Override // b7.c
        public void request(long j7) {
            if (this.f10585j || !y5.b.f(j7)) {
                return;
            }
            z5.d.a(this.f10584i, j7);
            d();
        }
    }

    public c(i5.f fVar, int i7, boolean z7, boolean z8, n5.a aVar) {
        super(fVar);
        this.f10572c = i7;
        this.f10573d = z7;
        this.f10574e = z8;
        this.f10575f = aVar;
    }

    @Override // i5.f
    protected void h(b7.b bVar) {
        this.f10568b.g(new a(bVar, this.f10572c, this.f10573d, this.f10574e, this.f10575f));
    }
}
