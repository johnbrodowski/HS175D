package o;

import n.l;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    l f9584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f9585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f9586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f9587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f9588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f9589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f9590g;

    public j() {
    }

    public void a(boolean z7, boolean z8) {
        if (z7) {
            float f7 = this.f9585b;
            this.f9585b = this.f9587d;
            this.f9587d = f7;
        }
        if (z8) {
            float f8 = this.f9586c;
            this.f9586c = this.f9588e;
            this.f9588e = f8;
        }
    }

    public int b() {
        return this.f9590g;
    }

    public int c() {
        return this.f9589f;
    }

    public int d() {
        return Math.round(this.f9585b * this.f9584a.y());
    }

    public int e() {
        return Math.round(this.f9586c * this.f9584a.v());
    }

    public l f() {
        return this.f9584a;
    }

    public void g(float f7, float f8, float f9, float f10) {
        int iY = this.f9584a.y();
        int iV = this.f9584a.v();
        float f11 = iY;
        this.f9589f = Math.round(Math.abs(f9 - f7) * f11);
        float f12 = iV;
        int iRound = Math.round(Math.abs(f10 - f8) * f12);
        this.f9590g = iRound;
        if (this.f9589f == 1 && iRound == 1) {
            float f13 = 0.25f / f11;
            f7 += f13;
            f9 -= f13;
            float f14 = 0.25f / f12;
            f8 += f14;
            f10 -= f14;
        }
        this.f9585b = f7;
        this.f9586c = f8;
        this.f9587d = f9;
        this.f9588e = f10;
    }

    public void h(int i7, int i8, int i9, int i10) {
        float fY = 1.0f / this.f9584a.y();
        float fV = 1.0f / this.f9584a.v();
        g(i7 * fY, i8 * fV, (i7 + i9) * fY, (i8 + i10) * fV);
        this.f9589f = Math.abs(i9);
        this.f9590g = Math.abs(i10);
    }

    public void i(j jVar) {
        this.f9584a = jVar.f9584a;
        g(jVar.f9585b, jVar.f9586c, jVar.f9587d, jVar.f9588e);
    }

    public void j(j jVar, int i7, int i8, int i9, int i10) {
        this.f9584a = jVar.f9584a;
        h(jVar.d() + i7, jVar.e() + i8, i9, i10);
    }

    public j(l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("texture cannot be null.");
        }
        this.f9584a = lVar;
        h(0, 0, lVar.y(), lVar.v());
    }

    public j(l lVar, int i7, int i8, int i9, int i10) {
        this.f9584a = lVar;
        h(i7, i8, i9, i10);
    }

    public j(j jVar, int i7, int i8, int i9, int i10) {
        j(jVar, i7, i8, i9, i10);
    }
}
