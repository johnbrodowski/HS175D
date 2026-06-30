package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import com.squareup.picasso.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f7055u = TimeUnit.SECONDS.toNanos(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f7056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f7057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f7059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f7062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f7065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f7067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f7068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f7069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f7070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f7071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f7072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f7073r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Bitmap.Config f7074s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final q.f f7075t;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f7076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f7079d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7080e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7081f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f7082g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f7083h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f7084i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f7085j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f7086k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f7087l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f7088m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f7089n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private List f7090o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Bitmap.Config f7091p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private q.f f7092q;

        b(Uri uri, int i7, Bitmap.Config config) {
            this.f7076a = uri;
            this.f7077b = i7;
            this.f7091p = config;
        }

        public t a() {
            boolean z7 = this.f7083h;
            if (z7 && this.f7081f) {
                throw new IllegalStateException("Center crop and center inside can not be used together.");
            }
            if (this.f7081f && this.f7079d == 0 && this.f7080e == 0) {
                throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
            }
            if (z7 && this.f7079d == 0 && this.f7080e == 0) {
                throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
            }
            if (this.f7092q == null) {
                this.f7092q = q.f.NORMAL;
            }
            return new t(this.f7076a, this.f7077b, this.f7078c, this.f7090o, this.f7079d, this.f7080e, this.f7081f, this.f7083h, this.f7082g, this.f7084i, this.f7085j, this.f7086k, this.f7087l, this.f7088m, this.f7089n, this.f7091p, this.f7092q);
        }

        public b b(int i7) {
            if (this.f7083h) {
                throw new IllegalStateException("Center crop can not be used after calling centerInside");
            }
            this.f7081f = true;
            this.f7082g = i7;
            return this;
        }

        boolean c() {
            return (this.f7076a == null && this.f7077b == 0) ? false : true;
        }

        boolean d() {
            return (this.f7079d == 0 && this.f7080e == 0) ? false : true;
        }

        public b e(int i7, int i8) {
            if (i7 < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            }
            if (i8 < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            }
            if (i8 == 0 && i7 == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            }
            this.f7079d = i7;
            this.f7080e = i8;
            return this;
        }

        public b f(a5.e eVar) {
            if (eVar == null) {
                throw new IllegalArgumentException("Transformation must not be null.");
            }
            if (eVar.key() == null) {
                throw new IllegalArgumentException("Transformation key must not be null.");
            }
            if (this.f7090o == null) {
                this.f7090o = new ArrayList(2);
            }
            this.f7090o.add(eVar);
            return this;
        }
    }

    String a() {
        Uri uri = this.f7059d;
        return uri != null ? String.valueOf(uri.getPath()) : Integer.toHexString(this.f7060e);
    }

    boolean b() {
        return this.f7062g != null;
    }

    public boolean c() {
        return (this.f7063h == 0 && this.f7064i == 0) ? false : true;
    }

    String d() {
        long jNanoTime = System.nanoTime() - this.f7057b;
        if (jNanoTime > f7055u) {
            return g() + '+' + TimeUnit.NANOSECONDS.toSeconds(jNanoTime) + 's';
        }
        return g() + '+' + TimeUnit.NANOSECONDS.toMillis(jNanoTime) + "ms";
    }

    boolean e() {
        return c() || this.f7069n != 0.0f;
    }

    boolean f() {
        return e() || b();
    }

    String g() {
        return "[R" + this.f7056a + ']';
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{");
        int i7 = this.f7060e;
        if (i7 > 0) {
            sb.append(i7);
        } else {
            sb.append(this.f7059d);
        }
        List list = this.f7062g;
        if (list != null && !list.isEmpty()) {
            for (a5.e eVar : this.f7062g) {
                sb.append(' ');
                sb.append(eVar.key());
            }
        }
        if (this.f7061f != null) {
            sb.append(" stableKey(");
            sb.append(this.f7061f);
            sb.append(')');
        }
        if (this.f7063h > 0) {
            sb.append(" resize(");
            sb.append(this.f7063h);
            sb.append(',');
            sb.append(this.f7064i);
            sb.append(')');
        }
        if (this.f7065j) {
            sb.append(" centerCrop");
        }
        if (this.f7067l) {
            sb.append(" centerInside");
        }
        if (this.f7069n != 0.0f) {
            sb.append(" rotation(");
            sb.append(this.f7069n);
            if (this.f7072q) {
                sb.append(" @ ");
                sb.append(this.f7070o);
                sb.append(',');
                sb.append(this.f7071p);
            }
            sb.append(')');
        }
        if (this.f7073r) {
            sb.append(" purgeable");
        }
        if (this.f7074s != null) {
            sb.append(' ');
            sb.append(this.f7074s);
        }
        sb.append('}');
        return sb.toString();
    }

    private t(Uri uri, int i7, String str, List list, int i8, int i9, boolean z7, boolean z8, int i10, boolean z9, float f7, float f8, float f9, boolean z10, boolean z11, Bitmap.Config config, q.f fVar) {
        this.f7059d = uri;
        this.f7060e = i7;
        this.f7061f = str;
        if (list == null) {
            this.f7062g = null;
        } else {
            this.f7062g = Collections.unmodifiableList(list);
        }
        this.f7063h = i8;
        this.f7064i = i9;
        this.f7065j = z7;
        this.f7067l = z8;
        this.f7066k = i10;
        this.f7068m = z9;
        this.f7069n = f7;
        this.f7070o = f8;
        this.f7071p = f9;
        this.f7072q = z10;
        this.f7073r = z11;
        this.f7074s = config;
        this.f7075t = fVar;
    }
}
