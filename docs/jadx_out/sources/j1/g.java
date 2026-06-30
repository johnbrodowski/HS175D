package j1;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f8594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f8595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class f8596c;

    public g() {
    }

    public void a(Class cls, Class cls2) {
        b(cls, cls2, null);
    }

    public void b(Class cls, Class cls2, Class cls3) {
        this.f8594a = cls;
        this.f8595b = cls2;
        this.f8596c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f8594a.equals(gVar.f8594a) && this.f8595b.equals(gVar.f8595b) && i.b(this.f8596c, gVar.f8596c);
    }

    public int hashCode() {
        int iHashCode = ((this.f8594a.hashCode() * 31) + this.f8595b.hashCode()) * 31;
        Class cls = this.f8596c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f8594a + ", second=" + this.f8595b + '}';
    }

    public g(Class cls, Class cls2) {
        a(cls, cls2);
    }

    public g(Class cls, Class cls2, Class cls3) {
        b(cls, cls2, cls3);
    }
}
