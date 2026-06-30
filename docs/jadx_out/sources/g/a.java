package g;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f8183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f8184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m.a f8185d;

    public a(String str, Class cls) {
        this(str, cls, (b) null);
    }

    public String toString() {
        return this.f8182a + ", " + this.f8183b.getName();
    }

    public a(m.a aVar, Class cls) {
        this(aVar, cls, (b) null);
    }

    public a(String str, Class cls, b bVar) {
        this.f8182a = str.replaceAll("\\\\", "/");
        this.f8183b = cls;
        this.f8184c = bVar;
    }

    public a(m.a aVar, Class cls, b bVar) {
        this.f8182a = aVar.j().replaceAll("\\\\", "/");
        this.f8185d = aVar;
        this.f8183b = cls;
        this.f8184c = bVar;
    }
}
