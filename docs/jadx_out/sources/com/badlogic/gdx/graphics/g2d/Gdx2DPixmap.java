package com.badlogic.gdx.graphics.g2d;

import androidx.core.os.EnvironmentCompat;
import f0.f;
import f0.j;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Gdx2DPixmap implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ByteBuffer f672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long[] f673f;

    public Gdx2DPixmap(byte[] bArr, int i7, int i8, int i9) throws IOException {
        long[] jArr = new long[4];
        this.f673f = jArr;
        ByteBuffer byteBufferLoad = load(jArr, bArr, i7, i8);
        this.f672e = byteBufferLoad;
        if (byteBufferLoad == null) {
            throw new IOException("Error loading pixmap: " + getFailureReason());
        }
        long[] jArr2 = this.f673f;
        this.f668a = jArr2[0];
        this.f669b = (int) jArr2[1];
        this.f670c = (int) jArr2[2];
        int i10 = (int) jArr2[3];
        this.f671d = i10;
        if (i9 == 0 || i9 == i10) {
            return;
        }
        f(i9);
    }

    private static native void clear(long j7, int i7);

    private static native void drawPixmap(long j7, long j8, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14);

    private void f(int i7) {
        Gdx2DPixmap gdx2DPixmap = new Gdx2DPixmap(this.f669b, this.f670c, i7);
        gdx2DPixmap.q(0);
        gdx2DPixmap.g(this, 0, 0, 0, 0, this.f669b, this.f670c);
        dispose();
        this.f668a = gdx2DPixmap.f668a;
        this.f671d = gdx2DPixmap.f671d;
        this.f670c = gdx2DPixmap.f670c;
        this.f673f = gdx2DPixmap.f673f;
        this.f672e = gdx2DPixmap.f672e;
        this.f669b = gdx2DPixmap.f669b;
    }

    private static native void free(long j7);

    public static native String getFailureReason();

    private static String j(int i7) {
        switch (i7) {
            case 1:
                return "alpha";
            case 2:
                return "luminance alpha";
            case 3:
                return "rgb888";
            case 4:
                return "rgba8888";
            case 5:
                return "rgb565";
            case 6:
                return "rgba4444";
            default:
                return EnvironmentCompat.MEDIA_UNKNOWN;
        }
    }

    private static native ByteBuffer load(long[] jArr, byte[] bArr, int i7, int i8);

    private static native ByteBuffer newPixmap(long[] jArr, int i7, int i8, int i9);

    public static int r(int i7) {
        switch (i7) {
            case 1:
                return 6406;
            case 2:
                return 6410;
            case 3:
            case 5:
                return 6407;
            case 4:
            case 6:
                return 6408;
            default:
                throw new j("unknown format: " + i7);
        }
    }

    public static int s(int i7) {
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 4:
                return 5121;
            case 5:
                return 33635;
            case 6:
                return 32819;
            default:
                throw new j("unknown format: " + i7);
        }
    }

    private static native void setBlend(long j7, int i7);

    @Override // f0.f
    public void dispose() {
        free(this.f668a);
    }

    public void e(int i7) {
        clear(this.f668a, i7);
    }

    public void g(Gdx2DPixmap gdx2DPixmap, int i7, int i8, int i9, int i10, int i11, int i12) {
        drawPixmap(gdx2DPixmap.f668a, this.f668a, i7, i8, i11, i12, i9, i10, i11, i12);
    }

    public void h(Gdx2DPixmap gdx2DPixmap, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        drawPixmap(gdx2DPixmap.f668a, this.f668a, i7, i8, i9, i10, i11, i12, i13, i14);
    }

    public int i() {
        return this.f671d;
    }

    public int k() {
        return l();
    }

    public int l() {
        return r(this.f671d);
    }

    public int m() {
        return s(this.f671d);
    }

    public int n() {
        return this.f670c;
    }

    public ByteBuffer o() {
        return this.f672e;
    }

    public int p() {
        return this.f669b;
    }

    public void q(int i7) {
        setBlend(this.f668a, i7);
    }

    public Gdx2DPixmap(int i7, int i8, int i9) {
        long[] jArr = new long[4];
        this.f673f = jArr;
        ByteBuffer byteBufferNewPixmap = newPixmap(jArr, i7, i8, i9);
        this.f672e = byteBufferNewPixmap;
        if (byteBufferNewPixmap != null) {
            long[] jArr2 = this.f673f;
            this.f668a = jArr2[0];
            this.f669b = (int) jArr2[1];
            this.f670c = (int) jArr2[2];
            this.f671d = (int) jArr2[3];
            return;
        }
        throw new j("Unable to allocate memory for pixmap: " + i7 + "x" + i8 + ", " + j(i9));
    }
}
