package i5;

/* JADX INFO: loaded from: classes.dex */
public abstract class t implements v {
    @Override // i5.v
    public final void a(u uVar) {
        p5.b.e(uVar, "subscriber is null");
        u uVarZ = c6.a.z(this, uVar);
        p5.b.e(uVarZ, "subscriber returned by the RxJavaPlugins hook is null");
        try {
            e(uVarZ);
        } catch (NullPointerException e8) {
            throw e8;
        } catch (Throwable th) {
            m5.b.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final Object c() {
        r5.g gVar = new r5.g();
        a(gVar);
        return gVar.b();
    }

    public final t d(n5.n nVar) {
        p5.b.e(nVar, "mapper is null");
        return c6.a.p(new u5.a(this, nVar));
    }

    protected abstract void e(u uVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final l f() {
        return this instanceof q5.a ? ((q5.a) this).b() : c6.a.o(new u5.b(this));
    }
}
