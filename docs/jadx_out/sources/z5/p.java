package z5;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final float f13302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f13303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f13304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f13305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object[] f13306e;

    public p() {
        this(16, 0.75f);
    }

    static int c(int i7) {
        int i8 = i7 * (-1640531527);
        return i8 ^ (i8 >>> 16);
    }

    public boolean a(Object obj) {
        Object obj2;
        Object[] objArr = this.f13306e;
        int i7 = this.f13303b;
        int iC = c(obj.hashCode()) & i7;
        Object obj3 = objArr[iC];
        if (obj3 != null) {
            if (obj3.equals(obj)) {
                return false;
            }
            do {
                iC = (iC + 1) & i7;
                obj2 = objArr[iC];
                if (obj2 == null) {
                }
            } while (!obj2.equals(obj));
            return false;
        }
        objArr[iC] = obj;
        int i8 = this.f13304c + 1;
        this.f13304c = i8;
        if (i8 >= this.f13305d) {
            d();
        }
        return true;
    }

    public Object[] b() {
        return this.f13306e;
    }

    void d() {
        Object obj;
        Object[] objArr = this.f13306e;
        int length = objArr.length;
        int i7 = length << 1;
        int i8 = i7 - 1;
        Object[] objArr2 = new Object[i7];
        int i9 = this.f13304c;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                this.f13303b = i8;
                this.f13305d = (int) (i7 * this.f13302a);
                this.f13306e = objArr2;
                return;
            }
            do {
                length--;
                obj = objArr[length];
            } while (obj == null);
            int iC = c(obj.hashCode()) & i8;
            if (objArr2[iC] != null) {
                do {
                    iC = (iC + 1) & i8;
                } while (objArr2[iC] != null);
            }
            objArr2[iC] = objArr[length];
            i9 = i10;
        }
    }

    public boolean e(Object obj) {
        Object obj2;
        Object[] objArr = this.f13306e;
        int i7 = this.f13303b;
        int iC = c(obj.hashCode()) & i7;
        Object obj3 = objArr[iC];
        if (obj3 == null) {
            return false;
        }
        if (obj3.equals(obj)) {
            return f(iC, objArr, i7);
        }
        do {
            iC = (iC + 1) & i7;
            obj2 = objArr[iC];
            if (obj2 == null) {
                return false;
            }
        } while (!obj2.equals(obj));
        return f(iC, objArr, i7);
    }

    boolean f(int i7, Object[] objArr, int i8) {
        int i9;
        Object obj;
        this.f13304c--;
        while (true) {
            int i10 = i7 + 1;
            while (true) {
                i9 = i10 & i8;
                obj = objArr[i9];
                if (obj == null) {
                    objArr[i7] = null;
                    return true;
                }
                int iC = c(obj.hashCode()) & i8;
                if (i7 <= i9) {
                    if (i7 >= iC || iC > i9) {
                        break;
                    }
                    i10 = i9 + 1;
                } else if (i7 < iC || iC <= i9) {
                    i10 = i9 + 1;
                }
            }
            objArr[i7] = obj;
            i7 = i9;
        }
    }

    public p(int i7, float f7) {
        this.f13302a = f7;
        int iA = q.a(i7);
        this.f13303b = iA - 1;
        this.f13305d = (int) (f7 * iA);
        this.f13306e = new Object[iA];
    }
}
