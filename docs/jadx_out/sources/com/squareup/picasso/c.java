package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.squareup.picasso.o;
import com.squareup.picasso.q;
import com.squareup.picasso.v;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f6917t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ThreadLocal f6918u = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AtomicInteger f6919v = new AtomicInteger();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final v f6920w = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f6921a = f6919v.incrementAndGet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final q f6922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g f6923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a5.a f6924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final x f6925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f6926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final t f6927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f6928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f6929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final v f6930j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.squareup.picasso.a f6931k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List f6932l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Bitmap f6933m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Future f6934n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    q.e f6935o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Exception f6936p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f6937q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f6938r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    q.f f6939s;

    static class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    static class b extends v {
        b() {
        }

        @Override // com.squareup.picasso.v
        public boolean c(t tVar) {
            return true;
        }

        @Override // com.squareup.picasso.v
        public v.a f(t tVar, int i7) {
            throw new IllegalStateException("Unrecognized type of request: " + tVar);
        }
    }

    /* JADX INFO: renamed from: com.squareup.picasso.c$c, reason: collision with other inner class name */
    static class RunnableC0052c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a5.e f6940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RuntimeException f6941b;

        RunnableC0052c(a5.e eVar, RuntimeException runtimeException) {
            this.f6940a = eVar;
            this.f6941b = runtimeException;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new RuntimeException("Transformation " + this.f6940a.key() + " crashed with exception.", this.f6941b);
        }
    }

    static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f6942a;

        d(StringBuilder sb) {
            this.f6942a = sb;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new NullPointerException(this.f6942a.toString());
        }
    }

    static class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a5.e f6943a;

        e(a5.e eVar) {
            this.f6943a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new IllegalStateException("Transformation " + this.f6943a.key() + " returned input Bitmap but recycled it.");
        }
    }

    static class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a5.e f6944a;

        f(a5.e eVar) {
            this.f6944a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new IllegalStateException("Transformation " + this.f6944a.key() + " mutated input Bitmap but failed to recycle the original.");
        }
    }

    c(q qVar, g gVar, a5.a aVar, x xVar, com.squareup.picasso.a aVar2, v vVar) {
        this.f6922b = qVar;
        this.f6923c = gVar;
        this.f6924d = aVar;
        this.f6925e = xVar;
        this.f6931k = aVar2;
        this.f6926f = aVar2.d();
        this.f6927g = aVar2.i();
        this.f6939s = aVar2.h();
        this.f6928h = aVar2.e();
        this.f6929i = aVar2.f();
        this.f6930j = vVar;
        this.f6938r = vVar.e();
    }

    static Bitmap a(List list, Bitmap bitmap) {
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            a5.e eVar = (a5.e) list.get(i7);
            try {
                Bitmap bitmapTransform = eVar.transform(bitmap);
                if (bitmapTransform == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(eVar.key());
                    sb.append(" returned null after ");
                    sb.append(i7);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(((a5.e) it.next()).key());
                        sb.append('\n');
                    }
                    q.f7007o.post(new d(sb));
                    return null;
                }
                if (bitmapTransform == bitmap && bitmap.isRecycled()) {
                    q.f7007o.post(new e(eVar));
                    return null;
                }
                if (bitmapTransform != bitmap && !bitmap.isRecycled()) {
                    q.f7007o.post(new f(eVar));
                    return null;
                }
                i7++;
                bitmap = bitmapTransform;
            } catch (RuntimeException e8) {
                q.f7007o.post(new RunnableC0052c(eVar, e8));
                return null;
            }
        }
        return bitmap;
    }

    private q.f d() {
        q.f fVarH = q.f.LOW;
        List list = this.f6932l;
        boolean z7 = (list == null || list.isEmpty()) ? false : true;
        com.squareup.picasso.a aVar = this.f6931k;
        if (aVar == null && !z7) {
            return fVarH;
        }
        if (aVar != null) {
            fVarH = aVar.h();
        }
        if (z7) {
            int size = this.f6932l.size();
            for (int i7 = 0; i7 < size; i7++) {
                q.f fVarH2 = ((com.squareup.picasso.a) this.f6932l.get(i7)).h();
                if (fVarH2.ordinal() > fVarH.ordinal()) {
                    fVarH = fVarH2;
                }
            }
        }
        return fVarH;
    }

    static Bitmap e(Source source, t tVar) throws IOException {
        BufferedSource bufferedSourceBuffer = Okio.buffer(source);
        boolean zR = a0.r(bufferedSourceBuffer);
        boolean z7 = tVar.f7073r;
        BitmapFactory.Options optionsD = v.d(tVar);
        boolean zG = v.g(optionsD);
        if (zR) {
            byte[] byteArray = bufferedSourceBuffer.readByteArray();
            if (zG) {
                BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, optionsD);
                v.b(tVar.f7063h, tVar.f7064i, optionsD, tVar);
            }
            return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, optionsD);
        }
        InputStream inputStream = bufferedSourceBuffer.inputStream();
        if (zG) {
            k kVar = new k(inputStream);
            kVar.a(false);
            long jC = kVar.c(1024);
            BitmapFactory.decodeStream(kVar, null, optionsD);
            v.b(tVar.f7063h, tVar.f7064i, optionsD, tVar);
            kVar.b(jC);
            kVar.a(true);
            inputStream = kVar;
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, optionsD);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    static c g(q qVar, g gVar, a5.a aVar, x xVar, com.squareup.picasso.a aVar2) {
        t tVarI = aVar2.i();
        List listI = qVar.i();
        int size = listI.size();
        for (int i7 = 0; i7 < size; i7++) {
            v vVar = (v) listI.get(i7);
            if (vVar.c(tVarI)) {
                return new c(qVar, gVar, aVar, xVar, aVar2, vVar);
            }
        }
        return new c(qVar, gVar, aVar, xVar, aVar2, f6920w);
    }

    static int l(int i7) {
        switch (i7) {
            case 3:
            case 4:
                return SubsamplingScaleImageView.ORIENTATION_180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return SubsamplingScaleImageView.ORIENTATION_270;
            default:
                return 0;
        }
    }

    static int m(int i7) {
        return (i7 == 2 || i7 == 7 || i7 == 4 || i7 == 5) ? -1 : 1;
    }

    private static boolean v(boolean z7, int i7, int i8, int i9, int i10) {
        return !z7 || (i9 != 0 && i7 > i9) || (i10 != 0 && i8 > i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static android.graphics.Bitmap y(com.squareup.picasso.t r26, android.graphics.Bitmap r27, int r28) {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.c.y(com.squareup.picasso.t, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    static void z(t tVar) {
        String strA = tVar.a();
        StringBuilder sb = (StringBuilder) f6918u.get();
        sb.ensureCapacity(strA.length() + 8);
        sb.replace(8, sb.length(), strA);
        Thread.currentThread().setName(sb.toString());
    }

    void b(com.squareup.picasso.a aVar) {
        boolean z7 = this.f6922b.f7021m;
        t tVar = aVar.f6898b;
        if (this.f6931k == null) {
            this.f6931k = aVar;
            if (z7) {
                List list = this.f6932l;
                if (list == null || list.isEmpty()) {
                    a0.t("Hunter", "joined", tVar.d(), "to empty hunter");
                    return;
                } else {
                    a0.t("Hunter", "joined", tVar.d(), a0.k(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.f6932l == null) {
            this.f6932l = new ArrayList(3);
        }
        this.f6932l.add(aVar);
        if (z7) {
            a0.t("Hunter", "joined", tVar.d(), a0.k(this, "to "));
        }
        q.f fVarH = aVar.h();
        if (fVarH.ordinal() > this.f6939s.ordinal()) {
            this.f6939s = fVarH;
        }
    }

    boolean c() {
        Future future;
        if (this.f6931k != null) {
            return false;
        }
        List list = this.f6932l;
        return (list == null || list.isEmpty()) && (future = this.f6934n) != null && future.cancel(false);
    }

    void f(com.squareup.picasso.a aVar) {
        boolean zRemove;
        if (this.f6931k == aVar) {
            this.f6931k = null;
            zRemove = true;
        } else {
            List list = this.f6932l;
            zRemove = list != null ? list.remove(aVar) : false;
        }
        if (zRemove && aVar.h() == this.f6939s) {
            this.f6939s = d();
        }
        if (this.f6922b.f7021m) {
            a0.t("Hunter", "removed", aVar.f6898b.d(), a0.k(this, "from "));
        }
    }

    com.squareup.picasso.a h() {
        return this.f6931k;
    }

    List i() {
        return this.f6932l;
    }

    t j() {
        return this.f6927g;
    }

    Exception k() {
        return this.f6936p;
    }

    String n() {
        return this.f6926f;
    }

    q.e o() {
        return this.f6935o;
    }

    int p() {
        return this.f6928h;
    }

    q q() {
        return this.f6922b;
    }

    q.f r() {
        return this.f6939s;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    try {
                        z(this.f6927g);
                        if (this.f6922b.f7021m) {
                            a0.s("Hunter", "executing", a0.j(this));
                        }
                        Bitmap bitmapT = t();
                        this.f6933m = bitmapT;
                        if (bitmapT == null) {
                            this.f6923c.e(this);
                        } else {
                            this.f6923c.d(this);
                        }
                    } catch (IOException e8) {
                        this.f6936p = e8;
                        this.f6923c.g(this);
                    }
                } catch (o.b e9) {
                    if (!n.a(e9.f7003b) || e9.f7002a != 504) {
                        this.f6936p = e9;
                    }
                    this.f6923c.e(this);
                }
            } catch (Exception e10) {
                this.f6936p = e10;
                this.f6923c.e(this);
            } catch (OutOfMemoryError e11) {
                StringWriter stringWriter = new StringWriter();
                this.f6925e.a().a(new PrintWriter(stringWriter));
                this.f6936p = new RuntimeException(stringWriter.toString(), e11);
                this.f6923c.e(this);
            }
            Thread.currentThread().setName("Picasso-Idle");
        } catch (Throwable th) {
            Thread.currentThread().setName("Picasso-Idle");
            throw th;
        }
    }

    Bitmap s() {
        return this.f6933m;
    }

    Bitmap t() throws IOException {
        Bitmap bitmapY;
        if (m.a(this.f6928h)) {
            bitmapY = this.f6924d.get(this.f6926f);
            if (bitmapY != null) {
                this.f6925e.d();
                this.f6935o = q.e.MEMORY;
                if (this.f6922b.f7021m) {
                    a0.t("Hunter", "decoded", this.f6927g.d(), "from cache");
                }
                return bitmapY;
            }
        } else {
            bitmapY = null;
        }
        int i7 = this.f6938r == 0 ? n.OFFLINE.f6999a : this.f6929i;
        this.f6929i = i7;
        v.a aVarF = this.f6930j.f(this.f6927g, i7);
        if (aVarF != null) {
            this.f6935o = aVarF.c();
            this.f6937q = aVarF.b();
            bitmapY = aVarF.a();
            if (bitmapY == null) {
                Source sourceD = aVarF.d();
                try {
                    bitmapY = e(sourceD, this.f6927g);
                } finally {
                    try {
                        sourceD.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
        if (bitmapY != null) {
            if (this.f6922b.f7021m) {
                a0.s("Hunter", "decoded", this.f6927g.d());
            }
            this.f6925e.b(bitmapY);
            if (this.f6927g.f() || this.f6937q != 0) {
                synchronized (f6917t) {
                    try {
                        if (this.f6927g.e() || this.f6937q != 0) {
                            bitmapY = y(this.f6927g, bitmapY, this.f6937q);
                            if (this.f6922b.f7021m) {
                                a0.s("Hunter", "transformed", this.f6927g.d());
                            }
                        }
                        if (this.f6927g.b()) {
                            bitmapY = a(this.f6927g.f7062g, bitmapY);
                            if (this.f6922b.f7021m) {
                                a0.t("Hunter", "transformed", this.f6927g.d(), "from custom transformations");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (bitmapY != null) {
                    this.f6925e.c(bitmapY);
                }
            }
        }
        return bitmapY;
    }

    boolean u() {
        Future future = this.f6934n;
        return future != null && future.isCancelled();
    }

    boolean w(boolean z7, NetworkInfo networkInfo) {
        int i7 = this.f6938r;
        if (i7 <= 0) {
            return false;
        }
        this.f6938r = i7 - 1;
        return this.f6930j.h(z7, networkInfo);
    }

    boolean x() {
        return this.f6930j.i();
    }
}
