package g;

import f0.i0;
import f0.j;
import h.o;

/* JADX INFO: loaded from: classes.dex */
class c implements g0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f8187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f8188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final h.a f8189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final g0.a f8190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f8191e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    volatile f0.a f8194h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f8192f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile boolean f8193g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    volatile g0.b f8195i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile g0.b f8196j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    volatile Object f8197k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8198l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    volatile boolean f8199m = false;

    public c(d dVar, a aVar, h.a aVar2, g0.a aVar3) {
        this.f8187a = dVar;
        this.f8188b = aVar;
        this.f8189c = aVar2;
        this.f8190d = aVar3;
        this.f8191e = dVar.f8212m.d() == 3 ? i0.a() : 0L;
    }

    private void c() {
        h.b bVar = (h.b) this.f8189c;
        if (!this.f8193g) {
            if (this.f8195i == null) {
                this.f8195i = this.f8190d.e(this);
                return;
            }
            if (this.f8195i.b()) {
                try {
                    this.f8195i.a();
                    this.f8193g = true;
                    if (this.f8192f) {
                        d dVar = this.f8187a;
                        a aVar = this.f8188b;
                        this.f8197k = bVar.d(dVar, aVar.f8182a, f(this.f8189c, aVar), this.f8188b.f8184c);
                        return;
                    }
                    return;
                } catch (Exception e8) {
                    throw new j("Couldn't load dependencies of asset: " + this.f8188b.f8182a, e8);
                }
            }
            return;
        }
        if (this.f8196j == null && !this.f8192f) {
            this.f8196j = this.f8190d.e(this);
            return;
        }
        if (this.f8192f) {
            d dVar2 = this.f8187a;
            a aVar2 = this.f8188b;
            this.f8197k = bVar.d(dVar2, aVar2.f8182a, f(this.f8189c, aVar2), this.f8188b.f8184c);
        } else if (this.f8196j.b()) {
            try {
                this.f8196j.a();
                d dVar3 = this.f8187a;
                a aVar3 = this.f8188b;
                this.f8197k = bVar.d(dVar3, aVar3.f8182a, f(this.f8189c, aVar3), this.f8188b.f8184c);
            } catch (Exception e9) {
                throw new j("Couldn't load asset: " + this.f8188b.f8182a, e9);
            }
        }
    }

    private void d() {
        o oVar = (o) this.f8189c;
        if (this.f8193g) {
            d dVar = this.f8187a;
            a aVar = this.f8188b;
            this.f8197k = oVar.c(dVar, aVar.f8182a, f(this.f8189c, aVar), this.f8188b.f8184c);
            return;
        }
        this.f8193g = true;
        a aVar2 = this.f8188b;
        this.f8194h = oVar.a(aVar2.f8182a, f(this.f8189c, aVar2), this.f8188b.f8184c);
        if (this.f8194h != null) {
            e(this.f8194h);
            this.f8187a.r(this.f8188b.f8182a, this.f8194h);
        } else {
            d dVar2 = this.f8187a;
            a aVar3 = this.f8188b;
            this.f8197k = oVar.c(dVar2, aVar3.f8182a, f(this.f8189c, aVar3), this.f8188b.f8184c);
        }
    }

    private void e(f0.a aVar) {
        boolean z7 = aVar.f7835c;
        aVar.f7835c = true;
        for (int i7 = 0; i7 < aVar.f7834b; i7++) {
            String str = ((a) aVar.get(i7)).f8182a;
            Class cls = ((a) aVar.get(i7)).f8183b;
            for (int i8 = aVar.f7834b - 1; i8 > i7; i8--) {
                if (cls == ((a) aVar.get(i8)).f8183b && str.equals(((a) aVar.get(i8)).f8182a)) {
                    aVar.g(i8);
                }
            }
        }
        aVar.f7835c = z7;
    }

    private m.a f(h.a aVar, a aVar2) {
        if (aVar2.f8185d == null) {
            aVar2.f8185d = aVar.b(aVar2.f8182a);
        }
        return aVar2.f8185d;
    }

    @Override // g0.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void call() {
        h.b bVar = (h.b) this.f8189c;
        if (this.f8193g) {
            d dVar = this.f8187a;
            a aVar = this.f8188b;
            bVar.c(dVar, aVar.f8182a, f(this.f8189c, aVar), this.f8188b.f8184c);
            return null;
        }
        a aVar2 = this.f8188b;
        this.f8194h = bVar.a(aVar2.f8182a, f(this.f8189c, aVar2), this.f8188b.f8184c);
        if (this.f8194h != null) {
            e(this.f8194h);
            this.f8187a.r(this.f8188b.f8182a, this.f8194h);
            return null;
        }
        d dVar2 = this.f8187a;
        a aVar3 = this.f8188b;
        bVar.c(dVar2, aVar3.f8182a, f(this.f8189c, aVar3), this.f8188b.f8184c);
        this.f8192f = true;
        return null;
    }

    public Object b() {
        return this.f8197k;
    }

    public boolean g() {
        this.f8198l++;
        if (this.f8189c instanceof o) {
            d();
        } else {
            c();
        }
        return this.f8197k != null;
    }
}
