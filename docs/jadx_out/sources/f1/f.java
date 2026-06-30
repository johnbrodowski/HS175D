package f1;

import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.Pools;
import g1.h;
import k1.a;
import o0.i;
import o0.o;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public final class f implements f1.a, g1.g, e, a.f {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Pools.Pool f8089x = k1.a.d(150, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8090a = String.valueOf(hashCode());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k1.b f8091b = k1.b.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f1.b f8092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i0.e f8093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f8094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Class f8095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f8096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i0.g f8099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private h f8100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f8101l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i f8102m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private h1.c f8103n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private s f8104o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i.d f8105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f8106q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f8107r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Drawable f8108s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f8109t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Drawable f8110u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8111v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8112w;

    static class a implements a.d {
        a() {
        }

        @Override // k1.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f b() {
            return new f();
        }
    }

    private enum b {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CANCELLED,
        CLEARED,
        PAUSED
    }

    f() {
    }

    private boolean h() {
        f1.b bVar = this.f8092c;
        return bVar == null || bVar.b(this);
    }

    private boolean i() {
        f1.b bVar = this.f8092c;
        return bVar == null || bVar.c(this);
    }

    private Drawable k() {
        if (this.f8108s == null) {
            Drawable drawableN = this.f8096g.n();
            this.f8108s = drawableN;
            if (drawableN == null && this.f8096g.m() > 0) {
                this.f8108s = p(this.f8096g.m());
            }
        }
        return this.f8108s;
    }

    private Drawable l() {
        if (this.f8110u == null) {
            Drawable drawableO = this.f8096g.o();
            this.f8110u = drawableO;
            if (drawableO == null && this.f8096g.p() > 0) {
                this.f8110u = p(this.f8096g.p());
            }
        }
        return this.f8110u;
    }

    private Drawable m() {
        if (this.f8109t == null) {
            Drawable drawableU = this.f8096g.u();
            this.f8109t = drawableU;
            if (drawableU == null && this.f8096g.v() > 0) {
                this.f8109t = p(this.f8096g.v());
            }
        }
        return this.f8109t;
    }

    private void n(i0.e eVar, Object obj, Class cls, d dVar, int i7, int i8, i0.g gVar, h hVar, c cVar, f1.b bVar, i iVar, h1.c cVar2) {
        this.f8093d = eVar;
        this.f8094e = obj;
        this.f8095f = cls;
        this.f8096g = dVar;
        this.f8097h = i7;
        this.f8098i = i8;
        this.f8099j = gVar;
        this.f8100k = hVar;
        this.f8101l = cVar;
        this.f8092c = bVar;
        this.f8102m = iVar;
        this.f8103n = cVar2;
        this.f8107r = b.PENDING;
    }

    private boolean o() {
        f1.b bVar = this.f8092c;
        return bVar == null || !bVar.d();
    }

    private Drawable p(int i7) {
        return ResourcesCompat.getDrawable(this.f8093d.getResources(), i7, this.f8096g.A());
    }

    private void q(String str) {
        Log.v("Request", str + " this: " + this.f8090a);
    }

    private static int r(int i7, float f7) {
        return i7 == Integer.MIN_VALUE ? i7 : Math.round(f7 * i7);
    }

    private void s() {
        f1.b bVar = this.f8092c;
        if (bVar != null) {
            bVar.e(this);
        }
    }

    public static f t(i0.e eVar, Object obj, Class cls, d dVar, int i7, int i8, i0.g gVar, h hVar, c cVar, f1.b bVar, i iVar, h1.c cVar2) {
        f fVar = (f) f8089x.acquire();
        if (fVar == null) {
            fVar = new f();
        }
        fVar.n(eVar, obj, cls, dVar, i7, i8, gVar, hVar, cVar, bVar, iVar, cVar2);
        return fVar;
    }

    private void u(o oVar, int i7) {
        this.f8091b.c();
        int iD = this.f8093d.d();
        if (iD <= i7) {
            Log.w("Glide", "Load failed for " + this.f8094e + " with size [" + this.f8111v + "x" + this.f8112w + "]", oVar);
            if (iD <= 4) {
                oVar.g("Glide");
            }
        }
        this.f8105p = null;
        this.f8107r = b.FAILED;
        c cVar = this.f8101l;
        if (cVar == null || !cVar.a(oVar, this.f8094e, this.f8100k, o())) {
            x();
        }
    }

    private void v(s sVar, Object obj, l0.a aVar) {
        boolean zO = o();
        this.f8107r = b.COMPLETE;
        this.f8104o = sVar;
        if (this.f8093d.d() <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + aVar + " for " + this.f8094e + " with size [" + this.f8111v + "x" + this.f8112w + "] in " + j1.d.a(this.f8106q) + " ms");
        }
        c cVar = this.f8101l;
        if (cVar == null || !cVar.b(obj, this.f8094e, this.f8100k, aVar, zO)) {
            this.f8100k.c(obj, this.f8103n.a(aVar, zO));
        }
        s();
    }

    private void w(s sVar) {
        this.f8102m.k(sVar);
        this.f8104o = null;
    }

    private void x() {
        if (h()) {
            Drawable drawableL = this.f8094e == null ? l() : k();
            if (drawableL == null) {
                drawableL = m();
            }
            this.f8100k.d(drawableL);
        }
    }

    @Override // f1.a
    public void a() {
        this.f8091b.c();
        this.f8106q = j1.d.b();
        if (this.f8094e == null) {
            if (j1.i.l(this.f8097h, this.f8098i)) {
                this.f8111v = this.f8097h;
                this.f8112w = this.f8098i;
            }
            u(new o("Received null model"), l() == null ? 5 : 3);
            return;
        }
        b bVar = b.WAITING_FOR_SIZE;
        this.f8107r = bVar;
        if (j1.i.l(this.f8097h, this.f8098i)) {
            d(this.f8097h, this.f8098i);
        } else {
            this.f8100k.i(this);
        }
        b bVar2 = this.f8107r;
        if ((bVar2 == b.RUNNING || bVar2 == bVar) && h()) {
            this.f8100k.f(m());
        }
        if (Log.isLoggable("Request", 2)) {
            q("finished run method in " + j1.d.a(this.f8106q));
        }
    }

    @Override // f1.e
    public void b(s sVar, l0.a aVar) {
        this.f8091b.c();
        this.f8105p = null;
        if (sVar == null) {
            c(new o("Expected to receive a Resource<R> with an object of " + this.f8095f + " inside, but instead got null."));
            return;
        }
        Object obj = sVar.get();
        if (obj != null && this.f8095f.isAssignableFrom(obj.getClass())) {
            if (i()) {
                v(sVar, obj, aVar);
                return;
            } else {
                w(sVar);
                this.f8107r = b.COMPLETE;
                return;
            }
        }
        w(sVar);
        StringBuilder sb = new StringBuilder();
        sb.append("Expected to receive an object of ");
        sb.append(this.f8095f);
        sb.append(" but instead got ");
        sb.append(obj != null ? obj.getClass() : "");
        sb.append("{");
        sb.append(obj);
        sb.append("} inside Resource{");
        sb.append(sVar);
        sb.append("}.");
        sb.append(obj == null ? " To indicate failure return a null Resource object, rather than a Resource object containing null data." : "");
        c(new o(sb.toString()));
    }

    @Override // f1.e
    public void c(o oVar) {
        u(oVar, 5);
    }

    @Override // f1.a
    public void clear() {
        j1.i.a();
        b bVar = this.f8107r;
        b bVar2 = b.CLEARED;
        if (bVar == bVar2) {
            return;
        }
        j();
        s sVar = this.f8104o;
        if (sVar != null) {
            w(sVar);
        }
        if (h()) {
            this.f8100k.h(m());
        }
        this.f8107r = bVar2;
    }

    @Override // g1.g
    public void d(int i7, int i8) {
        this.f8091b.c();
        if (Log.isLoggable("Request", 2)) {
            q("Got onSizeReady in " + j1.d.a(this.f8106q));
        }
        if (this.f8107r != b.WAITING_FOR_SIZE) {
            return;
        }
        this.f8107r = b.RUNNING;
        float fZ = this.f8096g.z();
        this.f8111v = r(i7, fZ);
        this.f8112w = r(i8, fZ);
        if (Log.isLoggable("Request", 2)) {
            q("finished setup for calling load in " + j1.d.a(this.f8106q));
        }
        this.f8105p = this.f8102m.g(this.f8093d, this.f8094e, this.f8096g.y(), this.f8111v, this.f8112w, this.f8096g.x(), this.f8095f, this.f8099j, this.f8096g.l(), this.f8096g.B(), this.f8096g.J(), this.f8096g.r(), this.f8096g.E(), this.f8096g.C(), this.f8096g.q(), this);
        if (Log.isLoggable("Request", 2)) {
            q("finished onSizeReady in " + j1.d.a(this.f8106q));
        }
    }

    @Override // k1.a.f
    public k1.b e() {
        return this.f8091b;
    }

    @Override // f1.a
    public boolean f() {
        return g();
    }

    @Override // f1.a
    public boolean g() {
        return this.f8107r == b.COMPLETE;
    }

    @Override // f1.a
    public boolean isCancelled() {
        b bVar = this.f8107r;
        return bVar == b.CANCELLED || bVar == b.CLEARED;
    }

    @Override // f1.a
    public boolean isRunning() {
        b bVar = this.f8107r;
        return bVar == b.RUNNING || bVar == b.WAITING_FOR_SIZE;
    }

    void j() {
        this.f8091b.c();
        this.f8100k.b(this);
        this.f8107r = b.CANCELLED;
        i.d dVar = this.f8105p;
        if (dVar != null) {
            dVar.a();
            this.f8105p = null;
        }
    }

    @Override // f1.a
    public void pause() {
        clear();
        this.f8107r = b.PAUSED;
    }

    @Override // f1.a
    public void recycle() {
        this.f8093d = null;
        this.f8094e = null;
        this.f8095f = null;
        this.f8096g = null;
        this.f8097h = -1;
        this.f8098i = -1;
        this.f8100k = null;
        this.f8101l = null;
        this.f8092c = null;
        this.f8103n = null;
        this.f8105p = null;
        this.f8108s = null;
        this.f8109t = null;
        this.f8110u = null;
        this.f8111v = -1;
        this.f8112w = -1;
        f8089x.release(this);
    }
}
