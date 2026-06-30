package f0;

import java.util.Arrays;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
public class f0 implements Appendable, CharSequence {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f7883c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f7884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7885b;

    public f0() {
        this.f7884a = new char[16];
    }

    public static int A(long j7, int i7) {
        int i8 = j7 < 0 ? 2 : 1;
        while (true) {
            j7 /= (long) i7;
            if (j7 == 0) {
                return i8;
            }
            i8++;
        }
    }

    private void w(int i7) {
        char[] cArr = this.f7884a;
        int length = (cArr.length >> 1) + cArr.length + 2;
        if (i7 <= length) {
            i7 = length;
        }
        char[] cArr2 = new char[i7];
        System.arraycopy(cArr, 0, cArr2, 0, this.f7885b);
        this.f7884a = cArr2;
    }

    private void y(int i7, int i8) {
        char[] cArr = this.f7884a;
        int length = cArr.length;
        int i9 = this.f7885b;
        if (length - i9 >= i7) {
            System.arraycopy(cArr, i8, cArr, i7 + i8, i9 - i8);
            return;
        }
        int i10 = i9 + i7;
        int length2 = (cArr.length << 1) + 2;
        if (i10 <= length2) {
            i10 = length2;
        }
        char[] cArr2 = new char[i10];
        System.arraycopy(cArr, 0, cArr2, 0, i8);
        System.arraycopy(this.f7884a, i8, cArr2, i7 + i8, this.f7885b - i8);
        this.f7884a = cArr2;
    }

    public static int z(int i7, int i8) {
        int i9 = i7 < 0 ? 2 : 1;
        while (true) {
            i7 /= i8;
            if (i7 == 0) {
                return i9;
            }
            i9++;
        }
    }

    public f0 B(char c8, String str) {
        int length = str.length();
        int i7 = 0;
        while (i7 != this.f7885b) {
            if (this.f7884a[i7] == c8) {
                C(i7, i7 + 1, str);
                i7 += length;
            } else {
                i7++;
            }
        }
        return this;
    }

    final void C(int i7, int i8, String str) {
        if (i7 >= 0) {
            int i9 = this.f7885b;
            if (i8 > i9) {
                i8 = i9;
            }
            if (i8 > i7) {
                int length = str.length();
                int i10 = (i8 - i7) - length;
                if (i10 > 0) {
                    char[] cArr = this.f7884a;
                    System.arraycopy(cArr, i8, cArr, i7 + length, this.f7885b - i8);
                } else if (i10 < 0) {
                    y(-i10, i8);
                }
                str.getChars(0, length, this.f7884a, i7);
                this.f7885b -= i10;
                return;
            }
            if (i7 == i8) {
                str.getClass();
                x(i7, str);
                return;
            }
        }
        throw new StringIndexOutOfBoundsException();
    }

    public void D(int i7) {
        if (i7 < 0) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        char[] cArr = this.f7884a;
        if (i7 > cArr.length) {
            w(i7);
        } else {
            int i8 = this.f7885b;
            if (i8 < i7) {
                Arrays.fill(cArr, i8, i7, (char) 0);
            }
        }
        this.f7885b = i7;
    }

