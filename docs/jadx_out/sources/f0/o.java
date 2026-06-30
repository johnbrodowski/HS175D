package f0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class o implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f7947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f7949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f7950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f7952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f7953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f7954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f7955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7956j;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f7960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7962c;
    }

    public enum c {
        object,
        array,
        stringValue,
        doubleValue,
        longValue,
        booleanValue,
        nullValue
    }

    public o(c cVar) {
        this.f7947a = cVar;
    }

    private static boolean B(o oVar) {
        for (o oVar2 = oVar.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
            if (!oVar2.A()) {
                return false;
            }
        }
        return true;
    }

    private void J(o oVar, f0 f0Var, int i7, b bVar) {
        p pVar = bVar.f7960a;
        if (oVar.C()) {
            if (oVar.f7952f == null) {
                f0Var.n("{}");
                return;
            }
            boolean z7 = !x(oVar);
            int length = f0Var.length();
            loop0: while (true) {
                f0Var.n(z7 ? "{\n" : "{ ");
                for (o oVar2 = oVar.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
                    if (z7) {
                        t(i7, f0Var);
                    }
                    f0Var.n(pVar.b(oVar2.f7951e));
                    f0Var.n(": ");
                    J(oVar2, f0Var, i7 + 1, bVar);
                    if ((!z7 || pVar != p.minimal) && oVar2.f7954h != null) {
                        f0Var.append(',');
                    }
                    f0Var.append(z7 ? '\n' : ' ');
                    if (z7 || f0Var.length() - length <= bVar.f7961b) {
                    }
                }
                f0Var.D(length);
                z7 = true;
            }
            if (z7) {
                t(i7 - 1, f0Var);
            }
            f0Var.append('}');
            return;
        }
        if (!oVar.u()) {
            if (oVar.D()) {
                f0Var.n(pVar.c(oVar.j()));
                return;
            }
            if (oVar.w()) {
                double dC = oVar.c();
                double dG = oVar.g();
                if (dC == dG) {
                    dC = dG;
                }
                f0Var.b(dC);
                return;
            }
            if (oVar.y()) {
                f0Var.g(oVar.g());
                return;
            }
            if (oVar.v()) {
                f0Var.o(oVar.a());
                return;
            } else {
                if (oVar.z()) {
                    f0Var.n("null");
                    return;
                }
                throw new z("Unknown object type: " + oVar);
            }
        }
        if (oVar.f7952f == null) {
            f0Var.n(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        boolean z8 = !x(oVar);
        boolean z9 = bVar.f7962c || !B(oVar);
        int length2 = f0Var.length();
        loop2: while (true) {
            f0Var.n(z8 ? "[\n" : "[ ");
            for (o oVar3 = oVar.f7952f; oVar3 != null; oVar3 = oVar3.f7954h) {
                if (z8) {
                    t(i7, f0Var);
                }
                J(oVar3, f0Var, i7 + 1, bVar);
                if ((!z8 || pVar != p.minimal) && oVar3.f7954h != null) {
                    f0Var.append(',');
                }
                f0Var.append(z8 ? '\n' : ' ');
                if (!z9 || z8 || f0Var.length() - length2 <= bVar.f7961b) {
                }
            }
            f0Var.D(length2);
            z8 = true;
        }
        if (z8) {
            t(i7 - 1, f0Var);
        }
        f0Var.append(']');
    }

    private static void t(int i7, f0 f0Var) {
        for (int i8 = 0; i8 < i7; i8++) {
            f0Var.append('\t');
        }
    }

    private static boolean x(o oVar) {
        for (o oVar2 = oVar.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
            if (oVar2.C() || oVar2.u()) {
                return false;
            }
        }
        return true;
    }

    public boolean A() {
        c cVar = this.f7947a;
        return cVar == c.doubleValue || cVar == c.longValue;
    }

    public boolean C() {
        return this.f7947a == c.object;
    }

    public boolean D() {
        return this.f7947a == c.stringValue;
    }

    public boolean E() {
        int iOrdinal = this.f7947a.ordinal();
        return iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public a iterator() {
        return new a();
    }

    public String G() {
        return this.f7951e;
    }

    public String H(b bVar) {
        f0 f0Var = new f0(512);
        J(this, f0Var, 0, bVar);
        return f0Var.toString();
    }

    public String I(p pVar, int i7) {
        b bVar = new b();
        bVar.f7960a = pVar;
        bVar.f7961b = i7;
        return H(bVar);
    }

    public o K(String str) {
        o oVar = this.f7952f;
        while (oVar != null) {
            String str2 = oVar.f7951e;
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                break;
            }
            oVar = oVar.f7954h;
        }
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalArgumentException("Child not found with name: " + str);
    }

    public void L(double d8, String str) {
        this.f7949c = d8;
        this.f7950d = (long) d8;
        this.f7948b = str;
        this.f7947a = c.doubleValue;
    }

    public void M(long j7, String str) {
        this.f7950d = j7;
        this.f7949c = j7;
        this.f7948b = str;
        this.f7947a = c.longValue;
    }

    public void N(String str) {
        this.f7948b = str;
        this.f7947a = str == null ? c.nullValue : c.stringValue;
    }

    public void O(boolean z7) {
        this.f7950d = z7 ? 1L : 0L;
        this.f7947a = c.booleanValue;
    }

    public void P(String str) {
        this.f7951e = str;
    }

    public String Q() {
        o oVar = this.f7953g;
        String str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        if (oVar == null) {
            c cVar = this.f7947a;
            return cVar == c.array ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : cVar == c.object ? "{}" : "";
        }
        if (oVar.f7947a == c.array) {
            o oVar2 = oVar.f7952f;
            int i7 = 0;
            while (true) {
                if (oVar2 == null) {
                    break;
                }
                if (oVar2 == this) {
                    str = "[" + i7 + "]";
                    break;
                }
                oVar2 = oVar2.f7954h;
                i7++;
            }
        } else if (this.f7951e.indexOf(46) != -1) {
            str = ".\"" + this.f7951e.replace("\"", "\\\"") + "\"";
        } else {
            str = '.' + this.f7951e;
        }
        return this.f7953g.Q() + str;
    }

    public boolean a() {
        int iOrdinal = this.f7947a.ordinal();
        if (iOrdinal == 2) {
            return this.f7948b.equalsIgnoreCase("true");
        }
        if (iOrdinal == 3) {
            return this.f7949c != 0.0d;
        }
        if (iOrdinal == 4) {
            return this.f7950d != 0;
        }
        if (iOrdinal == 5) {
            return this.f7950d != 0;
        }
        throw new IllegalStateException("Value cannot be converted to boolean: " + this.f7947a);
    }

    public byte b() {
        int iOrdinal = this.f7947a.ordinal();
        if (iOrdinal == 2) {
            return Byte.parseByte(this.f7948b);
        }
        if (iOrdinal == 3) {
            return (byte) this.f7949c;
        }
        if (iOrdinal == 4) {
            return (byte) this.f7950d;
        }
        if (iOrdinal == 5) {
            return this.f7950d != 0 ? (byte) 1 : (byte) 0;
        }
        throw new IllegalStateException("Value cannot be converted to byte: " + this.f7947a);
    }

    public double c() {
        int iOrdinal = this.f7947a.ordinal();
        if (iOrdinal == 2) {
            return Double.parseDouble(this.f7948b);
        }
        if (iOrdinal == 3) {
            return this.f7949c;
        }
        if (iOrdinal == 4) {
            return this.f7950d;
        }
        if (iOrdinal == 5) {
            return this.f7950d != 0 ? 1.0d : 0.0d;
        }
        throw new IllegalStateException("Value cannot be converted to double: " + this.f7947a);
    }

    public float d() {
        int iOrdinal = this.f7947a.ordinal();
        if (iOrdinal == 2) {
            return Float.parseFloat(this.f7948b);
        }
        if (iOrdinal == 3) {
            return (float) this.f7949c;
        }
        if (iOrdinal == 4) {
            return this.f7950d;
        }
        if (iOrdinal == 5) {
            return this.f7950d != 0 ? 1.0f : 0.0f;
        }
        throw new IllegalStateException("Value cannot be converted to float: " + this.f7947a);
    }

    public float[] e() {
        float f7;
        if (this.f7947a != c.array) {
            throw new IllegalStateException("Value is not an array: " + this.f7947a);
        }
        float[] fArr = new float[this.f7956j];
        o oVar = this.f7952f;
        int i7 = 0;
        while (oVar != null) {
            int iOrdinal = oVar.f7947a.ordinal();
            if (iOrdinal == 2) {
                f7 = Float.parseFloat(oVar.f7948b);
            } else if (iOrdinal == 3) {
                f7 = (float) oVar.f7949c;
            } else if (iOrdinal == 4) {
                f7 = oVar.f7950d;
            } else {
                if (iOrdinal != 5) {
                    throw new IllegalStateException("Value cannot be converted to float: " + oVar.f7947a);
                }
                f7 = oVar.f7950d != 0 ? 1.0f : 0.0f;
            }
            fArr[i7] = f7;
            oVar = oVar.f7954h;
            i7++;
        }
        return fArr;
    }

    public int f() {
        int iOrdinal = this.f7947a.ordinal();
        if (iOrdinal == 2) {
            return Integer.parseInt(this.f7948b);
        }
        if (iOrdinal == 3) {
            return (int) this.f7949c;
        }
        if (iOrdinal == 4) {
            return (int) this.f7950d;
        }
        if (iOrdinal == 5) {
            return this.f7950d != 0 ? 1 : 0;
        }
        throw new IllegalStateException("Value cannot be converted to int: " + this.f7947a);
    }

    public long g() {
        int iOrdinal = this.f7947a.ordinal();
        if (iOrdinal == 2) {
            return Long.parseLong(this.f7948b);
        }
        if (iOrdinal == 3) {
            return (long) this.f7949c;
        }
        if (iOrdinal == 4) {
            return this.f7950d;
        }
        if (iOrdinal == 5) {
            return this.f7950d != 0 ? 1L : 0L;
        }
        throw new IllegalStateException("Value cannot be converted to long: " + this.f7947a);
    }

    public short h() {
        int iOrdinal = this.f7947a.ordinal();
        if (iOrdinal == 2) {
            return Short.parseShort(this.f7948b);
        }
        if (iOrdinal == 3) {
            return (short) this.f7949c;
        }
        if (iOrdinal == 4) {
            return (short) this.f7950d;
        }
        if (iOrdinal == 5) {
            return this.f7950d != 0 ? (short) 1 : (short) 0;
        }
        throw new IllegalStateException("Value cannot be converted to short: " + this.f7947a);
    }

    public short[] i() {
        short s7;
        int i7;
        if (this.f7947a != c.array) {
            throw new IllegalStateException("Value is not an array: " + this.f7947a);
        }
        short[] sArr = new short[this.f7956j];
        o oVar = this.f7952f;
        int i8 = 0;
        while (oVar != null) {
            int iOrdinal = oVar.f7947a.ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    i7 = (int) oVar.f7949c;
                } else if (iOrdinal == 4) {
                    i7 = (int) oVar.f7950d;
                } else {
                    if (iOrdinal != 5) {
                        throw new IllegalStateException("Value cannot be converted to short: " + oVar.f7947a);
                    }
                    s7 = oVar.f7950d != 0 ? (short) 1 : (short) 0;
                }
                s7 = (short) i7;
            } else {
                s7 = Short.parseShort(oVar.f7948b);
            }
            sArr[i8] = s7;
            oVar = oVar.f7954h;
            i8++;
        }
        return sArr;
    }

    public String j() {
        int iOrdinal = this.f7947a.ordinal();
        if (iOrdinal == 2) {
            return this.f7948b;
        }
        if (iOrdinal == 3) {
            String str = this.f7948b;
            return str != null ? str : Double.toString(this.f7949c);
        }
        if (iOrdinal == 4) {
            String str2 = this.f7948b;
            return str2 != null ? str2 : Long.toString(this.f7950d);
        }
        if (iOrdinal == 5) {
            return this.f7950d != 0 ? "true" : "false";
        }
        if (iOrdinal == 6) {
            return null;
        }
        throw new IllegalStateException("Value cannot be converted to string: " + this.f7947a);
    }

    public o k(int i7) {
        o oVar = this.f7952f;
        while (oVar != null && i7 > 0) {
            i7--;
            oVar = oVar.f7954h;
        }
        return oVar;
    }

    public o l(String str) {
        o oVar = this.f7952f;
        while (oVar != null) {
            String str2 = oVar.f7951e;
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                break;
            }
            oVar = oVar.f7954h;
        }
        return oVar;
    }

    public o m(String str) {
        o oVarL = l(str);
        if (oVarL == null) {
            return null;
        }
        return oVarL.f7952f;
    }

    public float n(int i7) {
        o oVarK = k(i7);
        if (oVarK != null) {
            return oVarK.d();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.f7951e);
    }

    public float o(String str, float f7) {
        o oVarL = l(str);
        return (oVarL == null || !oVarL.E() || oVarL.z()) ? f7 : oVarL.d();
    }

    public short p(int i7) {
        o oVarK = k(i7);
        if (oVarK != null) {
            return oVarK.h();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.f7951e);
    }

    public String q(String str) {
        o oVarL = l(str);
        if (oVarL != null) {
            return oVarL.j();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public String r(String str, String str2) {
        o oVarL = l(str);
        return (oVarL == null || !oVarL.E() || oVarL.z()) ? str2 : oVarL.j();
    }

    public boolean s(String str) {
        return l(str) != null;
    }

    public String toString() {
        String str;
        if (E()) {
            if (this.f7951e == null) {
                return j();
            }
            return this.f7951e + ": " + j();
        }
        StringBuilder sb = new StringBuilder();
        if (this.f7951e == null) {
            str = "";
        } else {
            str = this.f7951e + ": ";
        }
        sb.append(str);
        sb.append(I(p.minimal, 0));
        return sb.toString();
    }

    public boolean u() {
        return this.f7947a == c.array;
    }

    public boolean v() {
        return this.f7947a == c.booleanValue;
    }

    public boolean w() {
        return this.f7947a == c.doubleValue;
    }

    public boolean y() {
        return this.f7947a == c.longValue;
    }

    public boolean z() {
        return this.f7947a == c.nullValue;
    }

    public o(String str) {
        N(str);
    }

    public o(double d8) {
        L(d8, null);
    }

    public o(long j7) {
        M(j7, null);
    }

    public o(double d8, String str) {
        L(d8, str);
    }

    public o(long j7, String str) {
        M(j7, str);
    }

    public o(boolean z7) {
        O(z7);
    }

    public class a implements Iterator, Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        o f7957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        o f7958b;

        public a() {
            this.f7957a = o.this.f7952f;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public o next() {
            o oVar = this.f7957a;
            this.f7958b = oVar;
            if (oVar == null) {
                throw new NoSuchElementException();
            }
            this.f7957a = oVar.f7954h;
            return oVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7957a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            o oVar = this.f7958b;
            o oVar2 = oVar.f7955i;
            if (oVar2 == null) {
                o oVar3 = o.this;
                o oVar4 = oVar.f7954h;
                oVar3.f7952f = oVar4;
                if (oVar4 != null) {
                    oVar4.f7955i = null;
                }
            } else {
                oVar2.f7954h = oVar.f7954h;
                o oVar5 = oVar.f7954h;
                if (oVar5 != null) {
                    oVar5.f7955i = oVar2;
                }
            }
            o oVar6 = o.this;
            oVar6.f7956j--;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this;
        }
    }
}
