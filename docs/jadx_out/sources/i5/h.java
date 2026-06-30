package i5;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements j {
    @Override // i5.j
    public final void a(i iVar) {
        p5.b.e(iVar, "observer is null");
        i iVarX = c6.a.x(this, iVar);
        p5.b.e(iVarX, "observer returned by the RxJavaPlugins hook is null");
        try {
            d(iVarX);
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

    protected abstract void d(i iVar);
}
