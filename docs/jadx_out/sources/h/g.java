package h;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class g extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f0.k f8291b;

    public static class a extends g.b {
    }

    public g(f fVar) {
        super(fVar);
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

    public void f(g.d dVar, String str, m.a aVar, a aVar2) {
        this.f8291b = null;
        this.f8291b = f0.k.b(aVar, Locale.getDefault());
    }

    public f0.k g(g.d dVar, String str, m.a aVar, a aVar2) {
        f0.k kVar = this.f8291b;
        this.f8291b = null;
        return kVar;
    }
}
