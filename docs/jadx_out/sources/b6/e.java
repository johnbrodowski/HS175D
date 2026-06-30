package b6;

import i5.r;
import z5.n;

/* JADX INFO: loaded from: classes.dex */
public final class e implements r, l5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final r f378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    l5.b f380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    z5.a f382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f383f;

    public e(r rVar) {
        this(rVar, false);
    }

    void a() {
        z5.a aVar;
        do {
            synchronized (this) {
                try {
                    aVar = this.f382e;
                    if (aVar == null) {
                        this.f381d = false;
                        return;
                    }
                    this.f382e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!aVar.a(this.f378a));
    }

    @Override // l5.b
    public void dispose() {
        this.f380c.dispose();
    }

    @Override // i5.r
    public void onComplete() {
        if (this.f383f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f383f) {
                    return;
                }
                if (!this.f381d) {
                    this.f383f = true;
                    this.f381d = true;
                    this.f378a.onComplete();
                } else {
                    z5.a aVar = this.f382e;
                    if (aVar == null) {
                        aVar = new z5.a(4);
                        this.f382e = aVar;
                    }
                    aVar.b(n.c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (this.f383f) {
            c6.a.s(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z7 = true;
                if (!this.f383f) {
                    if (this.f381d) {
                        this.f383f = true;
                        z5.a aVar = this.f382e;
                        if (aVar == null) {
                            aVar = new z5.a(4);
                            this.f382e = aVar;
                        }
                        Object objE = n.e(th);
                        if (this.f379b) {
                            aVar.b(objE);
                        } else {
                            aVar.d(objE);
                        }
                        return;
                    }
                    this.f383f = true;
                    this.f381d = true;
                    z7 = false;
                }
                if (z7) {
                    c6.a.s(th);
                } else {
                    this.f378a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f383f) {
            return;
        }
        if (obj == null) {
            this.f380c.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f383f) {
                    return;
                }
                if (!this.f381d) {
                    this.f381d = true;
                    this.f378a.onNext(obj);
                    a();
                } else {
                    z5.a aVar = this.f382e;
                    if (aVar == null) {
                        aVar = new z5.a(4);
                        this.f382e = aVar;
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
        if (o5.d.h(this.f380c, bVar)) {
            this.f380c = bVar;
            this.f378a.onSubscribe(this);
        }
    }

    public e(r rVar, boolean z7) {
        this.f378a = rVar;
        this.f379b = z7;
    }
}
