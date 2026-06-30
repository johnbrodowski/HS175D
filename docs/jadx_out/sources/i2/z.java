package i2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class z extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8485a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f8486b = new w();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f8488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f8489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f8490f;

    z() {
    }

    private final void n() {
        u1.g.m(this.f8487c, "Task is not yet complete");
    }

    private final void o() {
        if (this.f8488d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void p() {
        if (this.f8487c) {
            throw a.a(this);
        }
    }

    private final void q() {
        synchronized (this.f8485a) {
            try {
                if (this.f8487c) {
                    this.f8486b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i2.g
    public final g a(Executor executor, b bVar) {
        this.f8486b.a(new o(executor, bVar));
        q();
        return this;
    }

    @Override // i2.g
    public final g b(c cVar) {
        this.f8486b.a(new q(i.f8459a, cVar));
        q();
        return this;
    }

    @Override // i2.g
    public final g c(Executor executor, d dVar) {
        this.f8486b.a(new s(executor, dVar));
        q();
        return this;
    }

    @Override // i2.g
    public final g d(Executor executor, e eVar) {
        this.f8486b.a(new u(executor, eVar));
        q();
        return this;
    }

    @Override // i2.g
    public final Exception e() {
        Exception exc;
        synchronized (this.f8485a) {
            exc = this.f8490f;
        }
        return exc;
    }

    @Override // i2.g
    public final Object f() {
        Object obj;
        synchronized (this.f8485a) {
            try {
                n();
                o();
                Exception exc = this.f8490f;
                if (exc != null) {
                    throw new f(exc);
                }
                obj = this.f8489e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // i2.g
    public final boolean g() {
        return this.f8488d;
    }

    @Override // i2.g
    public final boolean h() {
        boolean z7;
        synchronized (this.f8485a) {
            z7 = this.f8487c;
        }
        return z7;
    }

    @Override // i2.g
    public final boolean i() {
        boolean z7;
        synchronized (this.f8485a) {
            try {
                z7 = false;
                if (this.f8487c && !this.f8488d && this.f8490f == null) {
                    z7 = true;
                }
            } finally {
            }
        }
        return z7;
    }

    public final void j(Exception exc) {
        u1.g.k(exc, "Exception must not be null");
        synchronized (this.f8485a) {
            p();
            this.f8487c = true;
            this.f8490f = exc;
        }
        this.f8486b.b(this);
    }

    public final void k(Object obj) {
        synchronized (this.f8485a) {
            p();
            this.f8487c = true;
            this.f8489e = obj;
        }
        this.f8486b.b(this);
    }

    public final boolean l(Exception exc) {
        u1.g.k(exc, "Exception must not be null");
        synchronized (this.f8485a) {
            try {
                if (this.f8487c) {
                    return false;
                }
                this.f8487c = true;
                this.f8490f = exc;
                this.f8486b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean m(Object obj) {
        synchronized (this.f8485a) {
            try {
                if (this.f8487c) {
                    return false;
                }
                this.f8487c = true;
                this.f8489e = obj;
                this.f8486b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
