package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import com.squareup.picasso.q;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q.e f7106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bitmap f7107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Source f7108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f7109d;

        public a(Bitmap bitmap, q.e eVar) {
            this((Bitmap) a0.d(bitmap, "bitmap == null"), null, eVar, 0);
        }

        public Bitmap a() {
            return this.f7107b;
        }

        int b() {
            return this.f7109d;
        }

        public q.e c() {
            return this.f7106a;
        }

        public Source d() {
            return this.f7108c;
        }

        public a(Source source, q.e eVar) {
            this(null, (Source) a0.d(source, "source == null"), eVar, 0);
        }

        a(Bitmap bitmap, Source source, q.e eVar, int i7) {
            if ((bitmap != null) != (source != null)) {
                this.f7107b = bitmap;
                this.f7108c = source;
                this.f7106a = (q.e) a0.d(eVar, "loadedFrom == null");
                this.f7109d = i7;
                return;
            }
            throw new AssertionError();
        }
    }

    static void a(int i7, int i8, int i9, int i10, BitmapFactory.Options options, t tVar) {
        int iMax;
        double dFloor;
        if (i10 > i8 || i9 > i7) {
            if (i8 == 0) {
                dFloor = Math.floor(i9 / i7);
            } else if (i7 == 0) {
                dFloor = Math.floor(i10 / i8);
            } else {
                int iFloor = (int) Math.floor(i10 / i8);
                int iFloor2 = (int) Math.floor(i9 / i7);
                iMax = tVar.f7067l ? Math.max(iFloor, iFloor2) : Math.min(iFloor, iFloor2);
            }
            iMax = (int) dFloor;
        } else {
            iMax = 1;
        }
        options.inSampleSize = iMax;
        options.inJustDecodeBounds = false;
    }

    static void b(int i7, int i8, BitmapFactory.Options options, t tVar) {
        a(i7, i8, options.outWidth, options.outHeight, options, tVar);
    }

    static BitmapFactory.Options d(t tVar) {
        boolean zC = tVar.c();
        boolean z7 = tVar.f7074s != null;
        if (!zC && !z7 && !tVar.f7073r) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = zC;
        boolean z8 = tVar.f7073r;
        options.inInputShareable = z8;
        options.inPurgeable = z8;
        if (z7) {
            options.inPreferredConfig = tVar.f7074s;
        }
        return options;
    }

    static boolean g(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    public abstract boolean c(t tVar);

    int e() {
        return 0;
    }

    public abstract a f(t tVar, int i7);

    boolean h(boolean z7, NetworkInfo networkInfo) {
        return false;
    }

    boolean i() {
        return false;
    }
}
