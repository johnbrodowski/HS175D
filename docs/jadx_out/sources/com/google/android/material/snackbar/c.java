package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f2599e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2600a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f2601b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0027c f2602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0027c f2603d;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            c.this.d((C0027c) message.obj);
            return true;
        }
    }

    interface b {
        void a(int i7);

        void show();
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.c$c, reason: collision with other inner class name */
    private static class C0027c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference f2605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f2607c;

        C0027c(int i7, b bVar) {
            this.f2605a = new WeakReference(bVar);
            this.f2606b = i7;
        }

        boolean a(b bVar) {
            return bVar != null && this.f2605a.get() == bVar;
        }
    }

    private c() {
    }

    private boolean a(C0027c c0027c, int i7) {
        b bVar = (b) c0027c.f2605a.get();
        if (bVar == null) {
            return false;
        }
        this.f2601b.removeCallbacksAndMessages(c0027c);
        bVar.a(i7);
        return true;
    }

    static c c() {
        if (f2599e == null) {
            f2599e = new c();
        }
        return f2599e;
    }

    private boolean f(b bVar) {
        C0027c c0027c = this.f2602c;
        return c0027c != null && c0027c.a(bVar);
    }

    private boolean g(b bVar) {
        C0027c c0027c = this.f2603d;
        return c0027c != null && c0027c.a(bVar);
    }

    private void l(C0027c c0027c) {
        int i7 = c0027c.f2606b;
        if (i7 == -2) {
            return;
        }
        if (i7 <= 0) {
            i7 = i7 == -1 ? 1500 : 2750;
        }
        this.f2601b.removeCallbacksAndMessages(c0027c);
        Handler handler = this.f2601b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0027c), i7);
    }

    private void n() {
        C0027c c0027c = this.f2603d;
        if (c0027c != null) {
            this.f2602c = c0027c;
            this.f2603d = null;
            b bVar = (b) c0027c.f2605a.get();
            if (bVar != null) {
                bVar.show();
            } else {
                this.f2602c = null;
            }
        }
    }

    public void b(b bVar, int i7) {
        synchronized (this.f2600a) {
            try {
                if (f(bVar)) {
                    a(this.f2602c, i7);
                } else if (g(bVar)) {
                    a(this.f2603d, i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(C0027c c0027c) {
        synchronized (this.f2600a) {
            try {
                if (this.f2602c == c0027c || this.f2603d == c0027c) {
                    a(c0027c, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(b bVar) {
        boolean z7;
        synchronized (this.f2600a) {
            try {
                z7 = f(bVar) || g(bVar);
            } finally {
            }
        }
        return z7;
    }

    public void h(b bVar) {
        synchronized (this.f2600a) {
            try {
                if (f(bVar)) {
                    this.f2602c = null;
                    if (this.f2603d != null) {
                        n();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(b bVar) {
        synchronized (this.f2600a) {
            try {
                if (f(bVar)) {
                    l(this.f2602c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.f2600a) {
            try {
                if (f(bVar)) {
                    C0027c c0027c = this.f2602c;
                    if (!c0027c.f2607c) {
                        c0027c.f2607c = true;
                        this.f2601b.removeCallbacksAndMessages(c0027c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.f2600a) {
            try {
                if (f(bVar)) {
                    C0027c c0027c = this.f2602c;
                    if (c0027c.f2607c) {
                        c0027c.f2607c = false;
                        l(c0027c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(int i7, b bVar) {
        synchronized (this.f2600a) {
            try {
                if (f(bVar)) {
                    C0027c c0027c = this.f2602c;
                    c0027c.f2606b = i7;
                    this.f2601b.removeCallbacksAndMessages(c0027c);
                    l(this.f2602c);
                    return;
                }
                if (g(bVar)) {
                    this.f2603d.f2606b = i7;
                } else {
                    this.f2603d = new C0027c(i7, bVar);
                }
                C0027c c0027c2 = this.f2602c;
                if (c0027c2 == null || !a(c0027c2, 4)) {
                    this.f2602c = null;
                    n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
