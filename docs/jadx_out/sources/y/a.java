package y;

import n.j;
import n.k;
import n.n;

/* JADX INFO: loaded from: classes.dex */
public class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final m.a f13058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f13059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f13060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    j.c f13061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    n.j f13062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f13063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f13064g = false;

    public a(m.a aVar, n.j jVar, j.c cVar, boolean z7) {
        this.f13059b = 0;
        this.f13060c = 0;
        this.f13058a = aVar;
        this.f13062e = jVar;
        this.f13061d = cVar;
        this.f13063f = z7;
        if (jVar != null) {
            this.f13059b = jVar.n();
            this.f13060c = this.f13062e.l();
            if (cVar == null) {
                this.f13061d = this.f13062e.h();
            }
        }
    }

    @Override // n.n
    public int a() {
        return this.f13059b;
    }

    @Override // n.n
    public boolean b() {
        return true;
    }

    @Override // n.n
    public n.b c() {
        return n.b.Pixmap;
    }

    @Override // n.n
    public boolean d() {
        return this.f13064g;
    }

    @Override // n.n
    public boolean f() {
        return true;
    }

    @Override // n.n
    public void g(int i7) {
        throw new f0.j("This TextureData implementation does not upload data itself");
    }

    @Override // n.n
    public int getHeight() {
        return this.f13060c;
    }

    @Override // n.n
    public n.j h() {
        if (!this.f13064g) {
            throw new f0.j("Call prepare() before calling getPixmap()");
        }
        this.f13064g = false;
        n.j jVar = this.f13062e;
        this.f13062e = null;
        return jVar;
    }

    @Override // n.n
    public boolean i() {
        return this.f13063f;
    }

    @Override // n.n
    public j.c j() {
        return this.f13061d;
    }

    @Override // n.n
    public void prepare() {
        if (this.f13064g) {
            throw new f0.j("Already prepared");
        }
        if (this.f13062e == null) {
            if (this.f13058a.d().equals("cim")) {
                this.f13062e = k.a(this.f13058a);
            } else {
                this.f13062e = new n.j(this.f13058a);
            }
            this.f13059b = this.f13062e.n();
            this.f13060c = this.f13062e.l();
            if (this.f13061d == null) {
                this.f13061d = this.f13062e.h();
            }
        }
        this.f13064g = true;
    }

    public String toString() {
        return this.f13058a.toString();
    }
}
