package p;

import f0.j;

/* JADX INFO: loaded from: classes.dex */
public class f implements f0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n.a f9989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final a f9990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final f0.a f9991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final x.e f9992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final x.g f9994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final x.f f9995g;

    protected static class a extends f0.h {
        protected a() {
        }
    }

    public f(x.e eVar, x.g gVar, x.f fVar) {
        this.f9990b = new a();
        this.f9991c = new f0.a();
        this.f9995g = fVar == null ? new x.b() : fVar;
        this.f9993e = eVar == null;
        this.f9992d = eVar == null ? new x.e(new x.d(1, 1)) : eVar;
        this.f9994f = gVar == null ? new x.c() : gVar;
    }

    @Override // f0.f
    public void dispose() {
        this.f9994f.dispose();
    }

    public void e(n.a aVar) {
        if (this.f9989a != null) {
            throw new j("Call end() first.");
        }
        this.f9989a = aVar;
        if (this.f9993e) {
            this.f9992d.a();
        }
    }

    public void f() {
        g();
        if (this.f9993e) {
            this.f9992d.b();
        }
        this.f9989a = null;
    }

    public void g() {
        this.f9995g.a(this.f9989a, this.f9991c);
        f0.a aVar = this.f9991c;
        if (aVar.f7834b > 0) {
            h.c.a(aVar.get(0));
            throw null;
        }
        this.f9990b.c();
        this.f9991c.clear();
    }

    public String toString() {
        return "ModelBatch{camera=" + this.f9989a + ", renderablesPool=" + this.f9990b + ", renderables=" + this.f9991c + ", context=" + this.f9992d + ", ownContext=" + this.f9993e + ", shaderProvider=" + this.f9994f + ", sorter=" + this.f9995g + '}';
    }

    public f() {
        this(null, null, null);
    }
}
