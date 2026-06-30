package f0;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f7911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7913c;

    public l() {
        this(true, 16);
    }

    public void a(int i7) {
        int[] iArrE = this.f7911a;
        int i8 = this.f7912b;
        if (i8 == iArrE.length) {
            iArrE = e(Math.max(8, (int) (i8 * 1.75f)));
        }
        int i9 = this.f7912b;
        this.f7912b = i9 + 1;
        iArrE[i9] = i7;
    }

    public void b() {
        this.f7912b = 0;
    }

    public int[] c(int i7) {
        if (i7 >= 0) {
            int i8 = this.f7912b + i7;
            if (i8 > this.f7911a.length) {
                e(Math.max(8, i8));
            }
            return this.f7911a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i7);
    }

    public int d(int i7) {
        int i8 = this.f7912b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i7 + " >= " + this.f7912b);
        }
        int[] iArr = this.f7911a;
        int i9 = iArr[i7];
        int i10 = i8 - 1;
        this.f7912b = i10;
        if (this.f7913c) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, i10 - i7);
        } else {
            iArr[i7] = iArr[i10];
        }
        return i9;
    }

    protected int[] e(int i7) {
        int[] iArr = new int[i7];
        System.arraycopy(this.f7911a, 0, iArr, 0, Math.min(this.f7912b, i7));
        this.f7911a = iArr;
        return iArr;
    }

    public boolean equals(Object obj) {
        int i7;
        if (obj == this) {
            return true;
        }
        if (!this.f7913c || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!lVar.f7913c || (i7 = this.f7912b) != lVar.f7912b) {
            return false;
        }
        int[] iArr = this.f7911a;
        int[] iArr2 = lVar.f7911a;
        for (int i8 = 0; i8 < i7; i8++) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (!this.f7913c) {
            return super.hashCode();
        }
        int[] iArr = this.f7911a;
        int i7 = this.f7912b;
        int i8 = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        return i8;
    }

    public String toString() {
        if (this.f7912b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        int[] iArr = this.f7911a;
        f0 f0Var = new f0(32);
        f0Var.append('[');
        f0Var.d(iArr[0]);
        for (int i7 = 1; i7 < this.f7912b; i7++) {
            f0Var.n(", ");
            f0Var.d(iArr[i7]);
        }
        f0Var.append(']');
        return f0Var.toString();
    }

    public l(int i7) {
        this(true, i7);
    }

    public l(boolean z7, int i7) {
        this.f7913c = z7;
        this.f7911a = new int[i7];
    }
}
