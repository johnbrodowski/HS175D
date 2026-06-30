package o;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import n.l;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final n.b f9432x = new n.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f9433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f9443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f9444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f9445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f9446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f9447o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f9448p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float[] f9449q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9450r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n.b f9451s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f9452t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f9453u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f9454v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f9455w;

    public c(j jVar, int i7, int i8, int i9, int i10) {
        this.f9434b = -1;
        this.f9435c = -1;
        this.f9436d = -1;
        this.f9437e = -1;
        this.f9438f = -1;
        this.f9439g = -1;
        this.f9440h = -1;
        this.f9441i = -1;
        this.f9442j = -1;
        this.f9449q = new float[SubsamplingScaleImageView.ORIENTATION_180];
        this.f9451s = new n.b(n.b.f9080e);
        this.f9452t = -1.0f;
        this.f9453u = -1.0f;
        this.f9454v = -1.0f;
        this.f9455w = -1.0f;
        if (jVar == null) {
            throw new IllegalArgumentException("region cannot be null.");
        }
        int iC = (jVar.c() - i7) - i8;
        int iB = (jVar.b() - i9) - i10;
        j[] jVarArr = new j[9];
        if (i9 > 0) {
            if (i7 > 0) {
                jVarArr[0] = new j(jVar, 0, 0, i7, i9);
            }
            if (iC > 0) {
                jVarArr[1] = new j(jVar, i7, 0, iC, i9);
            }
            if (i8 > 0) {
                jVarArr[2] = new j(jVar, i7 + iC, 0, i8, i9);
            }
        }
        if (iB > 0) {
            if (i7 > 0) {
                jVarArr[3] = new j(jVar, 0, i9, i7, iB);
            }
            if (iC > 0) {
                jVarArr[4] = new j(jVar, i7, i9, iC, iB);
            }
            if (i8 > 0) {
                jVarArr[5] = new j(jVar, i7 + iC, i9, i8, iB);
            }
        }
        if (i10 > 0) {
            if (i7 > 0) {
                jVarArr[6] = new j(jVar, 0, i9 + iB, i7, i10);
            }
            if (iC > 0) {
                jVarArr[7] = new j(jVar, i7, i9 + iB, iC, i10);
            }
            if (i8 > 0) {
                jVarArr[8] = new j(jVar, i7 + iC, i9 + iB, i8, i10);
            }
        }
        if (i7 == 0 && iC == 0) {
            jVarArr[1] = jVarArr[2];
            jVarArr[4] = jVarArr[5];
            jVarArr[7] = jVarArr[8];
            jVarArr[2] = null;
            jVarArr[5] = null;
            jVarArr[8] = null;
        }
        if (i9 == 0 && iB == 0) {
            jVarArr[3] = jVarArr[6];
            jVarArr[4] = jVarArr[7];
            jVarArr[5] = jVarArr[8];
            jVarArr[6] = null;
            jVarArr[7] = null;
            jVarArr[8] = null;
        }
        l(jVarArr);
    }

    private int a(j jVar, float f7, boolean z7, boolean z8) {
        l lVar = this.f9433a;
        if (lVar == null) {
            this.f9433a = jVar.f();
        } else if (lVar != jVar.f()) {
            throw new IllegalArgumentException("All regions must be from the same texture.");
        }
        float f8 = jVar.f9585b;
        float f9 = jVar.f9588e;
        float f10 = jVar.f9587d;
        float f11 = jVar.f9586c;
        l.b bVarG = this.f9433a.g();
        l.b bVar = l.b.Linear;
        if (bVarG == bVar || this.f9433a.i() == bVar) {
            if (z7) {
                float fY = 0.5f / this.f9433a.y();
                f8 += fY;
                f10 -= fY;
            }
            if (z8) {
                float fV = 0.5f / this.f9433a.v();
                f9 -= fV;
                f11 += fV;
            }
        }
        float[] fArr = this.f9449q;
        int i7 = this.f9450r;
        fArr[i7 + 2] = f7;
        fArr[i7 + 3] = f8;
        fArr[i7 + 4] = f9;
        fArr[i7 + 7] = f7;
        fArr[i7 + 8] = f8;
        fArr[i7 + 9] = f11;
        fArr[i7 + 12] = f7;
        fArr[i7 + 13] = f10;
        fArr[i7 + 14] = f11;
        fArr[i7 + 17] = f7;
        fArr[i7 + 18] = f10;
        fArr[i7 + 19] = f9;
        this.f9450r = i7 + 20;
        return i7;
    }

    private void l(j[] jVarArr) {
        float f7 = n.b.f9085j;
        j jVar = jVarArr[6];
        if (jVar != null) {
            this.f9434b = a(jVar, f7, false, false);
            this.f9443k = jVarArr[6].c();
            this.f9448p = jVarArr[6].b();
        }
        j jVar2 = jVarArr[7];
        if (jVar2 != null) {
            this.f9435c = a(jVar2, f7, true, false);
            this.f9445m = Math.max(this.f9445m, jVarArr[7].c());
            this.f9448p = Math.max(this.f9448p, jVarArr[7].b());
        }
        j jVar3 = jVarArr[8];
        if (jVar3 != null) {
            this.f9436d = a(jVar3, f7, false, false);
            this.f9444l = Math.max(this.f9444l, jVarArr[8].c());
            this.f9448p = Math.max(this.f9448p, jVarArr[8].b());
        }
        j jVar4 = jVarArr[3];
        if (jVar4 != null) {
            this.f9437e = a(jVar4, f7, false, true);
            this.f9443k = Math.max(this.f9443k, jVarArr[3].c());
            this.f9446n = Math.max(this.f9446n, jVarArr[3].b());
        }
        j jVar5 = jVarArr[4];
        if (jVar5 != null) {
            this.f9438f = a(jVar5, f7, true, true);
            this.f9445m = Math.max(this.f9445m, jVarArr[4].c());
            this.f9446n = Math.max(this.f9446n, jVarArr[4].b());
        }
        j jVar6 = jVarArr[5];
        if (jVar6 != null) {
            this.f9439g = a(jVar6, f7, false, true);
            this.f9444l = Math.max(this.f9444l, jVarArr[5].c());
            this.f9446n = Math.max(this.f9446n, jVarArr[5].b());
        }
        j jVar7 = jVarArr[0];
        if (jVar7 != null) {
            this.f9440h = a(jVar7, f7, false, false);
            this.f9443k = Math.max(this.f9443k, jVarArr[0].c());
            this.f9447o = Math.max(this.f9447o, jVarArr[0].b());
        }
        j jVar8 = jVarArr[1];
        if (jVar8 != null) {
            this.f9441i = a(jVar8, f7, true, false);
            this.f9445m = Math.max(this.f9445m, jVarArr[1].c());
            this.f9447o = Math.max(this.f9447o, jVarArr[1].b());
        }
        j jVar9 = jVarArr[2];
        if (jVar9 != null) {
            this.f9442j = a(jVar9, f7, false, false);
            this.f9444l = Math.max(this.f9444l, jVarArr[2].c());
            this.f9447o = Math.max(this.f9447o, jVarArr[2].b());
        }
        int i7 = this.f9450r;
        float[] fArr = this.f9449q;
        if (i7 < fArr.length) {
            float[] fArr2 = new float[i7];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            this.f9449q = fArr2;
        }
    }

    public float b() {
        return this.f9448p;
    }

    public float c() {
        return this.f9443k;
    }

    public float d() {
        float f7 = this.f9455w;
        return f7 == -1.0f ? b() : f7;
    }

    public float e() {
        float f7 = this.f9452t;
        return f7 == -1.0f ? c() : f7;
    }

    public float f() {
        float f7 = this.f9453u;
        return f7 == -1.0f ? h() : f7;
    }

    public float g() {
        float f7 = this.f9454v;
        return f7 == -1.0f ? i() : f7;
    }

    public float h() {
        return this.f9444l;
    }

    public float i() {
        return this.f9447o;
    }

    public float j() {
        return this.f9447o + this.f9446n + this.f9448p;
    }

    public float k() {
        return this.f9443k + this.f9445m + this.f9444l;
    }

    public void m(float f7, float f8, float f9, float f10) {
        this.f9452t = f7;
        this.f9453u = f8;
        this.f9454v = f9;
        this.f9455w = f10;
    }

    public c(j jVar) {
        this.f9434b = -1;
        this.f9435c = -1;
        this.f9436d = -1;
        this.f9437e = -1;
        this.f9438f = -1;
        this.f9439g = -1;
        this.f9440h = -1;
        this.f9441i = -1;
        this.f9442j = -1;
        this.f9449q = new float[SubsamplingScaleImageView.ORIENTATION_180];
        this.f9451s = new n.b(n.b.f9080e);
        this.f9452t = -1.0f;
        this.f9453u = -1.0f;
        this.f9454v = -1.0f;
        this.f9455w = -1.0f;
        l(new j[]{null, null, null, null, jVar, null, null, null, null});
    }

    public c(c cVar, n.b bVar) {
        this.f9434b = -1;
        this.f9435c = -1;
        this.f9436d = -1;
        this.f9437e = -1;
        this.f9438f = -1;
        this.f9439g = -1;
        this.f9440h = -1;
        this.f9441i = -1;
        this.f9442j = -1;
        this.f9449q = new float[SubsamplingScaleImageView.ORIENTATION_180];
        n.b bVar2 = new n.b(n.b.f9080e);
        this.f9451s = bVar2;
        this.f9452t = -1.0f;
        this.f9453u = -1.0f;
        this.f9454v = -1.0f;
        this.f9455w = -1.0f;
        this.f9433a = cVar.f9433a;
        this.f9434b = cVar.f9434b;
        this.f9435c = cVar.f9435c;
        this.f9436d = cVar.f9436d;
        this.f9437e = cVar.f9437e;
        this.f9438f = cVar.f9438f;
        this.f9439g = cVar.f9439g;
        this.f9440h = cVar.f9440h;
        this.f9441i = cVar.f9441i;
        this.f9442j = cVar.f9442j;
        this.f9443k = cVar.f9443k;
        this.f9444l = cVar.f9444l;
        this.f9445m = cVar.f9445m;
        this.f9446n = cVar.f9446n;
        this.f9447o = cVar.f9447o;
        this.f9448p = cVar.f9448p;
        this.f9452t = cVar.f9452t;
        this.f9454v = cVar.f9454v;
        this.f9455w = cVar.f9455w;
        this.f9453u = cVar.f9453u;
        float[] fArr = new float[cVar.f9449q.length];
        this.f9449q = fArr;
        float[] fArr2 = cVar.f9449q;
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        this.f9450r = cVar.f9450r;
        bVar2.e(bVar);
    }
}
