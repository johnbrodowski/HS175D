package z6;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e extends PushbackInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f13311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f13312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final byte[] f13313d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13314a;

    static {
        String property = System.getProperty("line.separator");
        f13312c = property;
        f13311b = property.equals("\r\n");
        f13313d = property.getBytes();
    }

    public e(InputStream inputStream) {
        super(inputStream, f13313d.length + 1);
        this.f13314a = 0;
    }

    private int a() throws IOException {
        int i7 = super.read();
        if (i7 != 13) {
            return i7;
        }
        int i8 = super.read();
        if (i8 != 10) {
            if (i8 != -1) {
                unread(i8);
            }
            return 13;
        }
        unread(f13313d);
        this.f13314a--;
        return super.read();
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        if (((PushbackInputStream) this).in != null) {
            return (((PushbackInputStream) this).buf.length - ((PushbackInputStream) this).pos) + ((PushbackInputStream) this).in.available();
        }
        throw new IOException("Stream closed");
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        return f13311b ? super.read() : a();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9;
        if (f13311b) {
            return super.read(bArr, i7, i8);
        }
        if (i8 < 1) {
            return 0;
        }
        int iAvailable = available();
        if (i8 > iAvailable) {
            i8 = iAvailable;
        }
        this.f13314a = i8;
        if (i8 < 1) {
            this.f13314a = 1;
        }
        int iA = a();
        if (iA == -1) {
            return -1;
        }
        int i10 = i7;
        while (true) {
            i9 = i10 + 1;
            bArr[i10] = (byte) iA;
            int i11 = this.f13314a - 1;
            this.f13314a = i11;
            if (i11 <= 0 || (iA = a()) == -1) {
                break;
            }
            i10 = i9;
        }
        return i9 - i7;
    }
}
