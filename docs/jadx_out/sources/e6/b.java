package e6;

import i5.r;
import z5.a;
import z5.n;

/* JADX INFO: loaded from: classes.dex */
final class b extends c implements a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c f7786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f7787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    z5.a f7788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f7789d;

    b(c cVar) {
        this.f7786a = cVar;
    }

    void e() {
        z5.a aVar;
        while (true) {
            synchronized (this) {
                try {
                    aVar = this.f7788c;
                    if (aVar == null) {
                        this.f7787b = false;
                        return;
                    }
                    this.f7788c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            aVar.c(this);
        }
    }

    @Override // i5.r
    public void onComplete() {
        if (this.f7789d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f7789d) {
                    return;
                }
                this.f7789d = true;
                if (!this.f7787b) {
                    this.f7787b = true;
                    this.f7786a.onComplete();
                    return;
                }
                z5.a aVar = this.f7788c;
                if (aVar == null) {
                    aVar = new z5.a(4);
                    this.f7788c = aVar;
                }
                aVar.b(n.c());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (this.f7789d) {
            c6.a.s(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z7 = true;
                if (!this.f7789d) {
                    this.f7789d = true;
                    if (this.f7787b) {
                        z5.a aVar = this.f7788c;
                        if (aVar == null) {
                            aVar = new z5.a(4);
                            this.f7788c = aVar;
                        }
                        aVar.d(n.e(th));
                        return;
                    }
                    this.f7787b = true;
                    z7 = false;
                }
                if (z7) {
                    c6.a.s(th);
                } else {
                    this.f7786a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f7789d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f7789d) {
                    return;
                }
                if (!this.f7787b) {
                    this.f7787b = true;
                    this.f7786a.onNext(obj);
                    e();
                } else {
                    z5.a aVar = this.f7788c;
                    if (aVar == null) {
                        aVar = new z5.a(4);
                        this.f7788c = aVar;
                    }
                    aVar.b(n.l(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        boolean z7 = true;
        if (!this.f7789d) {
            synchronized (this) {
                try {
                    if (!this.f7789d) {
                        if (this.f7787b) {
                            z5.a aVar = this.f7788c;
                            if (aVar == null) {
                                aVar = new z5.a(4);
                                this.f7788c = aVar;
                            }
                            aVar.b(n.d(bVar));
                            return;
                        }
                        this.f7787b = true;
                        z7 = false;
                    }
                } finally {
                }
            }
        }
        if (z7) {
            bVar.dispose();
        } else {
            this.f7786a.onSubscribe(bVar);
            e();
        }
    }

    @Override // i5.l
    protected void subscribeActual(r rVar) {
        this.f7786a.subscribe(rVar);
    }

    @Override // z5.a.InterfaceC0171a, n5.p
    public boolean test(Object obj) {
        return n.b(obj, this.f7786a);
    }
}
