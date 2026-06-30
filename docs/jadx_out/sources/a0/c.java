package a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f38a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f39b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f40c = new h();

    public static boolean a(float[] fArr, int i7, int i8) {
        if (i8 <= 2) {
            return false;
        }
        int i9 = i8 + i7;
        int i10 = i9 - 2;
        float f7 = fArr[i10];
        float f8 = fArr[i9 - 1];
        float f9 = 0.0f;
        while (i7 <= i10) {
            float f10 = fArr[i7];
            float f11 = fArr[i7 + 1];
            f9 += (f7 * f11) - (f8 * f10);
            i7 += 2;
            f7 = f10;
            f8 = f11;
        }
        return f9 < 0.0f;
    }
}
