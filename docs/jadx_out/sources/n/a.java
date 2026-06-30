package n;

import com.badlogic.gdx.math.Matrix4;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0.i f9066a = new a0.i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0.i f9067b = new a0.i(0.0f, 0.0f, -1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0.i f9068c = new a0.i(0.0f, 1.0f, 0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix4 f9069d = new Matrix4();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix4 f9070e = new Matrix4();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix4 f9071f = new Matrix4();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix4 f9072g = new Matrix4();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9073h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9074i = 100.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9075j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9076k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a0.b f9077l = new a0.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a0.i f9078m = new a0.i();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b0.b f9079n = new b0.b(new a0.i(), new a0.i());

    public void a(float f7, float f8, float f9) {
        this.f9078m.n(f7, f8, f9).q(this.f9066a).k();
        if (this.f9078m.f()) {
            return;
        }
        float fE = this.f9078m.e(this.f9068c);
        if (Math.abs(fE - 1.0f) < 1.0E-9f) {
            this.f9068c.o(this.f9067b).m(-1.0f);
        } else if (Math.abs(fE + 1.0f) < 1.0E-9f) {
            this.f9068c.o(this.f9067b);
        }
        this.f9067b.o(this.f9078m);
        c();
    }

    public void b(a0.i iVar) {
        a(iVar.f62a, iVar.f63b, iVar.f64c);
    }

    public void c() {
        this.f9078m.o(this.f9067b).d(this.f9068c).k();
        this.f9068c.o(this.f9078m).d(this.f9067b).k();
    }

    public void d(a0.i iVar, float f7) {
        this.f9067b.l(iVar, f7);
        this.f9068c.l(iVar, f7);
    }

    public String toString() {
        return "Camera{position=" + this.f9066a + ", direction=" + this.f9067b + ", up=" + this.f9068c + ", projection=" + this.f9069d + ", view=" + this.f9070e + ", combined=" + this.f9071f + ", invProjectionView=" + this.f9072g + ", near=" + this.f9073h + ", far=" + this.f9074i + ", viewportWidth=" + this.f9075j + ", viewportHeight=" + this.f9076k + ", frustum=" + this.f9077l + ", tmpVec=" + this.f9078m + ", ray=" + this.f9079n + '}';
    }
}