    public String E(int i7, int i8) {
        if (i7 < 0 || i7 > i8 || i8 > this.f7885b) {
            throw new StringIndexOutOfBoundsException();
        }
        return i7 == i8 ? "" : new String(this.f7884a, i7, i8 - i7);
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f0 append(char c8) {
        q(c8);
        return this;
    }

    public f0 b(double d8) {
        s(Double.toString(d8));
        return this;
    }

    public f0 c(float f7) {
        s(Float.toString(f7));
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i7) {
        if (i7 < 0 || i7 >= this.f7885b) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        return this.f7884a[i7];
    }

    public f0 d(int i7) {
        return e(i7, 0);
    }

    public f0 e(int i7, int i8) {
        return f(i7, i8, '0');
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f0 f0Var = (f0) obj;
        int i7 = this.f7885b;
        if (i7 != f0Var.f7885b) {
            return false;
        }
        char[] cArr = this.f7884a;
        char[] cArr2 = f0Var.f7884a;
        for (int i8 = 0; i8 < i7; i8++) {
            if (cArr[i8] != cArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public f0 f(int i7, int i8, char c8) {
        if (i7 == Integer.MIN_VALUE) {
            s("-2147483648");
            return this;
        }
        if (i7 < 0) {
            q('-');
            i7 = -i7;
        }
        if (i8 > 1) {
            for (int iZ = i8 - z(i7, 10); iZ > 0; iZ--) {
                append(c8);
            }
        }
        if (i7 >= 10000) {
            if (i7 >= 1000000000) {
                q(f7883c[(int) ((((long) i7) % RealConnection.IDLE_CONNECTION_HEALTHY_NS) / 1000000000)]);
            }
            if (i7 >= 100000000) {
                q(f7883c[(i7 % Http2Connection.DEGRADED_PONG_TIMEOUT_NS) / 100000000]);
            }
            if (i7 >= 10000000) {
                q(f7883c[(i7 % 100000000) / 10000000]);
            }
            if (i7 >= 1000000) {
                q(f7883c[(i7 % 10000000) / 1000000]);
            }
            if (i7 >= 100000) {
                q(f7883c[(i7 % 1000000) / 100000]);
            }
            q(f7883c[(i7 % 100000) / 10000]);
        }
        if (i7 >= 1000) {
            q(f7883c[(i7 % 10000) / 1000]);
        }
        if (i7 >= 100) {
            q(f7883c[(i7 % 1000) / 100]);
        }
        if (i7 >= 10) {
            q(f7883c[(i7 % 100) / 10]);
        }
        q(f7883c[i7 % 10]);
        return this;
    }

    public f0 g(long j7) {
        return h(j7, 0);
    }

    public f0 h(long j7, int i7) {
        return i(j7, i7, '0');
    }

    public int hashCode() {
        return ((this.f7885b + 31) * 31) + Arrays.hashCode(this.f7884a);
    }

    public f0 i(long j7, int i7, char c8) {
        if (j7 == Long.MIN_VALUE) {
            s("-9223372036854775808");
            return this;
        }
        if (j7 < 0) {
            q('-');
            j7 = -j7;
        }
        if (i7 > 1) {
            for (int iA = i7 - A(j7, 10); iA > 0; iA--) {
                append(c8);
            }
        }
        if (j7 >= 10000) {
            if (j7 >= 1000000000000000000L) {
                q(f7883c[(int) ((j7 % 1.0E19d) / 1.0E18d)]);
            }
            if (j7 >= 100000000000000000L) {
                q(f7883c[(int) ((j7 % 1000000000000000000L) / 100000000000000000L)]);
            }
            if (j7 >= 10000000000000000L) {
                q(f7883c[(int) ((j7 % 100000000000000000L) / 10000000000000000L)]);
            }
            if (j7 >= 1000000000000000L) {
                q(f7883c[(int) ((j7 % 10000000000000000L) / 1000000000000000L)]);
            }
            if (j7 >= 100000000000000L) {
                q(f7883c[(int) ((j7 % 1000000000000000L) / 100000000000000L)]);
            }
            if (j7 >= 10000000000000L) {
                q(f7883c[(int) ((j7 % 100000000000000L) / 10000000000000L)]);
            }
            if (j7 >= 1000000000000L) {
                q(f7883c[(int) ((j7 % 10000000000000L) / 1000000000000L)]);
            }
            if (j7 >= 100000000000L) {
                q(f7883c[(int) ((j7 % 1000000000000L) / 100000000000L)]);
            }
            if (j7 >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                q(f7883c[(int) ((j7 % 100000000000L) / RealConnection.IDLE_CONNECTION_HEALTHY_NS)]);
            }
            if (j7 >= 1000000000) {
                q(f7883c[(int) ((j7 % RealConnection.IDLE_CONNECTION_HEALTHY_NS) / 1000000000)]);
            }
            if (j7 >= 100000000) {
                q(f7883c[(int) ((j7 % 1000000000) / 100000000)]);
            }
            if (j7 >= 10000000) {
                q(f7883c[(int) ((j7 % 100000000) / 10000000)]);
            }
            if (j7 >= 1000000) {
                q(f7883c[(int) ((j7 % 10000000) / 1000000)]);
            }
            if (j7 >= 100000) {
                q(f7883c[(int) ((j7 % 1000000) / 100000)]);
            }
            q(f7883c[(int) ((j7 % 100000) / 10000)]);
        }
        if (j7 >= 1000) {
            q(f7883c[(int) ((j7 % 10000) / 1000)]);
        }
        if (j7 >= 100) {
            q(f7883c[(int) ((j7 % 1000) / 100)]);
        }
        if (j7 >= 10) {
            q(f7883c[(int) ((j7 % 100) / 10)]);
        }
        q(f7883c[(int) (j7 % 10)]);
        return this;
    }

    public boolean isEmpty() {
        return this.f7885b == 0;
    }

    public f0 j(f0 f0Var) {
        if (f0Var == null) {
            v();
        } else {
            u(f0Var.f7884a, 0, f0Var.f7885b);
        }
        return this;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f0 append(CharSequence charSequence) {
        if (charSequence == null) {
            v();
        } else if (charSequence instanceof f0) {
            f0 f0Var = (f0) charSequence;
            u(f0Var.f7884a, 0, f0Var.f7885b);
        } else {
            s(charSequence.toString());
        }
        return this;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public f0 append(CharSequence charSequence, int i7, int i8) {
        r(charSequence, i7, i8);
        return this;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f7885b;
    }

    public f0 m(Object obj) {
        if (obj == null) {
            v();
        } else {
            s(obj.toString());
        }
        return this;
    }

    public f0 n(String str) {
        s(str);
        return this;
    }

    public f0 o(boolean z7) {
        s(z7 ? "true" : "false");
        return this;
    }

    public f0 p(char[] cArr) {
        t(cArr);
        return this;
    }

    final void q(char c8) {
        int i7 = this.f7885b;
        if (i7 == this.f7884a.length) {
            w(i7 + 1);
        }
        char[] cArr = this.f7884a;
        int i8 = this.f7885b;
        this.f7885b = i8 + 1;
        cArr[i8] = c8;
    }

    final void r(CharSequence charSequence, int i7, int i8) {
        if (charSequence == null) {
            charSequence = "null";
        }
        if (i7 < 0 || i8 < 0 || i7 > i8 || i8 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        s(charSequence.subSequence(i7, i8).toString());
    }

    final void s(String str) {
        if (str == null) {
            v();
            return;
        }
        int length = str.length();
        int i7 = this.f7885b + length;
        if (i7 > this.f7884a.length) {
            w(i7);
        }
        str.getChars(0, length, this.f7884a, this.f7885b);
        this.f7885b = i7;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i7, int i8) {
        return E(i7, i8);
    }

    final void t(char[] cArr) {
        int length = this.f7885b + cArr.length;
        if (length > this.f7884a.length) {
            w(length);
        }
        System.arraycopy(cArr, 0, this.f7884a, this.f7885b, cArr.length);
        this.f7885b = length;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        int i7 = this.f7885b;
        return i7 == 0 ? "" : new String(this.f7884a, 0, i7);
    }

    final void u(char[] cArr, int i7, int i8) {
        if (i7 > cArr.length || i7 < 0) {
            throw new ArrayIndexOutOfBoundsException("Offset out of bounds: " + i7);
        }
        if (i8 < 0 || cArr.length - i7 < i8) {
            throw new ArrayIndexOutOfBoundsException("Length out of bounds: " + i8);
        }
        int i9 = this.f7885b + i8;
        if (i9 > this.f7884a.length) {
            w(i9);
        }
        System.arraycopy(cArr, i7, this.f7884a, this.f7885b, i8);
        this.f7885b = i9;
    }

    final void v() {
        int i7 = this.f7885b + 4;
        if (i7 > this.f7884a.length) {
            w(i7);
        }
        char[] cArr = this.f7884a;
        int i8 = this.f7885b;
        cArr[i8] = 'n';
        cArr[i8 + 1] = 'u';
        cArr[i8 + 2] = 'l';
        this.f7885b = i8 + 4;
        cArr[i8 + 3] = 'l';
    }

    final void x(int i7, String str) {
        if (i7 < 0 || i7 > this.f7885b) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        if (length != 0) {
            y(length, i7);
            str.getChars(0, length, this.f7884a, i7);
            this.f7885b += length;
        }
    }

    public f0(int i7) {
        if (i7 >= 0) {
            this.f7884a = new char[i7];
            return;
        }
        throw new NegativeArraySizeException();
    }

    public f0(String str) {
        int length = str.length();
        this.f7885b = length;
        char[] cArr = new char[length + 16];
        this.f7884a = cArr;
        str.getChars(0, length, cArr, 0);
    }
}
