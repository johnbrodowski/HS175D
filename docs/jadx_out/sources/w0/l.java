package w0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import l0.f;
import o0.s;
import w0.k;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0.i f12570e = l0.i.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", l0.b.f8864c);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l0.i f12571f = l0.i.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", k.f12562c);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l0.i f12572g = l0.i.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", Boolean.FALSE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set f12573h = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final b f12574i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Set f12575j = Collections.unmodifiableSet(EnumSet.of(f.a.JPEG, f.a.PNG_A, f.a.PNG));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Queue f12576k = j1.i.d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0.d f12577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f12578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.b f12579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f12580d;

    public interface b {
        void a(p0.d dVar, Bitmap bitmap);

        void b();
    }

    public l(List list, DisplayMetrics displayMetrics, p0.d dVar, p0.b bVar) {
        this.f12580d = list;
        this.f12578b = (DisplayMetrics) j1.h.d(displayMetrics);
        this.f12577a = (p0.d) j1.h.d(dVar);
        this.f12579c = (p0.b) j1.h.d(bVar);
    }

    static void a(k kVar, int i7, int i8, int i9, int i10, int i11, BitmapFactory.Options options) {
        if (i8 <= 0 || i9 <= 0) {
            return;
        }
        float fB = (i7 == 90 || i7 == 270) ? kVar.b(i9, i8, i10, i11) : kVar.b(i8, i9, i10, i11);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + kVar);
        }
        k.g gVarA = kVar.a(i8, i9, i10, i11);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        int i12 = i8 / ((int) ((i8 * fB) + 0.5f));
        int i13 = i9 / ((int) ((i9 * fB) + 0.5f));
        k.g gVar = k.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(i12, i13) : Math.min(i12, i13)));
        if (gVarA == gVar && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        float f7 = iMax * fB;
        options.inSampleSize = iMax;
        options.inTargetDensity = (int) ((1000.0f * f7) + 0.5f);
        options.inDensity = 1000;
        if (m(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i8 + "x" + i9 + "], target: [" + i10 + "x" + i11 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + f7 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private Bitmap d(InputStream inputStream, BitmapFactory.Options options, k kVar, l0.b bVar, int i7, int i8, boolean z7, b bVar2) throws IOException {
        String str;
        int iRound;
        int i9;
        int i10;
        int[] iArrI = i(inputStream, options, bVar2);
        int i11 = iArrI[0];
        int i12 = iArrI[1];
        String str2 = options.outMimeType;
        int iA = l0.g.a(this.f12580d, inputStream, this.f12579c);
        int iG = q.g(iA);
        Bitmap.Config configG = g(inputStream, bVar);
        options.inPreferredConfig = configG;
        if (configG != Bitmap.Config.ARGB_8888) {
            options.inDither = true;
        }
        int i13 = i7 == Integer.MIN_VALUE ? i11 : i7;
        int i14 = i8 == Integer.MIN_VALUE ? i12 : i8;
        a(kVar, iG, i11, i12, i13, i14, options);
        if (s(inputStream)) {
            if (z7) {
                str = "Downsampler";
                i10 = i13;
                iRound = i14;
            } else {
                float f7 = m(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i15 = options.inSampleSize;
                float f8 = i15;
                int iCeil = (int) Math.ceil(i11 / f8);
                int iCeil2 = (int) Math.ceil(i12 / f8);
                int iRound2 = Math.round(iCeil * f7);
                iRound = Math.round(iCeil2 * f7);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound2);
                    sb.append("x");
                    sb.append(iRound);
                    i9 = iRound2;
                    sb.append("] for source [");
                    sb.append(i11);
                    sb.append("x");
                    sb.append(i12);
                    sb.append("], sampleSize: ");
                    sb.append(i15);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f7);
                    Log.v(str, sb.toString());
                } else {
                    i9 = iRound2;
                }
                i10 = i9;
            }
            if (i10 > 0 && iRound > 0) {
                r(options, this.f12577a, i10, iRound);
            }
        } else {
            str = "Downsampler";
        }
        Bitmap bitmapE = e(inputStream, options, bVar2);
        bVar2.a(this.f12577a, bitmapE);
        if (Log.isLoggable(str, 2)) {
            n(i11, i12, str2, options, bitmapE, i7, i8);
        }
        if (bitmapE == null) {
            return null;
        }
        bitmapE.setDensity(this.f12578b.densityDpi);
        Bitmap bitmapJ = q.j(this.f12577a, bitmapE, iA);
        if (bitmapE.equals(bitmapJ)) {
            return bitmapJ;
        }
        this.f12577a.d(bitmapE);
        return bitmapJ;
    }

    private static Bitmap e(InputStream inputStream, BitmapFactory.Options options, b bVar) throws IOException {
        if (options.inJustDecodeBounds) {
            inputStream.mark(5242880);
        } else {
            bVar.b();
        }
        int i7 = options.outWidth;
        int i8 = options.outHeight;
        String str = options.outMimeType;
        q.f().lock();
        try {
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                q.f().unlock();
                if (options.inJustDecodeBounds) {
                    inputStream.reset();
                }
                return bitmapDecodeStream;
            } catch (IllegalArgumentException e8) {
                throw o(e8, i7, i8, str, options);
            }
        } catch (Throwable th) {
            q.f().unlock();
            throw th;
        }
    }

    private static String f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private Bitmap.Config g(InputStream inputStream, l0.b bVar) {
        boolean zA;
        if (bVar == l0.b.PREFER_ARGB_8888) {
            return Bitmap.Config.ARGB_8888;
        }
        try {
            zA = l0.g.b(this.f12580d, inputStream, this.f12579c).a();
        } catch (IOException e8) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e8);
            }
            zA = false;
        }
        return zA ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
    }

    private static synchronized BitmapFactory.Options h() {
        BitmapFactory.Options options;
        Queue queue = f12576k;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            q(options);
        }
        return options;
    }

    private static int[] i(InputStream inputStream, BitmapFactory.Options options, b bVar) throws IOException {
        options.inJustDecodeBounds = true;
        e(inputStream, options, bVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String j(BitmapFactory.Options options) {
        return f(options.inBitmap);
    }

    private static boolean m(BitmapFactory.Options options) {
        int i7;
        int i8 = options.inTargetDensity;
        return i8 > 0 && (i7 = options.inDensity) > 0 && i8 != i7;
    }

    private static void n(int i7, int i8, String str, BitmapFactory.Options options, Bitmap bitmap, int i9, int i10) {
        Log.v("Downsampler", "Decoded " + f(bitmap) + " from [" + i7 + "x" + i8 + "] " + str + " with inBitmap " + j(options) + " for [" + i9 + "x" + i10 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName());
    }

    private static IOException o(IllegalArgumentException illegalArgumentException, int i7, int i8, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i7 + ", outHeight: " + i8 + ", outMimeType: " + str + ", inBitmap: " + j(options), illegalArgumentException);
    }

    private static void p(BitmapFactory.Options options) {
        q(options);
        Queue queue = f12576k;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void q(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static void r(BitmapFactory.Options options, p0.d dVar, int i7, int i8) {
        options.inBitmap = dVar.e(i7, i8, options.inPreferredConfig);
    }

    private boolean s(InputStream inputStream) {
        return true;
    }

    public s b(InputStream inputStream, int i7, int i8, l0.j jVar) {
        return c(inputStream, i7, i8, jVar, f12574i);
    }

    public s c(InputStream inputStream, int i7, int i8, l0.j jVar, b bVar) {
        j1.h.a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f12579c.d(65536, byte[].class);
        BitmapFactory.Options optionsH = h();
        optionsH.inTempStorage = bArr;
        try {
            return e.e(d(inputStream, optionsH, (k) jVar.c(f12571f), (l0.b) jVar.c(f12570e), i7, i8, ((Boolean) jVar.c(f12572g)).booleanValue(), bVar), this.f12577a);
        } finally {
            p(optionsH);
            this.f12579c.c(bArr, byte[].class);
        }
    }

    public boolean k(InputStream inputStream) {
        return true;
    }

    public boolean l(ByteBuffer byteBuffer) {
        return true;
    }

    static class a implements b {
        a() {
        }

        @Override // w0.l.b
        public void b() {
        }

        @Override // w0.l.b
        public void a(p0.d dVar, Bitmap bitmap) {
        }
    }
}
