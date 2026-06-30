package p3;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class l extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f10062a = new StringBuilder();

    private void a() {
        if (this.f10062a.length() > 0) {
            Log.v("GLSurfaceView", this.f10062a.toString());
            StringBuilder sb = this.f10062a;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            char c8 = cArr[i7 + i9];
            if (c8 == '\n') {
                a();
            } else {
                this.f10062a.append(c8);
            }
        }
    }
}
