package i5;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {
    private static NullPointerException d(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @Override // i5.d
    public final void a(c cVar) {
        p5.b.e(cVar, "s is null");
        try {
            c(c6.a.w(this, cVar));
        } catch (NullPointerException e8) {
            throw e8;
        } catch (Throwable th) {
            m5.b.b(th);
            c6.a.s(th);
            throw d(th);
        }
    }

    protected abstract void c(c cVar);
}
