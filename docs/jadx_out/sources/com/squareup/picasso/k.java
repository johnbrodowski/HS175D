package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
final class k extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f6976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f6978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f6980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6982g;

    k(InputStream inputStream) {
        this(inputStream, 4096);
    }

    private void d(long j7) {
        try {
            long j8 = this.f6978c;
            long j9 = this.f6977b;
            if (j8 >= j9 || j9 > this.f6979d) {
                this.f6978c = j9;
                this.f6976a.mark((int) (j7 - j9));
            } else {
                this.f6976a.reset();
                this.f6976a.mark((int) (j7 - this.f6978c));
                e(this.f6978c, this.f6977b);
            }
            this.f6979d = j7;
        } catch (IOException e8) {
            throw new IllegalStateException("Unable to mark: " + e8);
        }
    }

    private void e(long j7, long j8) throws IOException {
        while (j7 < j8) {
            long jSkip = this.f6976a.skip(j8 - j7);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j7 += jSkip;
        }
    }

    public void a(boolean z7) {
        this.f6981f = z7;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f6976a.available();
    }

    public void b(long j7) throws IOException {
        if (this.f6977b > this.f6979d || j7 < this.f6978c) {
            throw new IOException("Cannot reset");
        }
        this.f6976a.reset();
        e(this.f6978c, j7);
        this.f6977b = j7;
    }

    public long c(int i7) {
        long j7 = this.f6977b + ((long) i7);
        if (this.f6979d < j7) {
            d(j7);
        }
        return this.f6977b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6976a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i7) {
        this.f6980e = c(i7);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f6976a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (!this.f6981f) {
            long j7 = this.f6977b + 1;
            long j8 = this.f6979d;
            if (j7 > j8) {
                d(j8 + ((long) this.f6982g));
            }
        }
        int i7 = this.f6976a.read();
        if (i7 != -1) {
            this.f6977b++;
        }
        return i7;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        b(this.f6980e);
    }

    @Override // java.io.InputStream
    public long skip(long j7) throws IOException {
        if (!this.f6981f) {
            long j8 = this.f6977b;
            if (j8 + j7 > this.f6979d) {
                d(j8 + j7 + ((long) this.f6982g));
            }
        }
        long jSkip = this.f6976a.skip(j7);
        this.f6977b += jSkip;
        return jSkip;
    }

    k(InputStream inputStream, int i7) {
        this(inputStream, i7, 1024);
    }

    private k(InputStream inputStream, int i7, int i8) {
        this.f6980e = -1L;
        this.f6981f = true;
        this.f6982g = -1;
        this.f6976a = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, i7);
        this.f6982g = i8;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        if (!this.f6981f) {
            long j7 = this.f6977b;
            if (((long) bArr.length) + j7 > this.f6979d) {
                d(j7 + ((long) bArr.length) + ((long) this.f6982g));
            }
        }
        int i7 = this.f6976a.read(bArr);
        if (i7 != -1) {
            this.f6977b += (long) i7;
        }
        return i7;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        if (!this.f6981f) {
            long j7 = this.f6977b;
            long j8 = i8;
            if (j7 + j8 > this.f6979d) {
                d(j7 + j8 + ((long) this.f6982g));
            }
        }
        int i9 = this.f6976a.read(bArr, i7, i8);
        if (i9 != -1) {
            this.f6977b += (long) i9;
        }
        return i9;
    }
}
