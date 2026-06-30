package e0;

/* JADX INFO: loaded from: classes.dex */
public class c extends a implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o.c f7709h;

    public c(o.c cVar) {
        p(cVar);
    }

    public o.c o() {
        return this.f7709h;
    }

    public void p(o.c cVar) {
        this.f7709h = cVar;
        k(cVar.k());
        j(cVar.j());
        n(cVar.g());
        m(cVar.f());
        h(cVar.d());
        i(cVar.e());
    }

    public c q(n.b bVar) {
        c cVar = new c(this);
        cVar.f7709h = new o.c(cVar.o(), bVar);
        return cVar;
    }

    public c(c cVar) {
        super(cVar);
        this.f7709h = cVar.f7709h;
    }
}
