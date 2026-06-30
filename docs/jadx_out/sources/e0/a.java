package e0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f7703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f7708g;

    public a() {
    }

    @Override // e0.b
    public float a() {
        return this.f7704c;
    }

    @Override // e0.b
    public float b() {
        return this.f7708g;
    }

    @Override // e0.b
    public float c() {
        return this.f7707f;
    }

    @Override // e0.b
    public float d() {
        return this.f7706e;
    }

    @Override // e0.b
    public float e() {
        return this.f7705d;
    }

    @Override // e0.b
    public float f() {
        return this.f7703b;
    }

    public String g() {
        return this.f7702a;
    }

    public void h(float f7) {
        this.f7706e = f7;
    }

    public void i(float f7) {
        this.f7703b = f7;
    }

    public void j(float f7) {
        this.f7708g = f7;
    }

    public void k(float f7) {
        this.f7707f = f7;
    }

    public void l(String str) {
        this.f7702a = str;
    }

    public void m(float f7) {
        this.f7704c = f7;
    }

    public void n(float f7) {
        this.f7705d = f7;
    }

    public String toString() {
        String str = this.f7702a;
        return str == null ? h0.b.d(getClass()) : str;
    }

    public a(b bVar) {
        if (bVar instanceof a) {
            this.f7702a = ((a) bVar).g();
        }
        this.f7703b = bVar.f();
        this.f7704c = bVar.a();
        this.f7705d = bVar.e();
        this.f7706e = bVar.d();
        this.f7707f = bVar.c();
        this.f7708g = bVar.b();
    }
}
