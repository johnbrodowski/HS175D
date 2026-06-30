package o0;

import androidx.core.util.Pools;
import k1.a;

/* JADX INFO: loaded from: classes.dex */
final class r implements s, a.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pools.Pool f9753e = k1.a.e(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k1.b f9754a = k1.b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f9755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9757d;

    static class a implements a.d {
        a() {
        }

        @Override // k1.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public r b() {
            return new r();
        }
    }

    r() {
    }

    private void a(s sVar) {
        this.f9757d = false;
        this.f9756c = true;
        this.f9755b = sVar;
    }

    static r d(s sVar) {
        r rVar = (r) f9753e.acquire();
        rVar.a(sVar);
        return rVar;
    }

    private void f() {
        this.f9755b = null;
        f9753e.release(this);
    }

    @Override // o0.s
    public int b() {
        return this.f9755b.b();
    }

    @Override // o0.s
    public Class c() {
        return this.f9755b.c();
    }

    @Override // k1.a.f
    public k1.b e() {
        return this.f9754a;
    }

    public synchronized void g() {
        this.f9754a.c();
        if (!this.f9756c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f9756c = false;
        if (this.f9757d) {
            recycle();
        }
    }

    @Override // o0.s
    public Object get() {
        return this.f9755b.get();
    }

    @Override // o0.s
    public synchronized void recycle() {
        this.f9754a.c();
        this.f9757d = true;
        if (!this.f9756c) {
            this.f9755b.recycle();
            f();
        }
    }
}
