package f0;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f7833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0069a f7836d;

    /* JADX INFO: renamed from: f0.a$a, reason: collision with other inner class name */
    public static class C0069a implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f7837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f7838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f7839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b f7840d;

        public C0069a(a aVar) {
            this(aVar, true);
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            if (d.f7871a) {
                return new b(this.f7837a, this.f7838b);
            }
            if (this.f7839c == null) {
                this.f7839c = new b(this.f7837a, this.f7838b);
                this.f7840d = new b(this.f7837a, this.f7838b);
            }
            b bVar = this.f7839c;
            if (!bVar.f7844d) {
                bVar.f7843c = 0;
                bVar.f7844d = true;
                this.f7840d.f7844d = false;
                return bVar;
            }
            b bVar2 = this.f7840d;
            bVar2.f7843c = 0;
            bVar2.f7844d = true;
            bVar.f7844d = false;
            return bVar2;
        }

        public C0069a(a aVar, boolean z7) {
            this.f7837a = aVar;
            this.f7838b = z7;
        }
    }

    public a() {
        this(true, 16);
    }

    public static a m(Object... objArr) {
        return new a(objArr);
    }

    public void a(Object obj) {
        Object[] objArrI = this.f7833a;
        int i7 = this.f7834b;
        if (i7 == objArrI.length) {
            objArrI = i(Math.max(8, (int) (i7 * 1.75f)));
        }
        int i8 = this.f7834b;
        this.f7834b = i8 + 1;
        objArrI[i8] = obj;
    }

    public void b(a aVar) {
        c(aVar.f7833a, 0, aVar.f7834b);
    }

    public void c(Object[] objArr, int i7, int i8) {
        Object[] objArrI = this.f7833a;
        int i9 = this.f7834b + i8;
        if (i9 > objArrI.length) {
            objArrI = i(Math.max(8, (int) (i9 * 1.75f)));
        }
        System.arraycopy(objArr, i7, objArrI, this.f7834b, i8);
        this.f7834b += i8;
    }

    public void clear() {
        Object[] objArr = this.f7833a;
        int i7 = this.f7834b;
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[i8] = null;
        }
        this.f7834b = 0;
    }

    public Object[] d(int i7) {
        if (i7 >= 0) {
            int i8 = this.f7834b + i7;
            if (i8 > this.f7833a.length) {
                i(Math.max(8, i8));
            }
            return this.f7833a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i7);
    }

    public Object e() {
        if (this.f7834b != 0) {
            return this.f7833a[0];
        }
        throw new IllegalStateException("Array is empty.");
    }

    public boolean equals(Object obj) {
        int i7;
        if (obj == this) {
            return true;
        }
        if (!this.f7835c || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!aVar.f7835c || (i7 = this.f7834b) != aVar.f7834b) {
            return false;
        }
        Object[] objArr = this.f7833a;
        Object[] objArr2 = aVar.f7833a;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj2 = objArr[i8];
            Object obj3 = objArr2[i8];
            if (obj2 == null) {
                if (obj3 != null) {
                    return false;
                }
            } else {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void f(int i7, Object obj) {
        int i8 = this.f7834b;
        if (i7 > i8) {
            throw new IndexOutOfBoundsException("index can't be > size: " + i7 + " > " + this.f7834b);
        }
        Object[] objArrI = this.f7833a;
        if (i8 == objArrI.length) {
            objArrI = i(Math.max(8, (int) (i8 * 1.75f)));
        }
        if (this.f7835c) {
            System.arraycopy(objArrI, i7, objArrI, i7 + 1, this.f7834b - i7);
        } else {
            objArrI[this.f7834b] = objArrI[i7];
        }
        this.f7834b++;
        objArrI[i7] = obj;
    }

    public Object g(int i7) {
        int i8 = this.f7834b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i7 + " >= " + this.f7834b);
        }
        Object[] objArr = this.f7833a;
        Object obj = objArr[i7];
        int i9 = i8 - 1;
        this.f7834b = i9;
        if (this.f7835c) {
            System.arraycopy(objArr, i7 + 1, objArr, i7, i9 - i7);
        } else {
            objArr[i7] = objArr[i9];
        }
        objArr[this.f7834b] = null;
        return obj;
    }

    public Object get(int i7) {
        if (i7 < this.f7834b) {
            return this.f7833a[i7];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i7 + " >= " + this.f7834b);
    }

    public boolean h(Object obj, boolean z7) {
        Object[] objArr = this.f7833a;
        if (z7 || obj == null) {
            int i7 = this.f7834b;
            for (int i8 = 0; i8 < i7; i8++) {
                if (objArr[i8] == obj) {
                    g(i8);
                    return true;
                }
            }
        } else {
            int i9 = this.f7834b;
            for (int i10 = 0; i10 < i9; i10++) {
                if (obj.equals(objArr[i10])) {
                    g(i10);
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        if (!this.f7835c) {
            return super.hashCode();
        }
        Object[] objArr = this.f7833a;
        int i7 = this.f7834b;
        int iHashCode = 1;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode *= 31;
            Object obj = objArr[i8];
            if (obj != null) {
                iHashCode += obj.hashCode();
            }
        }
        return iHashCode;
    }

    protected Object[] i(int i7) {
        Object[] objArr = this.f7833a;
        Object[] objArr2 = (Object[]) h0.a.a(objArr.getClass().getComponentType(), i7);
        System.arraycopy(objArr, 0, objArr2, 0, Math.min(this.f7834b, objArr2.length));
        this.f7833a = objArr2;
        return objArr2;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        if (d.f7871a) {
            return new b(this, true);
        }
        if (this.f7836d == null) {
            this.f7836d = new C0069a(this);
        }
        return this.f7836d.iterator();
    }

    public void j(int i7, Object obj) {
        if (i7 < this.f7834b) {
            this.f7833a[i7] = obj;
            return;
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i7 + " >= " + this.f7834b);
    }

    public void k() {
        d0.a().b(this.f7833a, 0, this.f7834b);
    }

    public Object[] l(Class cls) {
        Object[] objArr = (Object[]) h0.a.a(cls, this.f7834b);
        System.arraycopy(this.f7833a, 0, objArr, 0, this.f7834b);
        return objArr;
    }

    public Object peek() {
        int i7 = this.f7834b;
        if (i7 != 0) {
            return this.f7833a[i7 - 1];
        }
        throw new IllegalStateException("Array is empty.");
    }

    public Object pop() {
        int i7 = this.f7834b;
        if (i7 == 0) {
            throw new IllegalStateException("Array is empty.");
        }
        int i8 = i7 - 1;
        this.f7834b = i8;
        Object[] objArr = this.f7833a;
        Object obj = objArr[i8];
        objArr[i8] = null;
        return obj;
    }

    public void sort(Comparator comparator) {
        d0.a().c(this.f7833a, comparator, 0, this.f7834b);
    }

    public String toString() {
        if (this.f7834b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        Object[] objArr = this.f7833a;
        f0 f0Var = new f0(32);
        f0Var.append('[');
        f0Var.m(objArr[0]);
        for (int i7 = 1; i7 < this.f7834b; i7++) {
            f0Var.n(", ");
            f0Var.m(objArr[i7]);
        }
        f0Var.append(']');
        return f0Var.toString();
    }

    public a(int i7) {
        this(true, i7);
    }

    public a(boolean z7, int i7) {
        this.f7835c = z7;
        this.f7833a = new Object[i7];
    }

    public a(boolean z7, int i7, Class cls) {
        this.f7835c = z7;
        this.f7833a = (Object[]) h0.a.a(cls, i7);
    }

    public a(Class cls) {
        this(true, 16, cls);
    }

    public a(a aVar) {
        this(aVar.f7835c, aVar.f7834b, aVar.f7833a.getClass().getComponentType());
        int i7 = aVar.f7834b;
        this.f7834b = i7;
        System.arraycopy(aVar.f7833a, 0, this.f7833a, 0, i7);
    }

    public a(Object[] objArr) {
        this(true, objArr, 0, objArr.length);
    }

    public a(boolean z7, Object[] objArr, int i7, int i8) {
        this(z7, i8, objArr.getClass().getComponentType());
        this.f7834b = i8;
        System.arraycopy(objArr, i7, this.f7833a, 0, i8);
    }

    public static class b implements Iterator, Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f7841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f7842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7844d = true;

        public b(a aVar, boolean z7) {
            this.f7841a = aVar;
            this.f7842b = z7;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f7844d) {
                return this.f7843c < this.f7841a.f7834b;
            }
            throw new j("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public Object next() {
            int i7 = this.f7843c;
            a aVar = this.f7841a;
            if (i7 >= aVar.f7834b) {
                throw new NoSuchElementException(String.valueOf(this.f7843c));
            }
            if (!this.f7844d) {
                throw new j("#iterator() cannot be used nested.");
            }
            Object[] objArr = aVar.f7833a;
            this.f7843c = i7 + 1;
            return objArr[i7];
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f7842b) {
                throw new j("Remove not allowed.");
            }
            int i7 = this.f7843c - 1;
            this.f7843c = i7;
            this.f7841a.g(i7);
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this;
        }
    }
}
