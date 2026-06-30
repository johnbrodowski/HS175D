package f0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class t implements Iterable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final Object f8001r = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f8003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f8004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f8006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f8007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    a f8013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    a f8014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    e f8015n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    e f8016o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    c f8017p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    c f8018q;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f8021b;

        public String toString() {
            return this.f8020a + "=" + this.f8021b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class d implements Iterable, Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final t f8023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8024c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8025d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f8026e = true;

        public d(t tVar) {
            this.f8023b = tVar;
            b();
        }

        void a() {
            int i7;
            this.f8022a = false;
            t tVar = this.f8023b;
            Object[] objArr = tVar.f8003b;
            int i8 = tVar.f8005d + tVar.f8006e;
            do {
                i7 = this.f8024c + 1;
                this.f8024c = i7;
                if (i7 >= i8) {
                    return;
                }
            } while (objArr[i7] == null);
            this.f8022a = true;
        }

        public void b() {
            this.f8025d = -1;
            this.f8024c = -1;
            a();
        }

        public void remove() {
            int i7 = this.f8025d;
            if (i7 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            t tVar = this.f8023b;
            if (i7 >= tVar.f8005d) {
                tVar.q(i7);
                this.f8024c = this.f8025d - 1;
                a();
            } else {
                tVar.f8003b[i7] = null;
                tVar.f8004c[i7] = null;
            }
            this.f8025d = -1;
            t tVar2 = this.f8023b;
            tVar2.f8002a--;
        }
    }

    public t() {
        this(51, 0.8f);
    }

    private boolean b(Object obj) {
        Object[] objArr = this.f8003b;
        int i7 = this.f8005d;
        int i8 = this.f8006e + i7;
        while (i7 < i8) {
            if (obj.equals(objArr[i7])) {
                return true;
            }
            i7++;
        }
        return false;
    }

    private Object f(Object obj, Object obj2) {
        Object[] objArr = this.f8003b;
        int i7 = this.f8005d;
        int i8 = this.f8006e + i7;
        while (i7 < i8) {
            if (obj.equals(objArr[i7])) {
                return this.f8004c[i7];
            }
            i7++;
        }
        return obj2;
    }

    private int g(int i7) {
        int i8 = i7 * (-1262997959);
        return (i8 ^ (i8 >>> this.f8008g)) & this.f8009h;
    }

    private int h(int i7) {
        int i8 = i7 * (-825114047);
        return (i8 ^ (i8 >>> this.f8008g)) & this.f8009h;
    }

    private void k(Object obj, Object obj2, int i7, Object obj3, int i8, Object obj4, int i9, Object obj5) {
        Object[] objArr = this.f8003b;
        Object[] objArr2 = this.f8004c;
        int i10 = this.f8009h;
        int i11 = this.f8012k;
        Object obj6 = obj2;
        int i12 = i7;
        Object obj7 = obj3;
        int i13 = i8;
        Object obj8 = obj4;
        int i14 = i9;
        Object obj9 = obj5;
        int i15 = 0;
        Object obj10 = obj;
        while (true) {
            int iE = a0.d.e(2);
            if (iE == 0) {
                Object obj11 = objArr2[i12];
                objArr[i12] = obj10;
                objArr2[i12] = obj6;
                obj10 = obj7;
                obj6 = obj11;
            } else if (iE != 1) {
                Object obj12 = objArr2[i14];
                objArr[i14] = obj10;
                objArr2[i14] = obj6;
                obj6 = obj12;
                obj10 = obj9;
            } else {
                Object obj13 = objArr2[i13];
                objArr[i13] = obj10;
                objArr2[i13] = obj6;
                obj6 = obj13;
                obj10 = obj8;
            }
            int iHashCode = obj10.hashCode();
            int i16 = iHashCode & i10;
            Object obj14 = objArr[i16];
            if (obj14 == null) {
                objArr[i16] = obj10;
                objArr2[i16] = obj6;
                int i17 = this.f8002a;
                this.f8002a = i17 + 1;
                if (i17 >= this.f8010i) {
                    r(this.f8005d << 1);
                    return;
                }
                return;
            }
            int iG = g(iHashCode);
            Object obj15 = objArr[iG];
            if (obj15 == null) {
                objArr[iG] = obj10;
                objArr2[iG] = obj6;
                int i18 = this.f8002a;
                this.f8002a = i18 + 1;
                if (i18 >= this.f8010i) {
                    r(this.f8005d << 1);
                    return;
                }
                return;
            }
            int iH = h(iHashCode);
            obj9 = objArr[iH];
            if (obj9 == null) {
                objArr[iH] = obj10;
                objArr2[iH] = obj6;
                int i19 = this.f8002a;
                this.f8002a = i19 + 1;
                if (i19 >= this.f8010i) {
                    r(this.f8005d << 1);
                    return;
                }
                return;
            }
            i15++;
            if (i15 == i11) {
                n(obj10, obj6);
                return;
            }
            i14 = iH;
            i12 = i16;
            obj7 = obj14;
            i13 = iG;
            obj8 = obj15;
        }
    }

    private void m(Object obj, Object obj2) {
        int iHashCode = obj.hashCode();
        int i7 = iHashCode & this.f8009h;
        Object[] objArr = this.f8003b;
        Object obj3 = objArr[i7];
        if (obj3 == null) {
            objArr[i7] = obj;
            this.f8004c[i7] = obj2;
            int i8 = this.f8002a;
            this.f8002a = i8 + 1;
            if (i8 >= this.f8010i) {
                r(this.f8005d << 1);
                return;
            }
            return;
        }
        int iG = g(iHashCode);
        Object[] objArr2 = this.f8003b;
        Object obj4 = objArr2[iG];
        if (obj4 == null) {
            objArr2[iG] = obj;
            this.f8004c[iG] = obj2;
            int i9 = this.f8002a;
            this.f8002a = i9 + 1;
            if (i9 >= this.f8010i) {
                r(this.f8005d << 1);
                return;
            }
            return;
        }
        int iH = h(iHashCode);
        Object[] objArr3 = this.f8003b;
        Object obj5 = objArr3[iH];
        if (obj5 != null) {
            k(obj, obj2, i7, obj3, iG, obj4, iH, obj5);
            return;
        }
        objArr3[iH] = obj;
        this.f8004c[iH] = obj2;
        int i10 = this.f8002a;
        this.f8002a = i10 + 1;
        if (i10 >= this.f8010i) {
            r(this.f8005d << 1);
        }
    }

    private void n(Object obj, Object obj2) {
        int i7 = this.f8006e;
        if (i7 == this.f8011j) {
            r(this.f8005d << 1);
            m(obj, obj2);
            return;
        }
        int i8 = this.f8005d + i7;
        this.f8003b[i8] = obj;
        this.f8004c[i8] = obj2;
        this.f8006e = i7 + 1;
        this.f8002a++;
    }

    private void r(int i7) {
        int i8 = this.f8005d + this.f8006e;
        this.f8005d = i7;
        this.f8010i = (int) (i7 * this.f8007f);
        this.f8009h = i7 - 1;
        this.f8008g = 31 - Integer.numberOfTrailingZeros(i7);
        double d8 = i7;
        this.f8011j = Math.max(3, ((int) Math.ceil(Math.log(d8))) * 2);
        this.f8012k = Math.max(Math.min(i7, 8), ((int) Math.sqrt(d8)) / 8);
        Object[] objArr = this.f8003b;
        Object[] objArr2 = this.f8004c;
        int i9 = this.f8011j;
        this.f8003b = new Object[i7 + i9];
        this.f8004c = new Object[i7 + i9];
        int i10 = this.f8002a;
        this.f8002a = 0;
        this.f8006e = 0;
        if (i10 > 0) {
            for (int i11 = 0; i11 < i8; i11++) {
                Object obj = objArr[i11];
                if (obj != null) {
                    m(obj, objArr2[i11]);
                }
            }
        }
    }

    private String s(String str, boolean z7) {
        int i7;
        if (this.f8002a == 0) {
            return z7 ? "{}" : "";
        }
        f0 f0Var = new f0(32);
        if (z7) {
            f0Var.append('{');
        }
        Object[] objArr = this.f8003b;
        Object[] objArr2 = this.f8004c;
        int length = objArr.length;
        while (true) {
            i7 = length - 1;
            if (length > 0) {
                Object obj = objArr[i7];
                if (obj != null) {
                    f0Var.m(obj);
                    f0Var.append('=');
                    f0Var.m(objArr2[i7]);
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
                break;
            }
            Object obj2 = objArr[i8];
            if (obj2 != null) {
                f0Var.n(str);
                f0Var.m(obj2);
                f0Var.append('=');
                f0Var.m(objArr2[i8]);
            }
            i7 = i8;
        }
        if (z7) {
            f0Var.append('}');
        }
        return f0Var.toString();
    }

    public boolean a(Object obj) {
        int iHashCode = obj.hashCode();
        if (obj.equals(this.f8003b[this.f8009h & iHashCode])) {
            return true;
        }
        if (obj.equals(this.f8003b[g(iHashCode)])) {
            return true;
        }
        if (obj.equals(this.f8003b[h(iHashCode)])) {
            return true;
        }
        return b(obj);
    }

    public a c() {
        if (f0.d.f7871a) {
            return new a(this);
        }
        if (this.f8013l == null) {
            this.f8013l = new a(this);
            this.f8014m = new a(this);
        }
        a aVar = this.f8013l;
        if (aVar.f8026e) {
            this.f8014m.b();
            a aVar2 = this.f8014m;
            aVar2.f8026e = true;
            this.f8013l.f8026e = false;
            return aVar2;
        }
        aVar.b();
        a aVar3 = this.f8013l;
        aVar3.f8026e = true;
        this.f8014m.f8026e = false;
        return aVar3;
    }

    public void clear() {
        if (this.f8002a == 0) {
            return;
        }
        Object[] objArr = this.f8003b;
        Object[] objArr2 = this.f8004c;
        int i7 = this.f8005d + this.f8006e;
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                this.f8002a = 0;
                this.f8006e = 0;
                return;
            } else {
                objArr[i8] = null;
                objArr2[i8] = null;
                i7 = i8;
            }
        }
    }

    public Object d(Object obj) {
        int iHashCode = obj.hashCode();
        int iG = this.f8009h & iHashCode;
        if (!obj.equals(this.f8003b[iG])) {
            iG = g(iHashCode);
            if (!obj.equals(this.f8003b[iG])) {
                iG = h(iHashCode);
                if (!obj.equals(this.f8003b[iG])) {
                    return f(obj, null);
                }
            }
        }
        return this.f8004c[iG];
    }

    public Object e(Object obj, Object obj2) {
        int iHashCode = obj.hashCode();
        int iG = this.f8009h & iHashCode;
        if (!obj.equals(this.f8003b[iG])) {
            iG = g(iHashCode);
            if (!obj.equals(this.f8003b[iG])) {
                iG = h(iHashCode);
                if (!obj.equals(this.f8003b[iG])) {
                    return f(obj, obj2);
                }
            }
        }
        return this.f8004c[iG];
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (tVar.f8002a != this.f8002a) {
            return false;
        }
        Object[] objArr = this.f8003b;
        Object[] objArr2 = this.f8004c;
        int i7 = this.f8005d + this.f8006e;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj2 = objArr[i8];
            if (obj2 != null) {
                Object obj3 = objArr2[i8];
                if (obj3 == null) {
                    if (tVar.e(obj2, f8001r) != null) {
                        return false;
                    }
                } else if (!obj3.equals(tVar.d(obj2))) {
                    return false;
                }
            }
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = this.f8003b;
        Object[] objArr2 = this.f8004c;
        int i7 = this.f8005d + this.f8006e;
        int iHashCode = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj = objArr[i8];
            if (obj != null) {
                iHashCode += obj.hashCode() * 31;
                Object obj2 = objArr2[i8];
                if (obj2 != null) {
                    iHashCode += obj2.hashCode();
                }
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a iterator() {
        return c();
    }

    public c j() {
        if (f0.d.f7871a) {
            return new c(this);
        }
        if (this.f8017p == null) {
            this.f8017p = new c(this);
            this.f8018q = new c(this);
        }
        c cVar = this.f8017p;
        if (cVar.f8026e) {
            this.f8018q.b();
            c cVar2 = this.f8018q;
            cVar2.f8026e = true;
            this.f8017p.f8026e = false;
            return cVar2;
        }
        cVar.b();
        c cVar3 = this.f8017p;
        cVar3.f8026e = true;
        this.f8018q.f8026e = false;
        return cVar3;
    }

    public Object l(Object obj, Object obj2) {
        if (obj == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        Object[] objArr = this.f8003b;
        int iHashCode = obj.hashCode();
        int i7 = iHashCode & this.f8009h;
        Object obj3 = objArr[i7];
        if (obj.equals(obj3)) {
            Object[] objArr2 = this.f8004c;
            Object obj4 = objArr2[i7];
            objArr2[i7] = obj2;
            return obj4;
        }
        int iG = g(iHashCode);
        Object obj5 = objArr[iG];
        if (obj.equals(obj5)) {
            Object[] objArr3 = this.f8004c;
            Object obj6 = objArr3[iG];
            objArr3[iG] = obj2;
            return obj6;
        }
        int iH = h(iHashCode);
        Object obj7 = objArr[iH];
        if (obj.equals(obj7)) {
            Object[] objArr4 = this.f8004c;
            Object obj8 = objArr4[iH];
            objArr4[iH] = obj2;
            return obj8;
        }
        int i8 = this.f8005d;
        int i9 = this.f8006e + i8;
        while (i8 < i9) {
            if (obj.equals(objArr[i8])) {
                Object[] objArr5 = this.f8004c;
                Object obj9 = objArr5[i8];
                objArr5[i8] = obj2;
                return obj9;
            }
            i8++;
        }
        if (obj3 == null) {
            objArr[i7] = obj;
            this.f8004c[i7] = obj2;
            int i10 = this.f8002a;
            this.f8002a = i10 + 1;
            if (i10 >= this.f8010i) {
                r(this.f8005d << 1);
            }
            return null;
        }
        if (obj5 == null) {
            objArr[iG] = obj;
            this.f8004c[iG] = obj2;
            int i11 = this.f8002a;
            this.f8002a = i11 + 1;
            if (i11 >= this.f8010i) {
                r(this.f8005d << 1);
            }
            return null;
        }
        if (obj7 != null) {
            k(obj, obj2, i7, obj3, iG, obj5, iH, obj7);
            return null;
        }
        objArr[iH] = obj;
        this.f8004c[iH] = obj2;
        int i12 = this.f8002a;
        this.f8002a = i12 + 1;
        if (i12 >= this.f8010i) {
            r(this.f8005d << 1);
        }
        return null;
    }

    public Object o(Object obj) {
        int iHashCode = obj.hashCode();
        int i7 = this.f8009h & iHashCode;
        if (obj.equals(this.f8003b[i7])) {
            this.f8003b[i7] = null;
            Object[] objArr = this.f8004c;
            Object obj2 = objArr[i7];
            objArr[i7] = null;
            this.f8002a--;
            return obj2;
        }
        int iG = g(iHashCode);
        if (obj.equals(this.f8003b[iG])) {
            this.f8003b[iG] = null;
            Object[] objArr2 = this.f8004c;
            Object obj3 = objArr2[iG];
            objArr2[iG] = null;
            this.f8002a--;
            return obj3;
        }
        int iH = h(iHashCode);
        if (!obj.equals(this.f8003b[iH])) {
            return p(obj);
        }
        this.f8003b[iH] = null;
        Object[] objArr3 = this.f8004c;
        Object obj4 = objArr3[iH];
        objArr3[iH] = null;
        this.f8002a--;
        return obj4;
    }

    Object p(Object obj) {
        Object[] objArr = this.f8003b;
        int i7 = this.f8005d;
        int i8 = this.f8006e + i7;
        while (i7 < i8) {
            if (obj.equals(objArr[i7])) {
                Object obj2 = this.f8004c[i7];
                q(i7);
                this.f8002a--;
                return obj2;
            }
            i7++;
        }
        return null;
    }

    void q(int i7) {
        int i8 = this.f8006e - 1;
        this.f8006e = i8;
        int i9 = this.f8005d + i8;
        if (i7 >= i9) {
            this.f8003b[i7] = null;
            this.f8004c[i7] = null;
            return;
        }
        Object[] objArr = this.f8003b;
        objArr[i7] = objArr[i9];
        Object[] objArr2 = this.f8004c;
        objArr2[i7] = objArr2[i9];
        objArr[i9] = null;
        objArr2[i9] = null;
    }

    public e t() {
        if (f0.d.f7871a) {
            return new e(this);
        }
        if (this.f8015n == null) {
            this.f8015n = new e(this);
            this.f8016o = new e(this);
        }
        e eVar = this.f8015n;
        if (eVar.f8026e) {
            this.f8016o.b();
            e eVar2 = this.f8016o;
            eVar2.f8026e = true;
            this.f8015n.f8026e = false;
            return eVar2;
        }
        eVar.b();
        e eVar3 = this.f8015n;
        eVar3.f8026e = true;
        this.f8016o.f8026e = false;
        return eVar3;
    }

    public String toString() {
        return s(", ", true);
    }

    public t(int i7) {
        this(i7, 0.8f);
    }

    public t(int i7, float f7) {
        if (f7 > 0.0f) {
            this.f8007f = f7;
            if (i7 >= 0) {
                int iD = a0.d.d((int) Math.ceil(i7 / f7));
                if (iD <= 1073741824) {
                    this.f8005d = iD;
                    this.f8010i = (int) (iD * f7);
                    this.f8009h = iD - 1;
                    this.f8008g = 31 - Integer.numberOfTrailingZeros(iD);
                    this.f8011j = Math.max(3, ((int) Math.ceil(Math.log(this.f8005d))) * 2);
                    this.f8012k = Math.max(Math.min(this.f8005d, 8), ((int) Math.sqrt(this.f8005d)) / 8);
                    Object[] objArr = new Object[this.f8005d + this.f8011j];
                    this.f8003b = objArr;
                    this.f8004c = new Object[objArr.length];
                    return;
                }
                throw new IllegalArgumentException("initialCapacity is too large: " + iD);
            }
            throw new IllegalArgumentException("initialCapacity must be >= 0: " + i7);
        }
        throw new IllegalArgumentException("loadFactor must be > 0: " + f7);
    }

    public static class a extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        b f8019f;

        public a(t tVar) {
            super(tVar);
            this.f8019f = new b();
        }

        @Override // f0.t.d
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b next() {
            if (!this.f8022a) {
                throw new NoSuchElementException();
            }
            if (!this.f8026e) {
                throw new j("#iterator() cannot be used nested.");
            }
            t tVar = this.f8023b;
            Object[] objArr = tVar.f8003b;
            b bVar = this.f8019f;
            int i7 = this.f8024c;
            bVar.f8020a = objArr[i7];
            bVar.f8021b = tVar.f8004c[i7];
            this.f8025d = i7;
            a();
            return this.f8019f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f8026e) {
                return this.f8022a;
            }
            throw new j("#iterator() cannot be used nested.");
        }

        @Override // f0.t.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a iterator() {
            return this;
        }
    }

    public static class c extends d {
        public c(t tVar) {
            super(tVar);
        }

        @Override // f0.t.d
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        public f0.a d() {
            return e(new f0.a(true, this.f8023b.f8002a));
        }

        public f0.a e(f0.a aVar) {
            while (this.f8022a) {
                aVar.a(next());
            }
            return aVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f8026e) {
                return this.f8022a;
            }
            throw new j("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f8022a) {
                throw new NoSuchElementException();
            }
            if (!this.f8026e) {
                throw new j("#iterator() cannot be used nested.");
            }
            Object[] objArr = this.f8023b.f8003b;
            int i7 = this.f8024c;
            Object obj = objArr[i7];
            this.f8025d = i7;
            a();
            return obj;
        }

        @Override // f0.t.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c iterator() {
            return this;
        }
    }

    public static class e extends d {
        public e(t tVar) {
            super(tVar);
        }

        @Override // f0.t.d
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f8026e) {
                return this.f8022a;
            }
            throw new j("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f8022a) {
                throw new NoSuchElementException();
            }
            if (!this.f8026e) {
                throw new j("#iterator() cannot be used nested.");
            }
            Object[] objArr = this.f8023b.f8004c;
            int i7 = this.f8024c;
            Object obj = objArr[i7];
            this.f8025d = i7;
            a();
            return obj;
        }

        @Override // f0.t.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e iterator() {
            return this;
        }
    }
}
