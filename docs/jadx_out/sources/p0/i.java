package p0;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class i implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f10012k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f10013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f10014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f10016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10022j;

    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    i(int i7, j jVar, Set set) {
        this.f10015c = i7;
        this.f10017e = i7;
        this.f10013a = jVar;
        this.f10014b = set;
        this.f10016d = new b();
    }

    private void f() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            g();
        }
    }

    private void g() {
        Log.v("LruBitmapPool", "Hits=" + this.f10019g + ", misses=" + this.f10020h + ", puts=" + this.f10021i + ", evictions=" + this.f10022j + ", currentSize=" + this.f10018f + ", maxSize=" + this.f10017e + "\nStrategy=" + this.f10013a);
    }

    private void h() {
        n(this.f10017e);
    }

    private static Set i() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        return Collections.unmodifiableSet(hashSet);
    }

    private static j j() {
        return new l();
    }

    private synchronized Bitmap k(int i7, int i8, Bitmap.Config config) {
        Bitmap bitmapC;
        try {
            bitmapC = this.f10013a.c(i7, i8, config != null ? config : f10012k);
            if (bitmapC == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f10013a.a(i7, i8, config));
                }
                this.f10020h++;
            } else {
                this.f10019g++;
                this.f10018f -= this.f10013a.b(bitmapC);
                this.f10016d.a(bitmapC);
                m(bitmapC);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f10013a.a(i7, i8, config));
            }
            f();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapC;
    }

    private static void l(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void m(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        l(bitmap);
    }

    private synchronized void n(int i7) {
        while (this.f10018f > i7) {
            try {
                Bitmap bitmapRemoveLast = this.f10013a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        g();
                    }
                    this.f10018f = 0;
                    return;
                }
                this.f10016d.a(bitmapRemoveLast);
                this.f10018f -= this.f10013a.b(bitmapRemoveLast);
                this.f10022j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f10013a.e(bitmapRemoveLast));
                }
                f();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p0.d
    public void a(int i7) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i7);
        }
        if (i7 >= 40) {
            b();
        } else if (i7 >= 20) {
            n(this.f10017e / 2);
        }
    }

    @Override // p0.d
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        n(0);
    }

    @Override // p0.d
    public Bitmap c(int i7, int i8, Bitmap.Config config) {
        Bitmap bitmapK = k(i7, i8, config);
        if (bitmapK == null) {
            return Bitmap.createBitmap(i7, i8, config);
        }
        bitmapK.eraseColor(0);
        return bitmapK;
    }

    @Override // p0.d
    public synchronized void d(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f10013a.b(bitmap) <= this.f10017e && this.f10014b.contains(bitmap.getConfig())) {
                int iB = this.f10013a.b(bitmap);
                this.f10013a.d(bitmap);
                this.f10016d.b(bitmap);
                this.f10021i++;
                this.f10018f += iB;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f10013a.e(bitmap));
                }
                f();
                h();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f10013a.e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f10014b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p0.d
    public Bitmap e(int i7, int i8, Bitmap.Config config) {
        Bitmap bitmapK = k(i7, i8, config);
        return bitmapK == null ? Bitmap.createBitmap(i7, i8, config) : bitmapK;
    }

    public i(int i7) {
        this(i7, j(), i());
    }

    private static class b implements a {
        b() {
        }

        @Override // p0.i.a
        public void a(Bitmap bitmap) {
        }

        @Override // p0.i.a
        public void b(Bitmap bitmap) {
        }
    }
}
