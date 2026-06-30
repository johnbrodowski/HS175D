package h;

/* JADX INFO: loaded from: classes.dex */
public class l extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8298c;

    public static class a extends g.b {
    }

    public l(f fVar) {
        super(fVar);
        this.f8297b = ".vert";
        this.f8298c = ".frag";
    }

    @Override // h.a
    public /* bridge */ /* synthetic */ f0.a a(String str, m.a aVar, g.b bVar) {
        c.a(bVar);
        return e(str, aVar, null);
    }

    @Override // h.b
    public /* bridge */ /* synthetic */ void c(g.d dVar, String str, m.a aVar, g.b bVar) {
        c.a(bVar);
        f(dVar, str, aVar, null);
    }

    @Override // h.b
    public /* bridge */ /* synthetic */ Object d(g.d dVar, String str, m.a aVar, g.b bVar) {
        c.a(bVar);
        return g(dVar, str, aVar, null);
    }

    public f0.a e(String str, m.a aVar, a aVar2) {
        return null;
    }

    public y.g g(g.d dVar, String str, m.a aVar, a aVar2) {
        String str2;
        String str3 = null;
        if (str.endsWith(this.f8298c)) {
            str2 = str.substring(0, str.length() - this.f8298c.length()) + this.f8297b;
        } else {
            str2 = null;
        }
        if (str.endsWith(this.f8297b)) {
            str3 = str.substring(0, str.length() - this.f8297b.length()) + this.f8298c;
        }
        m.a aVarB = str2 == null ? aVar : b(str2);
        if (str3 != null) {
            aVar = b(str3);
        }
        String strO = aVarB.o();
        y.g gVar = new y.g(strO, aVarB.equals(aVar) ? strO : aVar.o());
        if (!gVar.o()) {
            dVar.n().b("ShaderProgram " + str + " failed to compile:\n" + gVar.l());
        }
        return gVar;
    }

    public void f(g.d dVar, String str, m.a aVar, a aVar2) {
    }
}
