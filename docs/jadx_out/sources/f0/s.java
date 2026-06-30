package f0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class s implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f7981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f7982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f7983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f7984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7988i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7989j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7990k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f7991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a f7992m;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f7994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7995b;

        public String toString() {
            return this.f7994a + "=" + this.f7995b;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s f7997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7999d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f8000e = true;

        public c(s sVar) {
            this.f7997b = sVar;
            b();
        }

        void a() {
            int i7;
            this.f7996a = false;
            s sVar = this.f7997b;
            Object[] objArr = sVar.f7981b;
            int i8 = sVar.f7983d + sVar.f7984e;
            do {
                i7 = this.f7998c + 1;
                this.f7998c = i7;
                if (i7 >= i8) {
                    return;
                }
            } while (objArr[i7] == null);
            this.f7996a = true;
        }

        public void b() {
            this.f7999d = -1;
            this.f7998c = -1;
            a();
        }

        public void remove() {
            int i7 = this.f7999d;
            if (i7 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            s sVar = this.f7997b;
            if (i7 >= sVar.f7983d) {
                sVar.m(i7);
                this.f7998c = this.f7999d - 1;
                a();
            } else {
                sVar.f7981b[i7] = null;
            }
            this.f7999d = -1;
            s sVar2 = this.f7997b;
            sVar2.f7980a--;
        }
    }

    public s() {
        this(51, 0.8f);
    }

    private boolean b(Object obj) {
        Object[] objArr = this.f7981b;
        int i7 = this.f7983d;
        int i8 = this.f7984e + i7;
        while (i7 < i8) {
            if (obj.equals(objArr[i7])) {
                return true;
            }
            i7++;
        }
        return false;
    }

    private int e(Object obj, int i7) {
        Object[] objArr = this.f7981b;
        int i8 = this.f7983d;
        int i9 = this.f7984e + i8;
        while (i8 < i9) {
            if (obj.equals(objArr[i8])) {
                return this.f7982c[i8];
            }
            i8++;
        }
        return i7;
    }

    private int f(int i7) {
        int i8 = i7 * (-1262997959);
        return (i8 ^ (i8 >>> this.f7986g)) & this.f7987h;
    }

    private int g(int i7) {
        int i8 = i7 * (-825114047);
        return (i8 ^ (i8 >>> this.f7986g)) & this.f7987h;
    }

    private void i(Object obj, int i7, int i8, Object obj2, int i9, Object obj3, int i10, Object obj4) {
        Object[] objArr = this.f7981b;
        int[] iArr = this.f7982c;
        int i11 = this.f7987h;
        int i12 = this.f7990k;
        int i13 = i7;
        int i14 = i8;
        Object obj5 = obj2;
        int i15 = i9;
        Object obj6 = obj3;
        int i16 = i10;
        Object obj7 = obj4;
        int i17 = 0;
        Object obj8 = obj;
        while (true) {
            int iE = a0.d.e(2);
            if (iE == 0) {
                int i18 = iArr[i14];
                objArr[i14] = obj8;
                iArr[i14] = i13;
                obj8 = obj5;
                i13 = i18;
            } else if (iE != 1) {
                int i19 = iArr[i16];
                objArr[i16] = obj8;
                iArr[i16] = i13;
                i13 = i19;
                obj8 = obj7;
            } else {
                int i20 = iArr[i15];
                objArr[i15] = obj8;
                iArr[i15] = i13;
                i13 = i20;
                obj8 = obj6;
            }
            int iHashCode = obj8.hashCode();
            int i21 = iHashCode & i11;
            Object obj9 = objArr[i21];
            if (obj9 == null) {
                objArr[i21] = obj8;
                iArr[i21] = i13;
                int i22 = this.f7980a;
                this.f7980a = i22 + 1;
                if (i22 >= this.f7988i) {
                    n(this.f7983d << 1);
                    return;
                }
                return;
            }
            int iF = f(iHashCode);
            Object obj10 = objArr[iF];
            if (obj10 == null) {
                objArr[iF] = obj8;
                iArr[iF] = i13;
                int i23 = this.f7980a;
                this.f7980a = i23 + 1;
                if (i23 >= this.f7988i) {
                    n(this.f7983d << 1);
                    return;
                }
                return;
            }
            int iG = g(iHashCode);
            obj7 = objArr[iG];
            if (obj7 == null) {
                objArr[iG] = obj8;
                iArr[iG] = i13;
                int i24 = this.f7980a;
                this.f7980a = i24 + 1;
                if (i24 >= this.f7988i) {
                    n(this.f7983d << 1);
                    return;
                }
                return;
            }
            i17++;
            if (i17 == i12) {
                l(obj8, i13);
                return;
            }
            i16 = iG;
            i14 = i21;
            obj5 = obj9;
            i15 = iF;
            obj6 = obj10;
        }
    }

    private void k(Object obj, int i7) {
        int iHashCode = obj.hashCode();
        int i8 = iHashCode & this.f7987h;
        Object[] objArr = this.f7981b;
        Object obj2 = objArr[i8];
        if (obj2 == null) {
            objArr[i8] = obj;
            this.f7982c[i8] = i7;
            int i9 = this.f7980a;
            this.f7980a = i9 + 1;
            if (i9 >= this.f7988i) {
                n(this.f7983d << 1);
                return;
            }
            return;
        }
        int iF = f(iHashCode);
        Object[] objArr2 = this.f7981b;
        Object obj3 = objArr2[iF];
        if (obj3 == null) {
            objArr2[iF] = obj;
            this.f7982c[iF] = i7;
            int i10 = this.f7980a;
            this.f7980a = i10 + 1;
            if (i10 >= this.f7988i) {
                n(this.f7983d << 1);
                return;
            }
            return;
        }
        int iG = g(iHashCode);
        Object[] objArr3 = this.f7981b;
        Object obj4 = objArr3[iG];
        if (obj4 != null) {
            i(obj, i7, i8, obj2, iF, obj3, iG, obj4);
            return;
        }
        objArr3[iG] = obj;
        this.f7982c[iG] = i7;
        int i11 = this.f7980a;
        this.f7980a = i11 + 1;
        if (i11 >= this.f7988i) {
            n(this.f7983d << 1);
        }
    }

    private void l(Object obj, int i7) {
        int i8 = this.f7984e;
        if (i8 == this.f7989j) {
            n(this.f7983d << 1);
            k(obj, i7);
            return;
        }
        int i9 = this.f7983d + i8;
        this.f7981b[i9] = obj;
        this.f7982c[i9] = i7;
        this.f7984e = i8 + 1;
        this.f7980a++;
    }

    private void n(int i7) {
        int i8 = this.f7983d + this.f7984e;
        this.f7983d = i7;
        this.f7988i = (int) (i7 * this.f7985f);
        this.f7987h = i7 - 1;
        this.f7986g = 31 - Integer.numberOfTrailingZeros(i7);
        double d8 = i7;
        this.f7989j = Math.max(3, ((int) Math.ceil(Math.log(d8))) * 2);
        this.f7990k = Math.max(Math.min(i7, 8), ((int) Math.sqrt(d8)) / 8);
        Object[] objArr = this.f7981b;
        int[] iArr = this.f7982c;
        int i9 = this.f7989j;
        this.f7981b = new Object[i7 + i9];
        this.f7982c = new int[i7 + i9];
        int i10 = this.f7980a;
        this.f7980a = 0;
        this.f7984e = 0;
        if (i10 > 0) {
            for (int i11 = 0; i11 < i8; i11++) {
                Object obj = objArr[i11];
                if (obj != null) {
                    k(obj, iArr[i11]);
                }
            }
        }
    }

    public boolean a(Object obj) {
        int iHashCode = obj.hashCode();
        if (obj.equals(this.f7981b[this.f7987h & iHashCode])) {
            return true;
        }
        if (obj.equals(this.f7981b[f(iHashCode)])) {
            return true;
        }
        if (obj.equals(this.f7981b[g(iHashCode)])) {
            return true;
        }
        return b(obj);
    }

    public a c() {
        if (d.f7871a) {
            return new a(this);
        }
        if (this.f7991l == null) {
            this.f7991l = new a(this);
            this.f7992m = new a(this);
        }
        a aVar = this.f7991l;
        if (aVar.f8000e) {
            this.f7992m.b();
            a aVar2 = this.f7992m;
            aVar2.f8000e = true;
            this.f7991l.f8000e = false;
            return aVar2;
        }
        aVar.b();
        a aVar3 = this.f7991l;
        aVar3.f8000e = true;
        this.f7992m.f8000e = false;
        return aVar3;
    }

    public void clear() {
        if (this.f7980a == 0) {
            return;
        }
        Object[] objArr = this.f7981b;
        int i7 = this.f7983d + this.f7984e;
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                this.f7980a = 0;
                this.f7984e = 0;
                return;
            } else {
                objArr[i8] = null;
                i7 = i8;
            }
        }
    }

    public int d(Object obj, int i7) {
        int iHashCode = obj.hashCode();
        int iF = this.f7987h & iHashCode;
        if (!obj.equals(this.f7981b[iF])) {
            iF = f(iHashCode);
            if (!obj.equals(this.f7981b[iF])) {
                iF = g(iHashCode);
                if (!obj.equals(this.f7981b[iF])) {
                    return e(obj, i7);
                }
            }
        }
        return this.f7982c[iF];
    }

    public boolean equals(Object obj) {
        int iD;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (sVar.f7980a != this.f7980a) {
            return false;
        }
        Object[] objArr = this.f7981b;
        int[] iArr = this.f7982c;
        int i7 = this.f7983d + this.f7984e;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj2 = objArr[i8];
            if (obj2 != null && (((iD = sVar.d(obj2, 0)) == 0 && !sVar.a(obj2)) || iD != iArr[i8])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a iterator() {
        return c();
    }

    public int hashCode() {
        Object[] objArr = this.f7981b;
        int[] iArr = this.f7982c;
        int i7 = this.f7983d + this.f7984e;
        int iHashCode = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj = objArr[i8];
            if (obj != null) {
                iHashCode = iHashCode + (obj.hashCode() * 31) + iArr[i8];
            }
        }
        return iHashCode;
    }

    public void j(Object obj, int i7) {
        if (obj == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        Object[] objArr = this.f7981b;
        int iHashCode = obj.hashCode();
        int i8 = iHashCode & this.f7987h;
        Object obj2 = objArr[i8];
        if (obj.equals(obj2)) {
            this.f7982c[i8] = i7;
            return;
        }
        int iF = f(iHashCode);
        Object obj3 = objArr[iF];
        if (obj.equals(obj3)) {
            this.f7982c[iF] = i7;
            return;
        }
        int iG = g(iHashCode);
        Object obj4 = objArr[iG];
        if (obj.equals(obj4)) {
            this.f7982c[iG] = i7;
            return;
        }
        int i9 = this.f7983d;
        int i10 = this.f7984e + i9;
        while (i9 < i10) {
            if (obj.equals(objArr[i9])) {
                this.f7982c[i9] = i7;
                return;
            }
            i9++;
        }
        if (obj2 == null) {
            objArr[i8] = obj;
            this.f7982c[i8] = i7;
            int i11 = this.f7980a;
            this.f7980a = i11 + 1;
            if (i11 >= this.f7988i) {
                n(this.f7983d << 1);
                return;
            }
            return;
        }
        if (obj3 == null) {
            objArr[iF] = obj;
            this.f7982c[iF] = i7;
            int i12 = this.f7980a;
            this.f7980a = i12 + 1;
            if (i12 >= this.f7988i) {
                n(this.f7983d << 1);
                return;
            }
            return;
        }
        if (obj4 != null) {
            i(obj, i7, i8, obj2, iF, obj3, iG, obj4);
            return;
        }
        objArr[iG] = obj;
        this.f7982c[iG] = i7;
        int i13 = this.f7980a;
        this.f7980a = i13 + 1;
        if (i13 >= this.f7988i) {
            n(this.f7983d << 1);
        }
    }

    void m(int i7) {
        int i8 = this.f7984e - 1;
        this.f7984e = i8;
        int i9 = this.f7983d + i8;
        if (i7 < i9) {
            Object[] objArr = this.f7981b;
            objArr[i7] = objArr[i9];
            int[] iArr = this.f7982c;
            iArr[i7] = iArr[i9];
            objArr[i9] = null;
        }
    }

    public String toString() {
        int i7;
        if (this.f7980a == 0) {
            return "{}";
        }
        f0 f0Var = new f0(32);
        f0Var.append('{');
        Object[] objArr = this.f7981b;
        int[] iArr = this.f7982c;
        int length = objArr.length;
        while (true) {
            i7 = length - 1;
            if (length > 0) {
                Object obj = objArr[i7];
                if (obj != null) {
                    f0Var.m(obj);
                    f0Var.append('=');
                    f0Var.d(iArr[i7]);
                    break;
                }
                length = i7;
            } else {
                break;
            }
        }
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                f0Var.append('}');
                return f0Var.toString();
            }
            Object obj2 = objArr[i8];
            if (obj2 != null) {
                f0Var.n(", ");
                f0Var.m(obj2);
                f0Var.append('=');
                f0Var.d(iArr[i8]);
            }
            i7 = i8;
        }
    }

    public s(int i7, float f7) {
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0: " + f7);
        }
        this.f7985f = f7;
        if (i7 < 0) {
            throw new IllegalArgumentException("initialCapacity must be >= 0: " + i7);
        }
        int iD = a0.d.d((int) Math.ceil(i7 / f7));
        if (iD > 1073741824) {
            throw new IllegalArgumentException("initialCapacity is too large: " + iD);
        }
        this.f7983d = iD;
        this.f7988i = (int) (iD * f7);
        this.f7987h = iD - 1;
        this.f7986g = 31 - Integer.numberOfTrailingZeros(iD);
        this.f7989j = Math.max(3, ((int) Math.ceil(Math.log(this.f7983d))) * 2);
        this.f7990k = Math.max(Math.min(this.f7983d, 8), ((int) Math.sqrt(this.f7983d)) / 8);
        Object[] objArr = new Object[this.f7983d + this.f7989j];
        this.f7981b = objArr;
        this.f7982c = new int[objArr.length];
    }

    public static class a extends c implements Iterable, Iterator {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private b f7993f;

        public a(s sVar) {
            super(sVar);
            this.f7993f = new b();
        }

        @Override // f0.s.c
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b next() {
            if (!this.f7996a) {
                throw new NoSuchElementException();
            }
            if (!this.f8000e) {
                throw new j("#iterator() cannot be used nested.");
            }
            s sVar = this.f7997b;
            Object[] objArr = sVar.f7981b;
            b bVar = this.f7993f;
            int i7 = this.f7998c;
            bVar.f7994a = objArr[i7];
            bVar.f7995b = sVar.f7982c[i7];
            this.f7999d = i7;
            a();
            return this.f7993f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f8000e) {
                return this.f7996a;
            }
            throw new j("#iterator() cannot be used nested.");
        }

        @Override // f0.s.c, java.util.Iterator
        public void remove() {
            super.remove();
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a iterator() {
            return this;
        }
    }
}
