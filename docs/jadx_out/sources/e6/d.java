package e6;

import i5.l;
import i5.r;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import o5.e;
import q5.f;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v5.c f7790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference f7791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference f7792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f7793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile boolean f7794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f7795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Throwable f7796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final AtomicBoolean f7797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final r5.b f7798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f7799j;

    final class a extends r5.b {
        private static final long serialVersionUID = 7926949470189395511L;

        a() {
        }

        @Override // q5.c
        public int a(int i7) {
            if ((i7 & 2) == 0) {
                return 0;
            }
            d.this.f7799j = true;
            return 2;
        }

        @Override // q5.f
        public void clear() {
            d.this.f7790a.clear();
        }

        @Override // l5.b
        public void dispose() {
            if (d.this.f7794e) {
                return;
            }
            d.this.f7794e = true;
            d.this.h();
            d.this.f7791b.lazySet(null);
            if (d.this.f7798i.getAndIncrement() == 0) {
                d.this.f7791b.lazySet(null);
                d.this.f7790a.clear();
            }
        }

        @Override // q5.f
        public boolean isEmpty() {
            return d.this.f7790a.isEmpty();
        }

        @Override // q5.f
        public Object poll() {
            return d.this.f7790a.poll();
        }
    }

    d(int i7, boolean z7) {
        this.f7790a = new v5.c(p5.b.f(i7, "capacityHint"));
        this.f7792c = new AtomicReference();
        this.f7793d = z7;
        this.f7791b = new AtomicReference();
        this.f7797h = new AtomicBoolean();
        this.f7798i = new a();
    }

    public static d e() {
        return new d(l.bufferSize(), true);
    }

    public static d f(int i7) {
        return new d(i7, true);
    }

    public static d g(int i7, Runnable runnable) {
        return new d(i7, runnable, true);
    }

    void h() {
        Runnable runnable = (Runnable) this.f7792c.get();
        if (runnable == null || !o5.c.a(this.f7792c, runnable, null)) {
            return;
        }
        runnable.run();
    }

    void i() {
        if (this.f7798i.getAndIncrement() != 0) {
            return;
        }
        r rVar = (r) this.f7791b.get();
        int iAddAndGet = 1;
        while (rVar == null) {
            iAddAndGet = this.f7798i.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                rVar = (r) this.f7791b.get();
            }
        }
        if (this.f7799j) {
            j(rVar);
        } else {
            k(rVar);
        }
    }

    void j(r rVar) {
        v5.c cVar = this.f7790a;
        int iAddAndGet = 1;
        boolean z7 = !this.f7793d;
        while (!this.f7794e) {
            boolean z8 = this.f7795f;
            if (z7 && z8 && m(cVar, rVar)) {
                return;
            }
            rVar.onNext(null);
            if (z8) {
                l(rVar);
                return;
            } else {
                iAddAndGet = this.f7798i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.f7791b.lazySet(null);
        cVar.clear();
    }

    void k(r rVar) {
        v5.c cVar = this.f7790a;
        boolean z7 = !this.f7793d;
        boolean z8 = true;
        int iAddAndGet = 1;
        while (!this.f7794e) {
            boolean z9 = this.f7795f;
            Object objPoll = this.f7790a.poll();
            boolean z10 = objPoll == null;
            if (z9) {
                if (z7 && z8) {
                    if (m(cVar, rVar)) {
                        return;
                    } else {
                        z8 = false;
                    }
                }
                if (z10) {
                    l(rVar);
                    return;
                }
            }
            if (z10) {
                iAddAndGet = this.f7798i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                rVar.onNext(objPoll);
            }
        }
        this.f7791b.lazySet(null);
        cVar.clear();
    }

    void l(r rVar) {
        this.f7791b.lazySet(null);
        Throwable th = this.f7796g;
        if (th != null) {
            rVar.onError(th);
        } else {
            rVar.onComplete();
        }
    }

    boolean m(f fVar, r rVar) {
        Throwable th = this.f7796g;
        if (th == null) {
            return false;
        }
        this.f7791b.lazySet(null);
        fVar.clear();
        rVar.onError(th);
        return true;
    }

    @Override // i5.r
    public void onComplete() {
        if (this.f7795f || this.f7794e) {
            return;
        }
        this.f7795f = true;
        h();
        i();
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (this.f7795f || this.f7794e) {
            c6.a.s(th);
            return;
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.f7796g = th;
        this.f7795f = true;
        h();
        i();
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f7795f || this.f7794e) {
            return;
        }
        if (obj == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else {
            this.f7790a.offer(obj);
            i();
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        if (this.f7795f || this.f7794e) {
            bVar.dispose();
        }
    }

    @Override // i5.l
    protected void subscribeActual(r rVar) {
        if (this.f7797h.get() || !this.f7797h.compareAndSet(false, true)) {
            e.c(new IllegalStateException("Only a single observer allowed."), rVar);
            return;
        }
        rVar.onSubscribe(this.f7798i);
        this.f7791b.lazySet(rVar);
        if (this.f7794e) {
            this.f7791b.lazySet(null);
        } else {
            i();
        }
    }

    d(int i7, Runnable runnable, boolean z7) {
        this.f7790a = new v5.c(p5.b.f(i7, "capacityHint"));
        this.f7792c = new AtomicReference(p5.b.e(runnable, "onTerminate"));
        this.f7793d = z7;
        this.f7791b = new AtomicReference();
        this.f7797h = new AtomicBoolean();
        this.f7798i = new a();
    }
}
