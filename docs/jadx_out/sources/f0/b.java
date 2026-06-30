package f0;

import f0.t;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f7855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f7856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f7859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f7860f;

    public b(boolean z7, int i7, Class cls, Class cls2) {
        this.f7858d = z7;
        this.f7855a = (Object[]) h0.a.a(cls, i7);
        this.f7856b = (Object[]) h0.a.a(cls2, i7);
    }

    public a a() {
        if (d.f7871a) {
            return new a(this);
        }
        if (this.f7859e == null) {
            this.f7859e = new a(this);
            this.f7860f = new a(this);
        }
        a aVar = this.f7859e;
        if (!aVar.f7864d) {
            aVar.f7863c = 0;
            aVar.f7864d = true;
            this.f7860f.f7864d = false;
            return aVar;
        }
        a aVar2 = this.f7860f;
        aVar2.f7863c = 0;
        aVar2.f7864d = true;
        aVar.f7864d = false;
        return aVar2;
    }

    public Object b(Object obj) {
        return c(obj, null);
    }

    public Object c(Object obj, Object obj2) {
        Object[] objArr = this.f7855a;
        int i7 = this.f7857c - 1;
        if (obj == null) {
            while (i7 >= 0) {
                if (objArr[i7] == obj) {
                    return this.f7856b[i7];
                }
                i7--;
            }
        } else {
            while (i7 >= 0) {
                if (obj.equals(objArr[i7])) {
                    return this.f7856b[i7];
                }
                i7--;
            }
        }
        return obj2;
    }

    public void clear() {
        Object[] objArr = this.f7855a;
        Object[] objArr2 = this.f7856b;
        int i7 = this.f7857c;
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[i8] = null;
            objArr2[i8] = null;
        }
        this.f7857c = 0;
    }

    public int d(Object obj) {
        Object[] objArr = this.f7855a;
        int i7 = 0;
        if (obj == null) {
            int i8 = this.f7857c;
            while (i7 < i8) {
                if (objArr[i7] == obj) {
                    return i7;
                }
                i7++;
            }
            return -1;
        }
        int i9 = this.f7857c;
        while (i7 < i9) {
            if (obj.equals(objArr[i7])) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public int e(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD == -1) {
            int i7 = this.f7857c;
            if (i7 == this.f7855a.length) {
                g(Math.max(8, (int) (i7 * 1.75f)));
            }
            iD = this.f7857c;
            this.f7857c = iD + 1;
        }
        this.f7855a[iD] = obj;
        this.f7856b[iD] = obj2;
        return iD;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        int i7 = bVar.f7857c;
        int i8 = this.f7857c;
        if (i7 != i8) {
            return false;
        }
        Object[] objArr = this.f7855a;
        Object[] objArr2 = this.f7856b;
        for (int i9 = 0; i9 < i8; i9++) {
            Object obj2 = objArr[i9];
            Object obj3 = objArr2[i9];
            if (obj3 == null) {
                if (bVar.c(obj2, t.f8001r) != null) {
                    return false;
                }
            } else if (!obj3.equals(bVar.b(obj2))) {
                return false;
            }
        }
        return true;
    }

    public void f(int i7) {
        int i8 = this.f7857c;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(String.valueOf(i7));
        }
        Object[] objArr = this.f7855a;
        int i9 = i8 - 1;
        this.f7857c = i9;
        if (this.f7858d) {
            int i10 = i7 + 1;
            System.arraycopy(objArr, i10, objArr, i7, i9 - i7);
            Object[] objArr2 = this.f7856b;
            System.arraycopy(objArr2, i10, objArr2, i7, this.f7857c - i7);
        } else {
            objArr[i7] = objArr[i9];
            Object[] objArr3 = this.f7856b;
            objArr3[i7] = objArr3[i9];
        }
        int i11 = this.f7857c;
        objArr[i11] = null;
        this.f7856b[i11] = null;
    }

    protected void g(int i7) {
        Object[] objArr = (Object[]) h0.a.a(this.f7855a.getClass().getComponentType(), i7);
        System.arraycopy(this.f7855a, 0, objArr, 0, Math.min(this.f7857c, objArr.length));
        this.f7855a = objArr;
        Object[] objArr2 = (Object[]) h0.a.a(this.f7856b.getClass().getComponentType(), i7);
        System.arraycopy(this.f7856b, 0, objArr2, 0, Math.min(this.f7857c, objArr2.length));
        this.f7856b = objArr2;
    }

    public int hashCode() {
        Object[] objArr = this.f7855a;
        Object[] objArr2 = this.f7856b;
        int i7 = this.f7857c;
        int iHashCode = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj = objArr[i8];
            Object obj2 = objArr2[i8];
            if (obj != null) {
                iHashCode += obj.hashCode() * 31;
            }
            if (obj2 != null) {
                iHashCode += obj2.hashCode();
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return a();
    }

    public String toString() {
        if (this.f7857c == 0) {
            return "{}";
        }
        Object[] objArr = this.f7855a;
        Object[] objArr2 = this.f7856b;
        f0 f0Var = new f0(32);
        f0Var.append('{');
        f0Var.m(objArr[0]);
        f0Var.append('=');
        f0Var.m(objArr2[0]);
        for (int i7 = 1; i7 < this.f7857c; i7++) {
            f0Var.n(", ");
            f0Var.m(objArr[i7]);
            f0Var.append('=');
            f0Var.m(objArr2[i7]);
        }
        f0Var.append('}');
        return f0Var.toString();
    }

    public b(Class cls, Class cls2) {
        this(false, 16, cls, cls2);
    }

    public static class a implements Iterable, Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f7861a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7863c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        t.b f7862b = new t.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7864d = true;

        public a(b bVar) {
            this.f7861a = bVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t.b next() {
            int i7 = this.f7863c;
            b bVar = this.f7861a;
            if (i7 >= bVar.f7857c) {
                throw new NoSuchElementException(String.valueOf(this.f7863c));
            }
            if (!this.f7864d) {
                throw new j("#iterator() cannot be used nested.");
            }
            t.b bVar2 = this.f7862b;
            bVar2.f8020a = bVar.f7855a[i7];
            Object[] objArr = bVar.f7856b;
            this.f7863c = i7 + 1;
            bVar2.f8021b = objArr[i7];
            return bVar2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f7864d) {
                return this.f7863c < this.f7861a.f7857c;
            }
            throw new j("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public void remove() {
            int i7 = this.f7863c - 1;
            this.f7863c = i7;
            this.f7861a.f(i7);
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this;
        }
    }
}
