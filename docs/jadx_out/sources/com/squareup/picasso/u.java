package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.squareup.picasso.q;
import com.squareup.picasso.t;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AtomicInteger f7093m = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f7094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.b f7095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7098e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f7103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f7104k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f7105l;

    u(q qVar, Uri uri, int i7) {
        if (qVar.f7022n) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.f7094a = qVar;
        this.f7095b = new t.b(uri, i7, qVar.f7019k);
    }

    private t c(long j7) {
        int andIncrement = f7093m.getAndIncrement();
        t tVarA = this.f7095b.a();
        tVarA.f7056a = andIncrement;
        tVarA.f7057b = j7;
        boolean z7 = this.f7094a.f7021m;
        if (z7) {
            a0.t("Main", "created", tVarA.g(), tVarA.toString());
        }
        t tVarP = this.f7094a.p(tVarA);
        if (tVarP != tVarA) {
            tVarP.f7056a = andIncrement;
            tVarP.f7057b = j7;
            if (z7) {
                a0.t("Main", "changed", tVarP.d(), "into " + tVarP);
            }
        }
        return tVarP;
    }

    private Drawable e() {
        int i7 = this.f7099f;
        return i7 != 0 ? this.f7094a.f7012d.getDrawable(i7) : this.f7103j;
    }

    public u a() {
        this.f7095b.b(17);
        return this;
    }

    u b() {
        this.f7105l = null;
        return this;
    }

    public u d() {
        this.f7097d = true;
        return this;
    }

    public void f(ImageView imageView) {
        g(imageView, null);
    }

    public void g(ImageView imageView, a5.b bVar) {
        Bitmap bitmapM;
        long jNanoTime = System.nanoTime();
        a0.c();
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (!this.f7095b.c()) {
            this.f7094a.b(imageView);
            if (this.f7098e) {
                r.d(imageView, e());
                return;
            }
            return;
        }
        if (this.f7097d) {
            if (this.f7095b.d()) {
                throw new IllegalStateException("Fit cannot be used with resize.");
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width == 0 || height == 0) {
                if (this.f7098e) {
                    r.d(imageView, e());
                }
                this.f7094a.e(imageView, new f(this, imageView, bVar));
                return;
            }
            this.f7095b.e(width, height);
        }
        t tVarC = c(jNanoTime);
        String strF = a0.f(tVarC);
        if (!m.a(this.f7101h) || (bitmapM = this.f7094a.m(strF)) == null) {
            if (this.f7098e) {
                r.d(imageView, e());
            }
            this.f7094a.g(new i(this.f7094a, imageView, tVarC, this.f7101h, this.f7102i, this.f7100g, this.f7104k, strF, this.f7105l, bVar, this.f7096c));
            return;
        }
        this.f7094a.b(imageView);
        q qVar = this.f7094a;
        Context context = qVar.f7012d;
        q.e eVar = q.e.MEMORY;
        r.c(imageView, context, bitmapM, eVar, this.f7096c, qVar.f7020l);
        if (this.f7094a.f7021m) {
            a0.t("Main", "completed", tVarC.g(), "from " + eVar);
        }
        if (bVar != null) {
            bVar.onSuccess();
        }
    }

    public void h(y yVar) {
        Bitmap bitmapM;
        long jNanoTime = System.nanoTime();
        a0.c();
        if (yVar == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (this.f7097d) {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
        if (!this.f7095b.c()) {
            this.f7094a.c(yVar);
            yVar.onPrepareLoad(this.f7098e ? e() : null);
            return;
        }
        t tVarC = c(jNanoTime);
        String strF = a0.f(tVarC);
        if (!m.a(this.f7101h) || (bitmapM = this.f7094a.m(strF)) == null) {
            yVar.onPrepareLoad(this.f7098e ? e() : null);
            this.f7094a.g(new z(this.f7094a, yVar, tVarC, this.f7101h, this.f7102i, this.f7104k, strF, this.f7105l, this.f7100g));
        } else {
            this.f7094a.c(yVar);
            yVar.onBitmapLoaded(bitmapM, q.e.MEMORY);
        }
    }

    public u i() {
        this.f7096c = true;
        return this;
    }

    public u j() {
        if (this.f7099f != 0) {
            throw new IllegalStateException("Placeholder resource already set.");
        }
        if (this.f7103j != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f7098e = false;
        return this;
    }

    public u k(int i7, int i8) {
        this.f7095b.e(i7, i8);
        return this;
    }

    public u l(a5.e eVar) {
        this.f7095b.f(eVar);
        return this;
    }

    u m() {
        this.f7097d = false;
        return this;
    }
}
