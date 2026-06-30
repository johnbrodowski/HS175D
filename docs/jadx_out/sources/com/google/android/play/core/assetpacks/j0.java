package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
final class j0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f3081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3082b;

    j0(InputStream inputStream, long j7) {
        this.f3081a = inputStream;
        this.f3082b = j7;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.f3081a.close();
        this.f3082b = 0L;
    }

    @Override // java.io.InputStream
    public final int read() {
        long j7 = this.f3082b;
        if (j7 <= 0) {
            return -1;
        }
        this.f3082b = j7 - 1;
        return this.f3081a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        long j7 = this.f3082b;
        if (j7 <= 0) {
            return -1;
        }
        int i9 = this.f3081a.read(bArr, i7, (int) Math.min(i8, j7));
        if (i9 != -1) {
            this.f3082b -= (long) i9;
        }
        return i9;
    }
}
