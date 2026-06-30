package o;

import n.l;

/* JADX INFO: loaded from: classes.dex */
public class h extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float[] f9525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n.b f9526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f9527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f9528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f9529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f9530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f9531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f9532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f9533p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f9534q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f9535r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9536s;

    public h() {
        this.f9525h = new float[20];
        this.f9526i = new n.b(1.0f, 1.0f, 1.0f, 1.0f);
        this.f9534q = 1.0f;
        this.f9535r = 1.0f;
        this.f9536s = true;
        r(1.0f, 1.0f, 1.0f, 1.0f);
    }

    @Override // o.j
    public void g(float f7, float f8, float f9, float f10) {
        super.g(f7, f8, f9, f10);
        float[] fArr = this.f9525h;
        fArr[3] = f7;
        fArr[4] = f10;
        fArr[8] = f7;
        fArr[9] = f8;
        fArr[13] = f9;
        fArr[14] = f8;
        fArr[18] = f9;
        fArr[19] = f10;
    }

    public float k() {
        return this.f9530m;
    }

    public float l() {
        return this.f9529l;
    }

    public float m() {
        return this.f9527j;
    }

    public float n() {
        return this.f9528k;
    }

    public void o(boolean z7) {
        float[] fArr = this.f9525h;
        if (z7) {
            float f7 = fArr[4];
            fArr[4] = fArr[19];
            fArr[19] = fArr[14];
            fArr[14] = fArr[9];
            fArr[9] = f7;
            float f8 = fArr[3];
            fArr[3] = fArr[18];
            fArr[18] = fArr[13];
            fArr[13] = fArr[8];
            fArr[8] = f8;
            return;
        }
        float f9 = fArr[4];
        fArr[4] = fArr[9];
        fArr[9] = fArr[14];
        fArr[14] = fArr[19];
        fArr[19] = f9;
        float f10 = fArr[3];
        fArr[3] = fArr[8];
        fArr[8] = fArr[13];
        fArr[13] = fArr[18];
        fArr[18] = f10;
    }

    public void p(h hVar) {
        if (hVar == null) {
            throw new IllegalArgumentException("sprite cannot be null.");
        }
        System.arraycopy(hVar.f9525h, 0, this.f9525h, 0, 20);
        this.f9584a = hVar.f9584a;
        this.f9585b = hVar.f9585b;
        this.f9586c = hVar.f9586c;
        this.f9587d = hVar.f9587d;
        this.f9588e = hVar.f9588e;
        this.f9527j = hVar.f9527j;
        this.f9528k = hVar.f9528k;
        this.f9529l = hVar.f9529l;
        this.f9530m = hVar.f9530m;
        this.f9589f = hVar.f9589f;
        this.f9590g = hVar.f9590g;
        this.f9531n = hVar.f9531n;
        this.f9532o = hVar.f9532o;
        this.f9533p = hVar.f9533p;
        this.f9534q = hVar.f9534q;
        this.f9535r = hVar.f9535r;
        this.f9526i.e(hVar.f9526i);
        this.f9536s = hVar.f9536s;
    }

    public void q(float f7, float f8, float f9, float f10) {
        this.f9527j = f7;
        this.f9528k = f8;
        this.f9529l = f9;
        this.f9530m = f10;
        if (this.f9536s) {
            return;
        }
        float f11 = f9 + f7;
        float f12 = f10 + f8;
        float[] fArr = this.f9525h;
        fArr[0] = f7;
        fArr[1] = f8;
        fArr[5] = f7;
        fArr[6] = f12;
        fArr[10] = f11;
        fArr[11] = f12;
        fArr[15] = f11;
        fArr[16] = f8;
        if (this.f9533p == 0.0f && this.f9534q == 1.0f && this.f9535r == 1.0f) {
            return;
        }
        this.f9536s = true;
    }

    public void r(float f7, float f8, float f9, float f10) {
        this.f9526i.d(f7, f8, f9, f10);
        float f11 = this.f9526i.f();
        float[] fArr = this.f9525h;
        fArr[2] = f11;
        fArr[7] = f11;
        fArr[12] = f11;
        fArr[17] = f11;
    }

    public void s(n.b bVar) {
        this.f9526i.e(bVar);
        float f7 = bVar.f();
        float[] fArr = this.f9525h;
        fArr[2] = f7;
        fArr[7] = f7;
        fArr[12] = f7;
        fArr[17] = f7;
    }

    public void t(float f7, float f8) {
        this.f9531n = f7;
        this.f9532o = f8;
        this.f9536s = true;
    }

    public void u(float f7, float f8) {
        this.f9529l = f7;
        this.f9530m = f8;
        if (this.f9536s) {
            return;
        }
        float f9 = this.f9527j;
        float f10 = f7 + f9;
        float f11 = this.f9528k;
        float f12 = f8 + f11;
        float[] fArr = this.f9525h;
        fArr[0] = f9;
        fArr[1] = f11;
        fArr[5] = f9;
        fArr[6] = f12;
        fArr[10] = f10;
        fArr[11] = f12;
        fArr[15] = f10;
        fArr[16] = f11;
        if (this.f9533p == 0.0f && this.f9534q == 1.0f && this.f9535r == 1.0f) {
            return;
        }
        this.f9536s = true;
    }

    public h(l lVar) {
        this(lVar, 0, 0, lVar.y(), lVar.v());
    }

    public h(l lVar, int i7, int i8, int i9, int i10) {
        this.f9525h = new float[20];
        this.f9526i = new n.b(1.0f, 1.0f, 1.0f, 1.0f);
        this.f9534q = 1.0f;
        this.f9535r = 1.0f;
        this.f9536s = true;
        if (lVar != null) {
            this.f9584a = lVar;
            h(i7, i8, i9, i10);
            r(1.0f, 1.0f, 1.0f, 1.0f);
            u(Math.abs(i9), Math.abs(i10));
            t(this.f9529l / 2.0f, this.f9530m / 2.0f);
            return;
        }
        throw new IllegalArgumentException("texture cannot be null.");
    }

    public h(j jVar) {
        this.f9525h = new float[20];
        this.f9526i = new n.b(1.0f, 1.0f, 1.0f, 1.0f);
        this.f9534q = 1.0f;
        this.f9535r = 1.0f;
        this.f9536s = true;
        i(jVar);
        r(1.0f, 1.0f, 1.0f, 1.0f);
        u(jVar.c(), jVar.b());
        t(this.f9529l / 2.0f, this.f9530m / 2.0f);
    }

    public h(h hVar) {
        this.f9525h = new float[20];
        this.f9526i = new n.b(1.0f, 1.0f, 1.0f, 1.0f);
        this.f9534q = 1.0f;
        this.f9535r = 1.0f;
        this.f9536s = true;
        p(hVar);
    }
}
