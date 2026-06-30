package h5;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f6.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f8349c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile f6.a f8350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f8351b = f8349c;

    private a(f6.a aVar) {
        this.f8350a = aVar;
    }

    public static f6.a a(f6.a aVar) {
        d.b(aVar);
        return aVar instanceof a ? aVar : new a(aVar);
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f8349c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // f6.a
    public Object get() {
        Object obj = this.f8351b;
        Object obj2 = f8349c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f8351b;
                    if (obj == obj2) {
                        obj = this.f8350a.get();
                        this.f8351b = b(this.f8351b, obj);
                        this.f8350a = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
