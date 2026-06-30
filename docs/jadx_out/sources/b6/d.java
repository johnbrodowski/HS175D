package b6;

import i5.r;

/* JADX INFO: loaded from: classes.dex */
public final class d implements r, l5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final r f375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l5.b f376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f377c;

    public d(r rVar) {
        this.f375a = rVar;
    }

    void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f375a.onSubscribe(o5.e.INSTANCE);
            try {
                this.f375a.onError(nullPointerException);
            } catch (Throwable th) {
                m5.b.b(th);
                c6.a.s(new m5.a(nullPointerException, th));
            }
        } catch (Throwable th2) {
            m5.b.b(th2);
            c6.a.s(new m5.a(nullPointerException, th2));
        }
    }

    void b() {
        this.f377c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f375a.onSubscribe(o5.e.INSTANCE);
            try {
                this.f375a.onError(nullPointerException);
            } catch (Throwable th) {
                m5.b.b(th);
                c6.a.s(new m5.a(nullPointerException, th));
            }
        } catch (Throwable th2) {
            m5.b.b(th2);
            c6.a.s(new m5.a(nullPointerException, th2));
        }
    }

    @Override // l5.b
    public void dispose() {
        this.f376b.dispose();
    }

    @Override // i5.r
    public void onComplete() {
        if (this.f377c) {
            return;
        }
        this.f377c = true;
        if (this.f376b == null) {
            a();
            return;
        }
        try {
            this.f375a.onComplete();
        } catch (Throwable th) {
            m5.b.b(th);
            c6.a.s(th);
        }
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (this.f377c) {
            c6.a.s(th);
            return;
        }
        this.f377c = true;
        if (this.f376b != null) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f375a.onError(th);
                return;
            } catch (Throwable th2) {
                m5.b.b(th2);
                c6.a.s(new m5.a(th, th2));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f375a.onSubscribe(o5.e.INSTANCE);
            try {
                this.f375a.onError(new m5.a(th, nullPointerException));
            } catch (Throwable th3) {
                m5.b.b(th3);
                c6.a.s(new m5.a(th, nullPointerException, th3));
            }
        } catch (Throwable th4) {
            m5.b.b(th4);
            c6.a.s(new m5.a(th, nullPointerException, th4));
        }
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f377c) {
            return;
        }
        if (this.f376b == null) {
            b();
            return;
        }
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.f376b.dispose();
                onError(nullPointerException);
                return;
            } catch (Throwable th) {
                m5.b.b(th);
                onError(new m5.a(nullPointerException, th));
                return;
            }
        }
        try {
            this.f375a.onNext(obj);
        } catch (Throwable th2) {
            m5.b.b(th2);
            try {
                this.f376b.dispose();
                onError(th2);
            } catch (Throwable th3) {
                m5.b.b(th3);
                onError(new m5.a(th2, th3));
            }
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        if (o5.d.h(this.f376b, bVar)) {
            this.f376b = bVar;
            try {
                this.f375a.onSubscribe(this);
            } catch (Throwable th) {
                m5.b.b(th);
                this.f377c = true;
                try {
                    bVar.dispose();
                    c6.a.s(th);
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    c6.a.s(new m5.a(th, th2));
                }
            }
        }
    }
}
