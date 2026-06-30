package x4;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class f extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final e f12874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f12875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f12878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f12879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12880g;

    public f(OutputStream outputStream, e eVar) {
        this(outputStream, eVar, 512, true);
    }

    protected int a(int i7) throws IOException {
        e eVar = this.f12874a;
        byte[] bArr = this.f12875b;
        eVar.m(bArr, 0, bArr.length);
        int iA = this.f12874a.a(i7);
        if (iA == -5 ? this.f12874a.f12996c > 0 || i7 == 4 : !(iA == 0 || iA == 1)) {
            throw new IOException("failed to deflate");
        }
        int i8 = this.f12874a.f12999f;
        if (i8 > 0) {
            ((FilterOutputStream) this).out.write(this.f12875b, 0, i8);
        }
        return iA;
    }

    public void b() {
        while (!this.f12874a.o()) {
            a(4);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f12876c) {
            return;
        }
        b();
        if (this.f12879f) {
            this.f12874a.n();
        }
        if (this.f12880g) {
            ((FilterOutputStream) this).out.close();
        }
        this.f12876c = true;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        int iA;
        if (this.f12877d && !this.f12874a.o()) {
            do {
                iA = a(2);
                if (this.f12874a.f12999f < this.f12875b.length) {
                    break;
                }
            } while (iA != 1);
        }
        ((FilterOutputStream) this).out.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i7) {
        byte[] bArr = this.f12878e;
        bArr[0] = (byte) (i7 & 255);
        write(bArr, 0, 1);
    }

    public f(OutputStream outputStream, e eVar, int i7, boolean z7) {
        super(outputStream);
        this.f12876c = false;
        this.f12877d = false;
        this.f12878e = new byte[1];
        this.f12879f = false;
        this.f12880g = true;
        if (outputStream == null || eVar == null) {
            throw null;
        }
        if (i7 <= 0) {
            throw new IllegalArgumentException("buffer size must be greater than 0");
        }
        this.f12874a = eVar;
        this.f12875b = new byte[i7];
        this.f12880g = z7;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i7, int i8) {
        if (this.f12874a.o()) {
            throw new IOException("finished");
        }
        if (((i7 < 0) | (i8 < 0)) || (i7 + i8 > bArr.length)) {
            throw new IndexOutOfBoundsException();
        }
        if (i8 == 0) {
            return;
        }
        int i9 = this.f12877d ? 2 : 0;
        this.f12874a.l(bArr, i7, i8, true);
        while (this.f12874a.f12996c > 0 && a(i9) != 1) {
        }
    }
}
