package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Enumeration f3158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f3159b;

    public m2(Enumeration enumeration) throws IOException {
        this.f3158a = enumeration;
        a();
    }

    final void a() throws IOException {
        InputStream inputStream = this.f3159b;
        if (inputStream != null) {
            inputStream.close();
        }
        if (this.f3158a.hasMoreElements()) {
            this.f3159b = new FileInputStream((File) this.f3158a.nextElement());
        } else {
            this.f3159b = null;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        InputStream inputStream = this.f3159b;
        if (inputStream != null) {
            inputStream.close();
            this.f3159b = null;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        while (true) {
            InputStream inputStream = this.f3159b;
            if (inputStream == null) {
                return -1;
            }
            int i7 = inputStream.read();
            if (i7 != -1) {
                return i7;
            }
            a();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        if (this.f3159b == null) {
            return -1;
        }
        bArr.getClass();
        if (i7 < 0 || i8 < 0 || i8 > bArr.length - i7) {
            throw new IndexOutOfBoundsException();
        }
        if (i8 == 0) {
            return 0;
        }
        do {
            int i9 = this.f3159b.read(bArr, i7, i8);
            if (i9 > 0) {
                return i9;
            }
            a();
        } while (this.f3159b != null);
        return -1;
    }
}
