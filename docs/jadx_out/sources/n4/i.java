package n4;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f9332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f9335n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f9322a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f9323b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9324c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f9325d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f9326e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f9327f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f9328g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f9329h = new k();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m f9330i = new m();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h f9331j = new h();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final byte[] f9336o = new byte[362];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f9337p = 0;

    public i(long j7) {
        this.f9332k = j7;
    }

    public a a(a aVar) {
        int iH;
        a aVar2 = this.f9328g;
        if (aVar2 == null) {
            aVar2 = new a();
        }
        aVar2.d(aVar.a());
        aVar2.f(aVar.c());
        aVar2.e(aVar.b());
        int i7 = 17;
        if (aVar.h() == 0) {
            this.f9333l = aVar.i();
            this.f9334m = aVar.j();
            this.f9335n = aVar.k();
            iH = 0;
        } else {
            iH = ((aVar.h() - 1) * 23) + 17;
            i7 = 23;
        }
        for (int i8 = iH; i8 < iH + i7; i8++) {
            this.f9336o[i8] = aVar.g()[i8];
        }
        aVar2.s(aVar.l());
        aVar2.o(this.f9333l);
        aVar2.p(this.f9334m);
        aVar2.q(this.f9335n);
        aVar2.m(this.f9336o);
        return aVar2;
    }

    public b b() {
        return this.f9322a;
    }

    public c c() {
        return this.f9323b;
    }

    public c d() {
        return this.f9324c;
    }

    public void e(a aVar) {
        this.f9328g = aVar;
    }

    public void f(b bVar) {
        this.f9322a = bVar;
    }

    public void g(c cVar) {
        this.f9323b = cVar;
    }

    public void h(c cVar) {
        this.f9324c = cVar;
    }

    public void i(d dVar) {
        this.f9327f = dVar;
    }

    public void j(h hVar) {
        this.f9331j = hVar;
    }

    public void k(k kVar) {
        this.f9329h = kVar;
    }

    public void l(m mVar) {
        this.f9330i = mVar;
    }

    public String toString() {
        return "AircraftObject{macAddress=" + this.f9332k + ", identification1=" + this.f9323b + ", identification2=" + this.f9324c + '}';
    }
}
