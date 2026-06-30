package v2;

/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f12343a = -1.0f;

    @Override // v2.d
    public void a(o oVar, float f7, float f8, float f9) {
        oVar.o(0.0f, f9 * f8, 180.0f, 180.0f - f7);
        double d8 = f9;
        double d9 = f8;
        oVar.m((float) (Math.sin(Math.toRadians(f7)) * d8 * d9), (float) (Math.sin(Math.toRadians(90.0f - f7)) * d8 * d9));
    }
}
