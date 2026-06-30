package j1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8584b;

    b(InputStream inputStream, long j7) {
        super(inputStream);
        this.f8583a = j7;
    }

    private int a(int i7) throws IOException {
        if (i7 >= 0) {
            this.f8584b += i7;
        } else if (this.f8583a - ((long) this.f8584b) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f8583a + ", but read: " + this.f8584b);
        }
        return i7;
    }

    public static InputStream b(InputStream inputStream, long j7) {
        return new b(inputStream, j7);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f8583a - ((long) this.f8584b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i7;
        i7 = super.read();
        a(i7 >= 0 ? 1 : -1);
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i7, int i8) {
        return a(super.read(bArr, i7, i8));
    }
}
