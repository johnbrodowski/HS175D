package okio;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.j;
import v6.d;

/* JADX INFO: renamed from: okio.-Platform, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class Platform {
    public static final byte[] asUtf8ToByteArray(String asUtf8ToByteArray) {
        j.e(asUtf8ToByteArray, "$this$asUtf8ToByteArray");
        byte[] bytes = asUtf8ToByteArray.getBytes(d.f12503b);
        j.d(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <R> R m145synchronized(Object lock, q6.a block) {
        R r7;
        j.e(lock, "lock");
        j.e(block, "block");
        synchronized (lock) {
            try {
                r7 = (R) block.invoke();
                i.b(1);
            } catch (Throwable th) {
                i.b(1);
                i.a(1);
                throw th;
            }
        }
        i.a(1);
        return r7;
    }

    public static final String toUtf8String(byte[] toUtf8String) {
        j.e(toUtf8String, "$this$toUtf8String");
        return new String(toUtf8String, d.f12503b);
    }
}
