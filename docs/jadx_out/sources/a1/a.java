package a1;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import k0.a;
import l0.f;
import l0.j;
import l0.k;

/* JADX INFO: loaded from: classes.dex */
public class a implements k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C0000a f70g = new C0000a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l0.i f71h = l0.i.f("com.bumptech.glide.load.resource.gif.ByteBufferGifDecoder.DisableAnimation", Boolean.FALSE);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final b f72i = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f73a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f74b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f75c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p0.d f76d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0000a f77e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a1.b f78f;

    /* JADX INFO: renamed from: a1.a$a, reason: collision with other inner class name */
    static class C0000a {
        C0000a() {
        }

        public k0.a a(a.InterfaceC0079a interfaceC0079a, k0.c cVar, ByteBuffer byteBuffer, int i7) {
            return new k0.e(interfaceC0079a, cVar, byteBuffer, i7);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f79a = j1.i.d(0);

        b() {
        }

        public synchronized k0.d a(ByteBuffer byteBuffer) {
            k0.d dVar;
            try {
                dVar = (k0.d) this.f79a.poll();
                if (dVar == null) {
                    dVar = new k0.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVar.p(byteBuffer);
        }

        public synchronized void b(k0.d dVar) {
            dVar.a();
            this.f79a.offer(dVar);
        }
    }

    public a(Context context, List list, p0.d dVar, p0.b bVar) {
        this(context, list, dVar, bVar, f72i, f70g);
    }

    private e c(ByteBuffer byteBuffer, int i7, int i8, k0.d dVar) {
        long jB = j1.d.b();
        k0.c cVarC = dVar.c();
        if (cVarC.b() <= 0 || cVarC.c() != 0) {
            return null;
        }
        k0.a aVarA = this.f77e.a(this.f78f, cVarC, byteBuffer, e(cVarC, i7, i8));
        aVarA.c();
        Bitmap bitmapB = aVarA.b();
        if (bitmapB == null) {
            return null;
        }
        c cVar = new c(this.f73a, aVarA, this.f76d, v0.b.c(), i7, i8, bitmapB);
        if (Log.isLoggable("BufferGifDecoder", 2)) {
            Log.v("BufferGifDecoder", "Decoded GIF from stream in " + j1.d.a(jB));
        }
        return new e(cVar);
    }

    private static int e(k0.c cVar, int i7, int i8) {
        int iMin = Math.min(cVar.a() / i8, cVar.d() / i7);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2)) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i7 + "x" + i8 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // l0.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e a(ByteBuffer byteBuffer, int i7, int i8, j jVar) {
        k0.d dVarA = this.f75c.a(byteBuffer);
        try {
            return c(byteBuffer, i7, i8, dVarA);
        } finally {
            this.f75c.b(dVarA);
        }
    }

    @Override // l0.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, j jVar) {
        return !((Boolean) jVar.c(f71h)).booleanValue() && l0.g.c(this.f74b, byteBuffer) == f.a.GIF;
    }

    a(Context context, List list, p0.d dVar, p0.b bVar, b bVar2, C0000a c0000a) {
        this.f73a = context.getApplicationContext();
        this.f74b = list;
        this.f76d = dVar;
        this.f77e = c0000a;
        this.f78f = new a1.b(dVar, bVar);
        this.f75c = bVar2;
    }
}
