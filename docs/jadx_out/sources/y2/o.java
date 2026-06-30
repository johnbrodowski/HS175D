package y2;

/* JADX INFO: loaded from: classes.dex */
public final class o implements q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f13164c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile q f13165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f13166b = f13164c;

    private o(q qVar) {
        this.f13165a = qVar;
    }

    public static q b(q qVar) {
        return qVar instanceof o ? qVar : new o(qVar);
    }

    public static o c(q qVar) {
        return new o(qVar);
    }

    @Override // y2.t
    public final Object a() {
        Object objA = this.f13166b;
        Object obj = f13164c;
        if (objA == obj) {
            synchronized (this) {
                try {
                    objA = this.f13166b;
                    if (objA == obj) {
                        objA = this.f13165a.a();
                        Object obj2 = this.f13166b;
                        if (obj2 != obj && obj2 != objA) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + objA + ". This is likely due to a circular dependency.");
                        }
                        this.f13166b = objA;
                        this.f13165a = null;
                    }
                } finally {
                }
            }
        }
        return objA;
    }
}
