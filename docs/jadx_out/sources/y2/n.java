package y2;

/* JADX INFO: loaded from: classes.dex */
public final class n implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f13162a;

    public static void b(q qVar, q qVar2) {
        n nVar = (n) qVar;
        if (nVar.f13162a != null) {
            throw new IllegalStateException();
        }
        nVar.f13162a = qVar2;
    }

    @Override // y2.t
    public final Object a() {
        q qVar = this.f13162a;
        if (qVar != null) {
            return qVar.a();
        }
        throw new IllegalStateException();
    }
}
