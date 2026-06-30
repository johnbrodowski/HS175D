package v2;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f12344a;

    public g(float f7) {
        this.f12344a = f7 - 0.001f;
    }

    @Override // v2.f
    boolean a() {
        return true;
    }

    @Override // v2.f
    public void b(float f7, float f8, float f9, o oVar) {
        float fSqrt = (float) ((((double) this.f12344a) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.f12344a, 2.0d) - Math.pow(fSqrt, 2.0d));
        oVar.n(f8 - fSqrt, ((float) (-((((double) this.f12344a) * Math.sqrt(2.0d)) - ((double) this.f12344a)))) + fSqrt2);
        oVar.m(f8, (float) (-((((double) this.f12344a) * Math.sqrt(2.0d)) - ((double) this.f12344a))));
        oVar.m(f8 + fSqrt, ((float) (-((((double) this.f12344a) * Math.sqrt(2.0d)) - ((double) this.f12344a)))) + fSqrt2);
    }
}
