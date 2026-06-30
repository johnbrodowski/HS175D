package okhttp3.logging;

import java.io.EOFException;
import kotlin.jvm.internal.j;
import okio.Buffer;
import s6.f;

/* JADX INFO: loaded from: classes.dex */
public final class Utf8Kt {
    public static final boolean isProbablyUtf8(Buffer isProbablyUtf8) {
        j.e(isProbablyUtf8, "$this$isProbablyUtf8");
        try {
            Buffer buffer = new Buffer();
            isProbablyUtf8.copyTo(buffer, 0L, f.d(isProbablyUtf8.size(), 64L));
            for (int i7 = 0; i7 < 16; i7++) {
                if (buffer.exhausted()) {
                    return true;
                }
                int utf8CodePoint = buffer.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
