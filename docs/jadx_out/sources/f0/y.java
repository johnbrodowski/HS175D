package f0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class y implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object[] f8051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f8052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f8053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f8055e;

    public static class a implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f8056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f8057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f8058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b f8059d;

        public a(y yVar) {
            this(yVar, true);
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            if (d.f7871a) {
                return new b(this.f8056a, this.f8057b);
            }
            if (this.f8058c == null) {
                this.f8058c = new b(this.f8056a, this.f8057b);
                this.f8059d = new b(this.f8056a, this.f8057b);
            }
            b bVar = this.f8058c;
            if (!bVar.f8063d) {
                bVar.f8062c = 0;
                bVar.f8063d = true;
                this.f8059d.f8063d = false;
                return bVar;
            }
            b bVar2 = this.f8059d;
            bVar2.f8062c = 0;
            bVar2.f8063d = true;
            bVar.f8063d = false;
            return bVar2;
        }

        public a(y yVar, boolean z7) {
            this.f8056a = yVar;
            this.f8057b = z7;
        }
    }

    public y() {
        this(16);
    }

    public Object a(int i7) {
        Object obj;
        if (i7 < 0) {
            throw new IndexOutOfBoundsException("index can't be < 0: " + i7);
        }
        if (i7 >= this.f8054d) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i7 + " >= " + this.f8054d);
        }
        Object[] objArr = this.f8051a;
        int i8 = this.f8052b;
        int i9 = this.f8053c;
        int i10 = i7 + i8;
        if (i8 < i9) {
            obj = objArr[i10];
            System.arraycopy(objArr, i10 + 1, objArr, i10, i9 - i10);
            objArr[i9] = null;
            this.f8053c--;
        } else if (i10 >= objArr.length) {
            int length = i10 - objArr.length;
            obj = objArr[length];
            System.arraycopy(objArr, length + 1, objArr, length, i9 - length);
            this.f8053c--;
        } else {
            Object obj2 = objArr[i10];
            System.arraycopy(objArr, i8, objArr, i8 + 1, i10 - i8);
            objArr[i8] = null;
            int i11 = this.f8052b + 1;
            this.f8052b = i11;
            if (i11 == objArr.length) {
                this.f8052b = 0;
            }
            obj = obj2;
        }
        this.f8054d--;
        return obj;
    }

    public void addLast(Object obj) {
        Object[] objArr = this.f8051a;
        if (this.f8054d == objArr.length) {
            b(objArr.length << 1);
            objArr = this.f8051a;
        }
        int i7 = this.f8053c;
        int i8 = i7 + 1;
        this.f8053c = i8;
        objArr[i7] = obj;
        if (i8 == objArr.length) {
            this.f8053c = 0;
        }
        this.f8054d++;
    }

    protected void b(int i7) {
        Object[] objArr = this.f8051a;
        int i8 = this.f8052b;
        int i9 = this.f8053c;
        Object[] objArr2 = (Object[]) h0.a.a(objArr.getClass().getComponentType(), i7);
        if (i8 < i9) {
            System.arraycopy(objArr, i8, objArr2, 0, i9 - i8);
        } else if (this.f8054d > 0) {
            int length = objArr.length - i8;
            System.arraycopy(objArr, i8, objArr2, 0, length);
            System.arraycopy(objArr, 0, objArr2, length, i9);
        }
        this.f8051a = objArr2;
        this.f8052b = 0;
        this.f8053c = this.f8054d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r12) {
        /*
            r11 = this;
            r0 = 1
            if (r11 != r12) goto L4
            return r0
        L4:
            r1 = 0
            if (r12 == 0) goto L40
            boolean r2 = r12 instanceof f0.y
            if (r2 != 0) goto Lc
            goto L40
        Lc:
            f0.y r12 = (f0.y) r12
            int r2 = r11.f8054d
            int r3 = r12.f8054d
            if (r3 == r2) goto L15
            return r1
        L15:
            java.lang.Object[] r3 = r11.f8051a
            int r4 = r3.length
            java.lang.Object[] r5 = r12.f8051a
            int r6 = r5.length
            int r7 = r11.f8052b
            int r12 = r12.f8052b
            r8 = r1
        L20:
            if (r8 >= r2) goto L3f
            r9 = r3[r7]
            r10 = r5[r12]
            if (r9 != 0) goto L2b
            if (r10 != 0) goto L31
            goto L32
        L2b:
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L32
        L31:
            return r1
        L32:
            int r7 = r7 + 1
            int r12 = r12 + 1
            if (r7 != r4) goto L39
            r7 = r1
        L39:
            if (r12 != r6) goto L3c
            r12 = r1
        L3c:
            int r8 = r8 + 1
            goto L20
        L3f:
            return r0
        L40:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.y.equals(java.lang.Object):boolean");
    }

    public Object get(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException("index can't be < 0: " + i7);
        }
        if (i7 < this.f8054d) {
            Object[] objArr = this.f8051a;
            int length = this.f8052b + i7;
            if (length >= objArr.length) {
                length -= objArr.length;
            }
            return objArr[length];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i7 + " >= " + this.f8054d);
    }

    public int hashCode() {
        int i7 = this.f8054d;
        Object[] objArr = this.f8051a;
        int length = objArr.length;
        int i8 = this.f8052b;
        int iHashCode = i7 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = objArr[i8];
            iHashCode *= 31;
            if (obj != null) {
                iHashCode += obj.hashCode();
            }
            i8++;
            if (i8 == length) {
                i8 = 0;
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        if (d.f7871a) {
            return new b(this, true);
        }
        if (this.f8055e == null) {
            this.f8055e = new a(this);
        }
        return this.f8055e.iterator();
    }

    public String toString() {
        if (this.f8054d == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        Object[] objArr = this.f8051a;
        int length = this.f8052b;
        int i7 = this.f8053c;
        f0 f0Var = new f0(64);
        f0Var.append('[');
        f0Var.m(objArr[length]);
        while (true) {
            length = (length + 1) % objArr.length;
            if (length == i7) {
                f0Var.append(']');
                return f0Var.toString();
            }
            f0Var.n(", ").m(objArr[length]);
        }
    }

    public y(int i7) {
        this.f8052b = 0;
        this.f8053c = 0;
        this.f8054d = 0;
        this.f8051a = new Object[i7];
    }

    public static class b implements Iterator, Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f8060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f8061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f8063d = true;

        public b(y yVar, boolean z7) {
            this.f8060a = yVar;
            this.f8061b = z7;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f8063d) {
                return this.f8062c < this.f8060a.f8054d;
            }
            throw new j("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public Object next() {
            int i7 = this.f8062c;
            y yVar = this.f8060a;
            if (i7 >= yVar.f8054d) {
                throw new NoSuchElementException(String.valueOf(this.f8062c));
            }
            if (!this.f8063d) {
                throw new j("#iterator() cannot be used nested.");
            }
            this.f8062c = i7 + 1;
            return yVar.get(i7);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f8061b) {
                throw new j("Remove not allowed.");
            }
            int i7 = this.f8062c - 1;
            this.f8062c = i7;
            this.f8060a.a(i7);
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this;
        }
    }
}
