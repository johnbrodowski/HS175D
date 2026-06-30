package n;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Iterable, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o[] f9178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f9180c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f9181d;

    private static class a implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object[] f9182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f9183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f9184c;

        public a(Object[] objArr) {
            this.f9182a = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            if (f0.d.f7871a) {
                return new b(this.f9182a);
            }
            if (this.f9183b == null) {
                this.f9183b = new b(this.f9182a);
                this.f9184c = new b(this.f9182a);
            }
            b bVar = this.f9183b;
            if (!bVar.f9187c) {
                bVar.f9186b = 0;
                bVar.f9187c = true;
                this.f9184c.f9187c = false;
                return bVar;
            }
            b bVar2 = this.f9184c;
            bVar2.f9186b = 0;
            bVar2.f9187c = true;
            bVar.f9187c = false;
            return bVar2;
        }
    }

    public p(o... oVarArr) {
        if (oVarArr.length == 0) {
            throw new IllegalArgumentException("attributes must be >= 1");
        }
        o[] oVarArr2 = new o[oVarArr.length];
        for (int i7 = 0; i7 < oVarArr.length; i7++) {
            oVarArr2[i7] = oVarArr[i7];
        }
        this.f9178a = oVarArr2;
        this.f9179b = a();
    }

    private int a() {
        int i7 = 0;
        int iK = 0;
        while (true) {
            o[] oVarArr = this.f9178a;
            if (i7 >= oVarArr.length) {
                return iK;
            }
            o oVar = oVarArr[i7];
            oVar.f9174e = iK;
            iK += oVar.k();
            i7++;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(p pVar) {
        o[] oVarArr = this.f9178a;
        int length = oVarArr.length;
        o[] oVarArr2 = pVar.f9178a;
        if (length != oVarArr2.length) {
            return oVarArr.length - oVarArr2.length;
        }
        long jD = d();
        long jD2 = pVar.d();
        if (jD != jD2) {
            return jD < jD2 ? -1 : 1;
        }
        for (int length2 = this.f9178a.length - 1; length2 >= 0; length2--) {
            o oVar = this.f9178a[length2];
            o oVar2 = pVar.f9178a[length2];
            int i7 = oVar.f9170a;
            int i8 = oVar2.f9170a;
            if (i7 != i8) {
                return i7 - i8;
            }
            int i9 = oVar.f9176g;
            int i10 = oVar2.f9176g;
            if (i9 != i10) {
                return i9 - i10;
            }
            int i11 = oVar.f9171b;
            int i12 = oVar2.f9171b;
            if (i11 != i12) {
                return i11 - i12;
            }
            boolean z7 = oVar.f9172c;
            if (z7 != oVar2.f9172c) {
                return z7 ? 1 : -1;
            }
            int i13 = oVar.f9173d;
            int i14 = oVar2.f9173d;
            if (i13 != i14) {
                return i13 - i14;
            }
        }
        return 0;
    }

    public o c(int i7) {
        return this.f9178a[i7];
    }

    public long d() {
        if (this.f9180c == -1) {
            long j7 = 0;
            int i7 = 0;
            while (true) {
                o[] oVarArr = this.f9178a;
                if (i7 >= oVarArr.length) {
                    break;
                }
                j7 |= (long) oVarArr[i7].f9170a;
                i7++;
            }
            this.f9180c = j7;
        }
        return this.f9180c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f9178a.length != pVar.f9178a.length) {
            return false;
        }
        int i7 = 0;
        while (true) {
            o[] oVarArr = this.f9178a;
            if (i7 >= oVarArr.length) {
                return true;
            }
            if (!oVarArr[i7].i(pVar.f9178a[i7])) {
                return false;
            }
            i7++;
        }
    }

    public int hashCode() {
        long length = this.f9178a.length * 61;
        int i7 = 0;
        while (true) {
            o[] oVarArr = this.f9178a;
            if (i7 >= oVarArr.length) {
                return (int) (length ^ (length >> 32));
            }
            length = (length * 61) + ((long) oVarArr[i7].hashCode());
            i7++;
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        if (this.f9181d == null) {
            this.f9181d = new a(this.f9178a);
        }
        return this.f9181d.iterator();
    }

    public int size() {
        return this.f9178a.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i7 = 0; i7 < this.f9178a.length; i7++) {
            sb.append("(");
            sb.append(this.f9178a[i7].f9175f);
            sb.append(", ");
            sb.append(this.f9178a[i7].f9170a);
            sb.append(", ");
            sb.append(this.f9178a[i7].f9171b);
            sb.append(", ");
            sb.append(this.f9178a[i7].f9174e);
            sb.append(")");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }

    private static class b implements Iterator, Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object[] f9185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f9187c = true;

        public b(Object[] objArr) {
            this.f9185a = objArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f9187c) {
                return this.f9186b < this.f9185a.length;
            }
            throw new f0.j("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public Object next() {
            int i7 = this.f9186b;
            Object[] objArr = this.f9185a;
            if (i7 >= objArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f9186b));
            }
            if (!this.f9187c) {
                throw new f0.j("#iterator() cannot be used nested.");
            }
            this.f9186b = i7 + 1;
            return objArr[i7];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new f0.j("Remove not allowed.");
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this;
        }
    }
}
