package j1;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class c extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue f8585c = i.d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f8586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f8587b;

    c() {
    }

    public static c b(InputStream inputStream) {
        c cVar;
        Queue queue = f8585c;
        synchronized (queue) {
            cVar = (c) queue.poll();
        }
        if (cVar == null) {
            cVar = new c();
        }
        cVar.d(inputStream);
        return cVar;
    }

    public IOException a() {
        return this.f8587b;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f8586a.available();
    }

    public void c() {
        this.f8587b = null;
        this.f8586a = null;
        Queue queue = f8585c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f8586a.close();
    }

    void d(InputStream inputStream) {
        this.f8586a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i7) {
        this.f8586a.mark(i7);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f8586a.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f8586a.read(bArr);
        } catch (IOException e8) {
            this.f8587b = e8;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f8586a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j7) {
        try {
            return this.f8586a.skip(j7);
        } catch (IOException e8) {
            this.f8587b = e8;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) {
        try {
            return this.f8586a.read(bArr, i7, i8);
        } catch (IOException e8) {
            this.f8587b = e8;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f8586a.read();
        } catch (IOException e8) {
            this.f8587b = e8;
            return -1;
        }
    }
}
