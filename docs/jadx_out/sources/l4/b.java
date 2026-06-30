package l4;

import com.hy.syma.model.m;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f8917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8918b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8919c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8920d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f8921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m f8922f;

    public b(InputStream inputStream, c cVar, m mVar) {
        this.f8917a = inputStream;
        this.f8921e = cVar;
        this.f8922f = mVar;
    }

    private int a(int i7) {
        if (i7 > 0) {
            this.f8918b += (long) i7;
        }
        this.f8919c = b(this.f8918b, this.f8919c);
        return i7;
    }

    private long b(long j7, long j8) {
        if (j7 - j8 <= 10240) {
            return j8;
        }
        m mVar = this.f8922f;
        if (mVar != null) {
            mVar.c(j7);
        }
        this.f8921e.a(5, this.f8922f);
        return j7;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f8920d) {
            throw new IOException("already closed");
        }
        this.f8920d = true;
    }

    @Override // java.io.InputStream
    public int read() {
        return a(this.f8917a.read());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) {
        return a(this.f8917a.read(bArr, i7, i8));
    }
}
