package t5;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends a {
    public r1(i5.p pVar, i5.o oVar) {
        super(pVar);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            throw null;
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
}
