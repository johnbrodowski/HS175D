package f0;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f7865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7867c;

    public b0() {
        this(true, 16);
    }

    public void a(short s7) {
        short[] sArrE = this.f7865a;
        int i7 = this.f7866b;
        if (i7 == sArrE.length) {
            sArrE = e(Math.max(8, (int) (i7 * 1.75f)));
        }
        int i8 = this.f7866b;
        this.f7866b = i8 + 1;
        sArrE[i8] = s7;
    }

    public void b() {
        this.f7866b = 0;
    }

    public short[] c(int i7) {
        if (i7 >= 0) {
            int i8 = this.f7866b + i7;
            if (i8 > this.f7865a.length) {
                e(Math.max(8, i8));
            }
            return this.f7865a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i7);
    }

    public short d(int i7) {
        int i8 = this.f7866b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i7 + " >= " + this.f7866b);
        }
        short[] sArr = this.f7865a;
        short s7 = sArr[i7];
        int i9 = i8 - 1;
        this.f7866b = i9;
        if (this.f7867c) {
            System.arraycopy(sArr, i7 + 1, sArr, i7, i9 - i7);
        } else {
            sArr[i7] = sArr[i9];
        }
        return s7;
    }

    protected short[] e(int i7) {
        short[] sArr = new short[i7];
        System.arraycopy(this.f7865a, 0, sArr, 0, Math.min(this.f7866b, i7));
        this.f7865a = sArr;
        return sArr;
    }

    public boolean equals(Object obj) {
        int i7;
        if (obj == this) {
            return true;
        }
        if (!this.f7867c || !(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (!b0Var.f7867c || (i7 = this.f7866b) != b0Var.f7866b) {
            return false;
        }
        short[] sArr = this.f7865a;
        short[] sArr2 = b0Var.f7865a;
        for (int i8 = 0; i8 < i7; i8++) {
            if (sArr[i8] != sArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public short[] f() {
        int i7 = this.f7866b;
        short[] sArr = new short[i7];
        System.arraycopy(this.f7865a, 0, sArr, 0, i7);
        return sArr;
    }

    public int hashCode() {
        if (!this.f7867c) {
            return super.hashCode();
        }
        short[] sArr = this.f7865a;
        int i7 = this.f7866b;
        int i8 = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            i8 = (i8 * 31) + sArr[i9];
        }
        return i8;
    }

    public String toString() {
        if (this.f7866b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        short[] sArr = this.f7865a;
        f0 f0Var = new f0(32);
        f0Var.append('[');
        f0Var.d(sArr[0]);
        for (int i7 = 1; i7 < this.f7866b; i7++) {
            f0Var.n(", ");
            f0Var.d(sArr[i7]);
        }
        f0Var.append(']');
        return f0Var.toString();
    }

    public b0(boolean z7, int i7) {
        this.f7867c = z7;
        this.f7865a = new short[i7];
    }
}
