package o;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final float[] f9516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float[] f9517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final short[] f9518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final j f9519d;

    public f(j jVar, float[] fArr, short[] sArr) {
        this.f9519d = jVar;
        this.f9517b = fArr;
        this.f9518c = sArr;
        float[] fArr2 = new float[fArr.length];
        this.f9516a = fArr2;
        float f7 = jVar.f9585b;
        float f8 = jVar.f9586c;
        float f9 = jVar.f9587d - f7;
        float f10 = jVar.f9588e - f8;
        int i7 = jVar.f9589f;
        int i8 = jVar.f9590g;
        int length = fArr.length;
        for (int i9 = 0; i9 < length; i9 += 2) {
            fArr2[i9] = ((fArr[i9] / i7) * f9) + f7;
            int i10 = i9 + 1;
            fArr2[i10] = ((1.0f - (fArr[i10] / i8)) * f10) + f8;
        }
    }
}
