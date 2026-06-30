package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.view.Surface;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class GifInfoHandle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile long f10120a;

    static {
        h.b();
    }

    GifInfoHandle() {
    }

    private static native void bindSurface(long j7, Surface surface, long[] jArr);

    static native int createTempNativeFileDescriptor() throws GifIOException;

    static native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z7) throws GifIOException;

    private static native void free(long j7);

    private static native int getCurrentFrameIndex(long j7);

    private static native int getCurrentLoop(long j7);

    private static native int getCurrentPosition(long j7);

    private static native int getDuration(long j7);

    private static native int getHeight(long j7);

    private static native int getLoopCount(long j7);

    private static native int getNativeErrorCode(long j7);

    private static native int getNumberOfFrames(long j7);

    private static native long[] getSavedState(long j7);

    private static native int getWidth(long j7);

    private static int i(FileDescriptor fileDescriptor, boolean z7) throws ErrnoException {
        try {
            int iCreateTempNativeFileDescriptor = createTempNativeFileDescriptor();
            Os.dup2(fileDescriptor, iCreateTempNativeFileDescriptor);
            return iCreateTempNativeFileDescriptor;
        } finally {
            if (z7) {
                Os.close(fileDescriptor);
            }
        }
    }

    private static native boolean isOpaque(long j7);

    private static long o(FileDescriptor fileDescriptor, long j7, boolean z7) throws GifIOException {
        int i7;
        if (Build.VERSION.SDK_INT > 27) {
            try {
                i7 = i(fileDescriptor, z7);
            } catch (Exception e8) {
                throw new GifIOException(c.OPEN_FAILED.f10183b, e8.getMessage());
            }
        } else {
            i7 = extractNativeFileDescriptor(fileDescriptor, z7);
        }
        return openNativeFileDescriptor(i7, j7);
    }

    static native long openFile(String str) throws GifIOException;

    static native long openNativeFileDescriptor(int i7, long j7) throws GifIOException;

    static GifInfoHandle p(ContentResolver contentResolver, Uri uri) throws IOException {
        if ("file".equals(uri.getScheme())) {
            return new GifInfoHandle(uri.getPath());
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return new GifInfoHandle(assetFileDescriptorOpenAssetFileDescriptor);
        }
        throw new IOException("Could not open AssetFileDescriptor for " + uri);
    }

    private static native void postUnbindSurface(long j7);

    private static native long renderFrame(long j7, Bitmap bitmap);

    private static native boolean reset(long j7);

    private static native long restoreRemainder(long j7);

    private static native int restoreSavedState(long j7, long[] jArr, Bitmap bitmap);

    private static native void saveRemainder(long j7);

    private static native void seekToTime(long j7, int i7, Bitmap bitmap);

    private static native void setLoopCount(long j7, char c8);

    private static native void setOptions(long j7, char c8, boolean z7);

    private static native void setSpeedFactor(long j7, float f7);

    void A(float f7) {
        if (f7 <= 0.0f || Float.isNaN(f7)) {
            throw new IllegalArgumentException("Speed factor is not positive");
        }
        if (f7 < 4.656613E-10f) {
            f7 = 4.656613E-10f;
        }
        synchronized (this) {
            setSpeedFactor(this.f10120a, f7);
        }
    }

    void a(Surface surface, long[] jArr) {
        bindSurface(this.f10120a, surface, jArr);
    }

    synchronized int b() {
        return getCurrentFrameIndex(this.f10120a);
    }

    synchronized int c() {
        return getCurrentLoop(this.f10120a);
    }

    synchronized int d() {
        return getCurrentPosition(this.f10120a);
    }

    synchronized int e() {
        return getDuration(this.f10120a);
    }

    synchronized int f() {
        return getHeight(this.f10120a);
    }

    protected void finalize() throws Throwable {
        try {
            r();
        } finally {
            super.finalize();
        }
    }

    synchronized int g() {
        return getLoopCount(this.f10120a);
    }

    synchronized int h() {
        return getNativeErrorCode(this.f10120a);
    }

    synchronized int j() {
        return getNumberOfFrames(this.f10120a);
    }

    synchronized long[] k() {
        return getSavedState(this.f10120a);
    }

    synchronized int l() {
        return getWidth(this.f10120a);
    }

    synchronized boolean m() {
        return isOpaque(this.f10120a);
    }

    synchronized boolean n() {
        return this.f10120a == 0;
    }

    synchronized void q() {
        postUnbindSurface(this.f10120a);
    }

    synchronized void r() {
        free(this.f10120a);
        this.f10120a = 0L;
    }

    synchronized long s(Bitmap bitmap) {
        return renderFrame(this.f10120a, bitmap);
    }

    synchronized boolean t() {
        return reset(this.f10120a);
    }

    synchronized long u() {
        return restoreRemainder(this.f10120a);
    }

    synchronized int v(long[] jArr, Bitmap bitmap) {
        return restoreSavedState(this.f10120a, jArr, bitmap);
    }

    synchronized void w() {
        saveRemainder(this.f10120a);
    }

    synchronized void x(int i7, Bitmap bitmap) {
        seekToTime(this.f10120a, i7, bitmap);
    }

    void y(int i7) {
        if (i7 < 0 || i7 > 65535) {
            throw new IllegalArgumentException("Loop count of range <0, 65535>");
        }
        synchronized (this) {
            setLoopCount(this.f10120a, (char) i7);
        }
    }

    void z(char c8, boolean z7) {
        setOptions(this.f10120a, c8, z7);
    }

    GifInfoHandle(String str) {
        this.f10120a = openFile(str);
    }

    GifInfoHandle(AssetFileDescriptor assetFileDescriptor) {
        try {
            this.f10120a = o(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), false);
        } finally {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }
}
