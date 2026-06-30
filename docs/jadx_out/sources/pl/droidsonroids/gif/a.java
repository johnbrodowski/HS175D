package pl.droidsonroids.gif;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f10138a;

    a() {
    }

    synchronized void a() {
        while (!this.f10138a) {
            wait();
        }
    }

    synchronized void b() {
        this.f10138a = false;
    }

    synchronized void c() {
        boolean z7 = this.f10138a;
        this.f10138a = true;
        if (!z7) {
            notify();
        }
    }

    synchronized void d(boolean z7) {
        try {
            if (z7) {
                c();
            } else {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
