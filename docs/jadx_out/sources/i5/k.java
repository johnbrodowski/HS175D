package i5;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k f8518b = new k(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f8519a;

    private k(Object obj) {
        this.f8519a = obj;
    }

    public static k a() {
        return f8518b;
    }

    public static k b(Throwable th) {
        p5.b.e(th, "error is null");
        return new k(z5.n.e(th));
    }

    public static k c(Object obj) {
        p5.b.e(obj, "value is null");
        return new k(obj);
    }

    public Throwable d() {
        Object obj = this.f8519a;
        if (z5.n.k(obj)) {
            return z5.n.g(obj);
        }
        return null;
    }

    public Object e() {
        Object obj = this.f8519a;
        if (obj == null || z5.n.k(obj)) {
            return null;
        }
        return this.f8519a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return p5.b.c(this.f8519a, ((k) obj).f8519a);
        }
        return false;
    }

    public boolean f() {
        return this.f8519a == null;
    }

    public boolean g() {
        return z5.n.k(this.f8519a);
    }

    public boolean h() {
        Object obj = this.f8519a;
        return (obj == null || z5.n.k(obj)) ? false : true;
    }

    public int hashCode() {
        Object obj = this.f8519a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.f8519a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (z5.n.k(obj)) {
            return "OnErrorNotification[" + z5.n.g(obj) + "]";
        }
        return "OnNextNotification[" + this.f8519a + "]";
    }
}
