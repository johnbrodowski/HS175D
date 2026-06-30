package i5;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements b7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f8517a = Math.max(16, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static int b() {
        return f8517a;
    }

    @Override // b7.a
    public final void a(b7.b bVar) {
        if (bVar instanceof g) {
            g((g) bVar);
        } else {
            p5.b.e(bVar, "s is null");
            g(new x5.a(bVar));
        }
    }

    public final f c() {
        return d(b(), false, true);
    }

    public final f d(int i7, boolean z7, boolean z8) {
        p5.b.f(i7, "bufferSize");
        return c6.a.m(new s5.c(this, i7, z8, z7, p5.a.f10075c));
    }

    public final f e() {
        return c6.a.m(new s5.d(this));
    }

    public final f f() {
        return c6.a.m(new s5.f(this));
    }

    public final void g(g gVar) {
        p5.b.e(gVar, "s is null");
        try {
            b7.b bVarV = c6.a.v(this, gVar);
            p5.b.e(bVarV, "Plugin returned null Subscriber");
            h(bVarV);
        } catch (NullPointerException e8) {
            throw e8;
        } catch (Throwable th) {
            m5.b.b(th);
            c6.a.s(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    protected abstract void h(b7.b bVar);
}
