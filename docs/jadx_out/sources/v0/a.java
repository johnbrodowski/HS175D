package v0;

import j1.h;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f12338a;

    public a(Object obj) {
        this.f12338a = h.d(obj);
    }

    @Override // o0.s
    public final int b() {
        return 1;
    }

    @Override // o0.s
    public Class c() {
        return this.f12338a.getClass();
    }

    @Override // o0.s
    public final Object get() {
        return this.f12338a;
    }

    @Override // o0.s
    public void recycle() {
    }
}
