package j2;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f8610a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f8611b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f8612c = new Matrix();

    public Matrix a(float f7, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f8610a);
        matrix2.getValues(this.f8611b);
        for (int i7 = 0; i7 < 9; i7++) {
            float[] fArr = this.f8611b;
            float f8 = fArr[i7];
            float f9 = this.f8610a[i7];
            fArr[i7] = f9 + ((f8 - f9) * f7);
        }
        this.f8612c.setValues(this.f8611b);
        return this.f8612c;
    }
}
