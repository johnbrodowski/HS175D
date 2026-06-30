package f0;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f7886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7888c;

    public g(int i7) {
        this(true, i7);
    }

    public void a(float f7) {
        float[] fArrD = this.f7886a;
        int i7 = this.f7887b;
        if (i7 == fArrD.length) {
            fArrD = d(Math.max(8, (int) (i7 * 1.75f)));
        }
        int i8 = this.f7887b;
        this.f7887b = i8 + 1;
        fArrD[i8] = f7;
    }

    public void b() {
        this.f7887b = 0;
    }

    public float c(int i7) {
        if (i7 < this.f7887b) {
            return this.f7886a[i7];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i7 + " >= " + this.f7887b);
    }

    protected float[] d(int i7) {
        float[] fArr = new float[i7];
        System.arraycopy(this.f7886a, 0, fArr, 0, Math.min(this.f7887b, i7));
        this.f7886a = fArr;
        return fArr;
    }

    public boolean equals(Object obj) {
        int i7;
        if (obj == this) {
            return true;
        }
        if (!this.f7888c || !(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!gVar.f7888c || (i7 = this.f7887b) != gVar.f7887b) {
            return false;
        }
        float[] fArr = this.f7886a;
        float[] fArr2 = gVar.f7886a;
        for (int i8 = 0; i8 < i7; i8++) {
            if (fArr[i8] != fArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (!this.f7888c) {
            return super.hashCode();
        }
        float[] fArr = this.f7886a;
        int i7 = this.f7887b;
        int iFloatToIntBits = 1;
        for (int i8 = 0; i8 < i7; i8++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(fArr[i8]);
        }
        return iFloatToIntBits;
    }

    public String toString() {
        if (this.f7887b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        float[] fArr = this.f7886a;
        f0 f0Var = new f0(32);
        f0Var.append('[');
        f0Var.c(fArr[0]);
        for (int i7 = 1; i7 < this.f7887b; i7++) {
            f0Var.n(", ");
            f0Var.c(fArr[i7]);
        }
        f0Var.append(']');
        return f0Var.toString();
    }

    public g(boolean z7, int i7) {
        this.f7888c = z7;
        this.f7886a = new float[i7];
    }
}
