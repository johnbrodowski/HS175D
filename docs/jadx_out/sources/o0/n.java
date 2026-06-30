package o0;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f9737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l0.h f9738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f9741f;

    interface a {
        void a(l0.h hVar, n nVar);
    }

    n(s sVar, boolean z7) {
        this.f9741f = (s) j1.h.d(sVar);
        this.f9736a = z7;
    }

    void a() {
        if (this.f9740e) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        if (!Looper.getMainLooper().equals(Looper.myLooper())) {
            throw new IllegalThreadStateException("Must call acquire on the main thread");
        }
        this.f9739d++;
    }

    @Override // o0.s
    public int b() {
        return this.f9741f.b();
    }

    @Override // o0.s
    public Class c() {
        return this.f9741f.c();
    }

    boolean d() {
        return this.f9736a;
    }

    void e() {
        if (this.f9739d <= 0) {
            throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
        }
        if (!Looper.getMainLooper().equals(Looper.myLooper())) {
            throw new IllegalThreadStateException("Must call release on the main thread");
        }
        int i7 = this.f9739d - 1;
        this.f9739d = i7;
        if (i7 == 0) {
            this.f9737b.a(this.f9738c, this);
        }
    }

    void f(l0.h hVar, a aVar) {
        this.f9738c = hVar;
        this.f9737b = aVar;
    }

    @Override // o0.s
    public Object get() {
        return this.f9741f.get();
    }

    @Override // o0.s
    public void recycle() {
        if (this.f9739d > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f9740e) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f9740e = true;
        this.f9741f.recycle();
    }

    public String toString() {
        return "EngineResource{isCacheable=" + this.f9736a + ", listener=" + this.f9737b + ", key=" + this.f9738c + ", acquired=" + this.f9739d + ", isRecycled=" + this.f9740e + ", resource=" + this.f9741f + '}';
    }
}
