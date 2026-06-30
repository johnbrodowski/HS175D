package x4;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class o extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f12986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f12987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected byte[] f12988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f12989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected OutputStream f12990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f12992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f12993h;

    public o(OutputStream outputStream, int i7) {
        this(outputStream, i7, false);
    }

    public synchronized void a() {
        if (this.f12991f) {
            return;
        }
        if (!this.f12989d) {
            throw null;
        }
        try {
            this.f12992g.b();
        } catch (Exception unused) {
        }
        this.f12991f = true;
    }

    public void b() throws IOException {
        if (this.f12989d) {
            write("".getBytes(), 0, 0);
        } else {
            this.f12992g.b();
        }
        flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            b();
        } catch (IOException unused) {
        } catch (Throwable th) {
            a();
            this.f12990e.close();
            this.f12990e = null;
            throw th;
        }
        a();
        this.f12990e.close();
        this.f12990e = null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f12990e.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i7) {
        byte[] bArr = this.f12993h;
        bArr[0] = (byte) i7;
        write(bArr, 0, 1);
    }

    public o(OutputStream outputStream, int i7, boolean z7) {
        super(outputStream);
        this.f12986a = 512;
        this.f12987b = 0;
        this.f12988c = new byte[512];
        this.f12991f = false;
        this.f12993h = new byte[1];
        this.f12990e = outputStream;
        this.f12992g = new f(outputStream, new e(i7, z7));
        this.f12989d = true;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i7, int i8) {
        if (i8 == 0) {
            return;
        }
        if (this.f12989d) {
            this.f12992g.write(bArr, i7, i8);
            return;
        }
        throw null;
    }
}
