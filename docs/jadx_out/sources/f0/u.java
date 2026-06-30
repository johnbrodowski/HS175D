package f0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class u implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f8028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f8031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f8037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f8038l;

    public u() {
        this(51, 0.8f);
    }

    private void a(Object obj) {
        int iHashCode = obj.hashCode();
        int i7 = iHashCode & this.f8033g;
        Object[] objArr = this.f8028b;
        Object obj2 = objArr[i7];
        if (obj2 == null) {
            objArr[i7] = obj;
            int i8 = this.f8027a;
            this.f8027a = i8 + 1;
            if (i8 >= this.f8034h) {
                j(this.f8029c << 1);
                return;
            }
            return;
        }
        int iE = e(iHashCode);
        Object[] objArr2 = this.f8028b;
        Object obj3 = objArr2[iE];
        if (obj3 == null) {
            objArr2[iE] = obj;
            int i9 = this.f8027a;
            this.f8027a = i9 + 1;
            if (i9 >= this.f8034h) {
                j(this.f8029c << 1);
                return;
            }
            return;
        }
        int iF = f(iHashCode);
        Object[] objArr3 = this.f8028b;
        Object obj4 = objArr3[iF];
        if (obj4 != null) {
            h(obj, i7, obj2, iE, obj3, iF, obj4);
            return;
        }
        objArr3[iF] = obj;
        int i10 = this.f8027a;
        this.f8027a = i10 + 1;
        if (i10 >= this.f8034h) {
            j(this.f8029c << 1);
        }
    }

    private void b(Object obj) {
        int i7 = this.f8030d;
        if (i7 == this.f8035i) {
            j(this.f8029c << 1);
            a(obj);
        } else {
            this.f8028b[this.f8029c + i7] = obj;
            this.f8030d = i7 + 1;
            this.f8027a++;
        }
    }

    private Object d(Object obj) {
        Object[] objArr = this.f8028b;
        int i7 = this.f8029c;
        int i8 = this.f8030d + i7;
        while (i7 < i8) {
            if (obj.equals(objArr[i7])) {
                return objArr[i7];
            }
            i7++;
        }
        return null;
    }

    private int e(int i7) {
        int i8 = i7 * (-1262997959);
        return (i8 ^ (i8 >>> this.f8032f)) & this.f8033g;
    }

    private int f(int i7) {
        int i8 = i7 * (-825114047);
        return (i8 ^ (i8 >>> this.f8032f)) & this.f8033g;
    }

    private void h(Object obj, int i7, Object obj2, int i8, Object obj3, int i9, Object obj4) {
        Object[] objArr = this.f8028b;
        int i10 = this.f8033g;
        int i11 = this.f8036j;
        int i12 = 0;
        while (true) {
            int iE = a0.d.e(2);
            if (iE == 0) {
                objArr[i7] = obj;
                obj = obj2;
            } else if (iE != 1) {
                objArr[i9] = obj;
                obj = obj4;
            } else {
                objArr[i8] = obj;
                obj = obj3;
            }
            int iHashCode = obj.hashCode();
            int i13 = iHashCode & i10;
            Object obj5 = objArr[i13];
            if (obj5 == null) {
                objArr[i13] = obj;
                int i14 = this.f8027a;
                this.f8027a = i14 + 1;
                if (i14 >= this.f8034h) {
                    j(this.f8029c << 1);
                    return;
                }
                return;
            }
            int iE2 = e(iHashCode);
            Object obj6 = objArr[iE2];
            if (obj6 == null) {
                objArr[iE2] = obj;
                int i15 = this.f8027a;
                this.f8027a = i15 + 1;
                if (i15 >= this.f8034h) {
                    j(this.f8029c << 1);
                    return;
                }
                return;
            }
            int iF = f(iHashCode);
            obj4 = objArr[iF];
            if (obj4 == null) {
                objArr[iF] = obj;
                int i16 = this.f8027a;
                this.f8027a = i16 + 1;
                if (i16 >= this.f8034h) {
                    j(this.f8029c << 1);
                    return;
                }
                return;
            }
            i12++;
            if (i12 == i11) {
                b(obj);
                return;
            }
            i9 = iF;
            i7 = i13;
            obj2 = obj5;
            i8 = iE2;
            obj3 = obj6;
        }
    }

    private void j(int i7) {
        int i8 = this.f8029c + this.f8030d;
        this.f8029c = i7;
        this.f8034h = (int) (i7 * this.f8031e);
        this.f8033g = i7 - 1;
        this.f8032f = 31 - Integer.numberOfTrailingZeros(i7);
        double d8 = i7;
        this.f8035i = Math.max(3, ((int) Math.ceil(Math.log(d8))) * 2);
        this.f8036j = Math.max(Math.min(i7, 8), ((int) Math.sqrt(d8)) / 8);
        Object[] objArr = this.f8028b;
        this.f8028b = new Object[i7 + this.f8035i];
        int i9 = this.f8027a;
        this.f8027a = 0;
        this.f8030d = 0;
        if (i9 > 0) {
            for (int i10 = 0; i10 < i8; i10++) {
                Object obj = objArr[i10];
                if (obj != null) {
                    a(obj);
                }
            }
        }
    }

    public boolean add(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        Object[] objArr = this.f8028b;
        int iHashCode = obj.hashCode();
        int i7 = iHashCode & this.f8033g;
        Object obj2 = objArr[i7];
        if (obj.equals(obj2)) {
            return false;
        }
        int iE = e(iHashCode);
        Object obj3 = objArr[iE];
        if (obj.equals(obj3)) {
            return false;
        }
        int iF = f(iHashCode);
        Object obj4 = objArr[iF];
        if (obj.equals(obj4)) {
            return false;
        }
        int i8 = this.f8029c;
        int i9 = this.f8030d + i8;
        while (i8 < i9) {
            if (obj.equals(objArr[i8])) {
                return false;
            }
            i8++;
        }
        if (obj2 == null) {
            objArr[i7] = obj;
            int i10 = this.f8027a;
            this.f8027a = i10 + 1;
            if (i10 >= this.f8034h) {
                j(this.f8029c << 1);
            }
            return true;
        }
        if (obj3 == null) {
            objArr[iE] = obj;
            int i11 = this.f8027a;
            this.f8027a = i11 + 1;
            if (i11 >= this.f8034h) {
                j(this.f8029c << 1);
            }
            return true;
        }
        if (obj4 != null) {
            h(obj, i7, obj2, iE, obj3, iF, obj4);
            return true;
        }
        objArr[iF] = obj;
        int i12 = this.f8027a;
        this.f8027a = i12 + 1;
        if (i12 >= this.f8034h) {
            j(this.f8029c << 1);
        }
        return true;
    }

    public void c(int i7) {
        if (this.f8029c <= i7) {
            clear();
        } else {
            this.f8027a = 0;
            j(i7);
        }
    }

    public void clear() {
        if (this.f8027a == 0) {
            return;
        }
        Object[] objArr = this.f8028b;
        int i7 = this.f8029c + this.f8030d;
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                this.f8027a = 0;
                this.f8030d = 0;
                return;
            } else {
                objArr[i8] = null;
                i7 = i8;
            }
        }
    }

    public boolean contains(Object obj) {
        int iHashCode = obj.hashCode();
        if (obj.equals(this.f8028b[this.f8033g & iHashCode])) {
            return true;
        }
        if (obj.equals(this.f8028b[e(iHashCode)])) {
            return true;
        }
        return obj.equals(this.f8028b[f(iHashCode)]) || d(obj) != null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (uVar.f8027a != this.f8027a) {
            return false;
        }
        Object[] objArr = this.f8028b;
        int i7 = this.f8029c + this.f8030d;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj2 = objArr[i8];
            if (obj2 != null && !uVar.contains(obj2)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a iterator() {
        if (d.f7871a) {
            return new a(this);
        }
        if (this.f8037k == null) {
            this.f8037k = new a(this);
            this.f8038l = new a(this);
        }
        a aVar = this.f8037k;
        if (aVar.f8043e) {
            this.f8038l.c();
            a aVar2 = this.f8038l;
            aVar2.f8043e = true;
            this.f8037k.f8043e = false;
            return aVar2;
        }
        aVar.c();
        a aVar3 = this.f8037k;
        aVar3.f8043e = true;
        this.f8038l.f8043e = false;
        return aVar3;
    }

    public int hashCode() {
        int i7 = this.f8029c + this.f8030d;
        int iHashCode = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj = this.f8028b[i8];
            if (obj != null) {
                iHashCode += obj.hashCode();
            }
        }
        return iHashCode;
    }

    void i(int i7) {
        int i8 = this.f8030d - 1;
        this.f8030d = i8;
        int i9 = this.f8029c + i8;
        if (i7 < i9) {
            Object[] objArr = this.f8028b;
            objArr[i7] = objArr[i9];
            objArr[i9] = null;
        }
    }

    public String k(String str) {
        int i7;
        if (this.f8027a == 0) {
            return "";
        }
        f0 f0Var = new f0(32);
        Object[] objArr = this.f8028b;
        int length = objArr.length;
        while (true) {
            i7 = length - 1;
            if (length > 0) {
                Object obj = objArr[i7];
                if (obj != null) {
                    f0Var.m(obj);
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
                return f0Var.toString();
            }
            Object obj2 = objArr[i8];
            if (obj2 != null) {
                f0Var.n(str);
                f0Var.m(obj2);
            }
            i7 = i8;
        }
    }

    public String toString() {
        return '{' + k(", ") + '}';
    }

    public u(int i7) {
        this(i7, 0.8f);
    }

    public u(int i7, float f7) {
        if (f7 > 0.0f) {
            this.f8031e = f7;
            if (i7 >= 0) {
                int iD = a0.d.d((int) Math.ceil(i7 / f7));
                if (iD <= 1073741824) {
                    this.f8029c = iD;
                    this.f8034h = (int) (iD * f7);
                    this.f8033g = iD - 1;
                    this.f8032f = 31 - Integer.numberOfTrailingZeros(iD);
                    this.f8035i = Math.max(3, ((int) Math.ceil(Math.log(this.f8029c))) * 2);
                    this.f8036j = Math.max(Math.min(this.f8029c, 8), ((int) Math.sqrt(this.f8029c)) / 8);
                    this.f8028b = new Object[this.f8029c + this.f8035i];
                    return;
                }
                throw new IllegalArgumentException("initialCapacity is too large: " + iD);
            }
            throw new IllegalArgumentException("initialCapacity must be >= 0: " + i7);
        }
        throw new IllegalArgumentException("loadFactor must be > 0: " + f7);
    }

    public static class a implements Iterable, Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u f8040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f8043e = true;

        public a(u uVar) {
            this.f8040b = uVar;
            c();
        }

        private void a() {
            int i7;
            this.f8039a = false;
            u uVar = this.f8040b;
            Object[] objArr = uVar.f8028b;
            int i8 = uVar.f8029c + uVar.f8030d;
            do {
                i7 = this.f8041c + 1;
                this.f8041c = i7;
                if (i7 >= i8) {
                    return;
                }
            } while (objArr[i7] == null);
            this.f8039a = true;
        }

        public void c() {
            this.f8042d = -1;
            this.f8041c = -1;
            a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f8043e) {
                return this.f8039a;
            }
            throw new j("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f8039a) {
                throw new NoSuchElementException();
            }
            if (!this.f8043e) {
                throw new j("#iterator() cannot be used nested.");
            }
            Object[] objArr = this.f8040b.f8028b;
            int i7 = this.f8041c;
            Object obj = objArr[i7];
            this.f8042d = i7;
            a();
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i7 = this.f8042d;
            if (i7 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            u uVar = this.f8040b;
            if (i7 >= uVar.f8029c) {
                uVar.i(i7);
                this.f8041c = this.f8042d - 1;
                a();
            } else {
                uVar.f8028b[i7] = null;
            }
            this.f8042d = -1;
            u uVar2 = this.f8040b;
            uVar2.f8027a--;
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a iterator() {
            return this;
        }
    }
}
