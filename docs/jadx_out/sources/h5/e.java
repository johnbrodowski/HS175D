package h5;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f6.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f8354c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile f6.a f8355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f8356b = f8354c;

    private e(f6.a aVar) {
        this.f8355a = aVar;
    }

    public static f6.a a(f6.a aVar) {
        return ((aVar instanceof e) || (aVar instanceof a)) ? aVar : new e((f6.a) d.b(aVar));
    }

    @Override // f6.a
    public Object get() {
        Object obj = this.f8356b;
        if (obj != f8354c) {
            return obj;
        }
        f6.a aVar = this.f8355a;
        if (aVar == null) {
            return this.f8356b;
        }
        Object obj2 = aVar.get();
        this.f8356b = obj2;
        this.f8355a = null;
        return obj2;
    }
}
