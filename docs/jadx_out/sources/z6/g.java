package z6;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f13316a;

    public g(OutputStream outputStream) {
        super(outputStream);
        this.f13316a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int i7) {
        if (i7 != 10) {
            if (i7 == 13) {
                this.f13316a = true;
                ((FilterOutputStream) this).out.write(13);
                return;
            }
        } else if (!this.f13316a) {
            ((FilterOutputStream) this).out.write(13);
        }
        this.f13316a = false;
        ((FilterOutputStream) this).out.write(i7);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i7, int i8) {
        while (true) {
            int i9 = i8 - 1;
            if (i8 > 0) {
                int i10 = i7 + 1;
                write(bArr[i7]);
                i7 = i10;
                i8 = i9;
            }
        }
    }
}
