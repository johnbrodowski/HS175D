package w0;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class o extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f12585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p0.b f12590f;

    public static class a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public a(String str) {
            super(str);
        }
    }

    public o(InputStream inputStream, p0.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i7 = this.f12588d;
        if (i7 != -1) {
            int i8 = this.f12589e - i7;
            int i9 = this.f12587c;
            if (i8 < i9) {
                if (i7 == 0 && i9 > bArr.length && this.f12586b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i9) {
                        i9 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f12590f.d(i9, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f12585a = bArr2;
                    this.f12590f.c(bArr, byte[].class);
                    bArr = bArr2;
                } else if (i7 > 0) {
                    System.arraycopy(bArr, i7, bArr, 0, bArr.length - i7);
                }
                int i10 = this.f12589e - this.f12588d;
                this.f12589e = i10;
                this.f12588d = 0;
                this.f12586b = 0;
                int i11 = inputStream.read(bArr, i10, bArr.length - i10);
                int i12 = this.f12589e;
                if (i11 > 0) {
                    i12 += i11;
                }
                this.f12586b = i12;
                return i11;
            }
        }
        int i13 = inputStream.read(bArr);
        if (i13 > 0) {
            this.f12588d = -1;
            this.f12589e = 0;
            this.f12586b = i13;
        }
        return i13;
    }

    private static IOException d() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f12585a == null || inputStream == null) {
            throw d();
        }
        return (this.f12586b - this.f12589e) + inputStream.available();
    }

    public synchronized void b() {
        this.f12587c = this.f12585a.length;
    }

    public synchronized void c() {
        if (this.f12585a != null) {
            this.f12590f.c(this.f12585a, byte[].class);
            this.f12585a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f12585a != null) {
            this.f12590f.c(this.f12585a, byte[].class);
            this.f12585a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i7) {
        this.f12587c = Math.max(this.f12587c, i7);
        this.f12588d = this.f12589e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f12585a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw d();
        }
        if (this.f12589e >= this.f12586b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f12585a && (bArr = this.f12585a) == null) {
            throw d();
        }
        int i7 = this.f12586b;
        int i8 = this.f12589e;
        if (i7 - i8 <= 0) {
            return -1;
        }
        this.f12589e = i8 + 1;
        return bArr[i8] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f12585a == null) {
            throw new IOException("Stream is closed");
        }
        int i7 = this.f12588d;
        if (-1 == i7) {
            throw new a("Mark has been invalidated, pos: " + this.f12589e + " markLimit: " + this.f12587c);
        }
        this.f12589e = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j7) {
        byte[] bArr = this.f12585a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null) {
            throw d();
        }
        if (j7 < 1) {
            return 0L;
        }
        if (inputStream == null) {
            throw d();
        }
        int i7 = this.f12586b;
        int i8 = this.f12589e;
        if (i7 - i8 >= j7) {
            this.f12589e = (int) (((long) i8) + j7);
            return j7;
        }
        long j8 = i7 - i8;
        this.f12589e = i7;
        if (this.f12588d == -1 || j7 > this.f12587c) {
            return j8 + inputStream.skip(j7 - j8);
        }
        if (a(inputStream, bArr) == -1) {
            return j8;
        }
        int i9 = this.f12586b;
        int i10 = this.f12589e;
        long j9 = j7 - j8;
        if (i9 - i10 >= j9) {
            this.f12589e = (int) (((long) i10) + j9);
            return j7;
        }
        long j10 = (j8 + ((long) i9)) - ((long) i10);
        this.f12589e = i9;
        return j10;
    }

    o(InputStream inputStream, p0.b bVar, int i7) {
        super(inputStream);
        this.f12588d = -1;
        this.f12590f = bVar;
        this.f12585a = (byte[]) bVar.d(i7, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i7, int i8) {
        int i9;
        int i10;
        byte[] bArr2 = this.f12585a;
        if (bArr2 == null) {
            throw d();
        }
        if (i8 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i11 = this.f12589e;
            int i12 = this.f12586b;
            if (i11 < i12) {
                int i13 = i12 - i11 >= i8 ? i8 : i12 - i11;
                System.arraycopy(bArr2, i11, bArr, i7, i13);
                this.f12589e += i13;
                if (i13 == i8 || inputStream.available() == 0) {
                    return i13;
                }
                i7 += i13;
                i9 = i8 - i13;
            } else {
                i9 = i8;
            }
            while (true) {
                if (this.f12588d == -1 && i9 >= bArr2.length) {
                    i10 = inputStream.read(bArr, i7, i9);
                    if (i10 == -1) {
                        return i9 != i8 ? i8 - i9 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i9 != i8 ? i8 - i9 : -1;
                    }
                    if (bArr2 != this.f12585a && (bArr2 = this.f12585a) == null) {
                        throw d();
                    }
                    int i14 = this.f12586b;
                    int i15 = this.f12589e;
                    i10 = i14 - i15 >= i9 ? i9 : i14 - i15;
                    System.arraycopy(bArr2, i15, bArr, i7, i10);
                    this.f12589e += i10;
                }
                i9 -= i10;
                if (i9 == 0) {
                    return i8;
                }
                if (inputStream.available() == 0) {
                    return i8 - i9;
                }
                i7 += i10;
            }
        } else {
            throw d();
        }
    }
}
