package f1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import j1.i;
import java.util.HashMap;
import java.util.Map;
import l0.j;
import o0.h;
import w0.k;
import w0.l;
import w0.m;

/* JADX INFO: loaded from: classes.dex */
public class d implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8065a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f8069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f8071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8072h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8077m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f8079o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8080p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f8084t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Resources.Theme f8085u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f8086v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f8087w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f8088x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8066b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f8067c = h.f9678e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i0.g f8068d = i0.g.NORMAL;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8073i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8074j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8075k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l0.h f8076l = i1.a.c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8078n = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private j f8081q = new j();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map f8082r = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Class f8083s = Object.class;

    private boolean G(int i7) {
        return H(this.f8065a, i7);
    }

    private static boolean H(int i7, int i8) {
        return (i7 & i8) != 0;
    }

    private d W() {
        if (this.f8084t) {
            throw new IllegalStateException("You cannot modify locked RequestOptions, consider clone()");
        }
        return this;
    }

    public static d Z(l0.h hVar) {
        return new d().Y(hVar);
    }

    public static d f(Class cls) {
        return new d().e(cls);
    }

    public static d h(h hVar) {
        return new d().g(hVar);
    }

    public final Resources.Theme A() {
        return this.f8085u;
    }

    public final Map B() {
        return this.f8082r;
    }

    public final boolean C() {
        return this.f8087w;
    }

    public final boolean D() {
        return this.f8084t;
    }

    public final boolean E() {
        return this.f8073i;
    }

    public final boolean F() {
        return G(8);
    }

    public final boolean I() {
        return this.f8078n;
    }

    public final boolean J() {
        return this.f8077m;
    }

    public final boolean K() {
        return G(2048);
    }

    public final boolean L() {
        return i.l(this.f8075k, this.f8074j);
    }

    public d M() {
        this.f8084t = true;
        return this;
    }

    public d N() {
        return S(k.f12561b, new w0.h());
    }

    public d O() {
        return S(k.f12564e, new w0.i());
    }

    public d P() {
        return S(k.f12560a, new m());
    }

    public d Q(Class cls, l0.m mVar) {
        if (this.f8086v) {
            return clone().Q(cls, mVar);
        }
        j1.h.d(cls);
        j1.h.d(mVar);
        this.f8082r.put(cls, mVar);
        int i7 = this.f8065a;
        this.f8078n = true;
        this.f8065a = i7 | 67584;
        return W();
    }

    public d R(l0.m mVar) {
        if (this.f8086v) {
            return clone().R(mVar);
        }
        Q(Bitmap.class, mVar);
        Q(BitmapDrawable.class, new w0.c(mVar));
        Q(a1.c.class, new a1.f(mVar));
        return W();
    }

    final d S(k kVar, l0.m mVar) {
        if (this.f8086v) {
            return clone().S(kVar, mVar);
        }
        j(kVar);
        return R(mVar);
    }

    public d T(int i7, int i8) {
        if (this.f8086v) {
            return clone().T(i7, i8);
        }
        this.f8075k = i7;
        this.f8074j = i8;
        this.f8065a |= 512;
        return W();
    }

    public d U(int i7) {
        if (this.f8086v) {
            return clone().U(i7);
        }
        this.f8072h = i7;
        this.f8065a |= 128;
        return W();
    }

    public d V(i0.g gVar) {
        if (this.f8086v) {
            return clone().V(gVar);
        }
        this.f8068d = (i0.g) j1.h.d(gVar);
        this.f8065a |= 8;
        return W();
    }

    public d X(l0.i iVar, Object obj) {
        if (this.f8086v) {
            return clone().X(iVar, obj);
        }
        j1.h.d(iVar);
        j1.h.d(obj);
        this.f8081q.e(iVar, obj);
        return W();
    }

    public d Y(l0.h hVar) {
        if (this.f8086v) {
            return clone().Y(hVar);
        }
        this.f8076l = (l0.h) j1.h.d(hVar);
        this.f8065a |= 1024;
        return W();
    }

    public d a(d dVar) {
        if (this.f8086v) {
            return clone().a(dVar);
        }
        if (H(dVar.f8065a, 2)) {
            this.f8066b = dVar.f8066b;
        }
        if (H(dVar.f8065a, 262144)) {
            this.f8087w = dVar.f8087w;
        }
        if (H(dVar.f8065a, 4)) {
            this.f8067c = dVar.f8067c;
        }
        if (H(dVar.f8065a, 8)) {
            this.f8068d = dVar.f8068d;
        }
        if (H(dVar.f8065a, 16)) {
            this.f8069e = dVar.f8069e;
        }
        if (H(dVar.f8065a, 32)) {
            this.f8070f = dVar.f8070f;
        }
        if (H(dVar.f8065a, 64)) {
            this.f8071g = dVar.f8071g;
        }
        if (H(dVar.f8065a, 128)) {
            this.f8072h = dVar.f8072h;
        }
        if (H(dVar.f8065a, 256)) {
            this.f8073i = dVar.f8073i;
        }
        if (H(dVar.f8065a, 512)) {
            this.f8075k = dVar.f8075k;
            this.f8074j = dVar.f8074j;
        }
        if (H(dVar.f8065a, 1024)) {
            this.f8076l = dVar.f8076l;
        }
        if (H(dVar.f8065a, 4096)) {
            this.f8083s = dVar.f8083s;
        }
        if (H(dVar.f8065a, 8192)) {
            this.f8079o = dVar.f8079o;
        }
        if (H(dVar.f8065a, 16384)) {
            this.f8080p = dVar.f8080p;
        }
        if (H(dVar.f8065a, 32768)) {
            this.f8085u = dVar.f8085u;
        }
        if (H(dVar.f8065a, 65536)) {
            this.f8078n = dVar.f8078n;
        }
        if (H(dVar.f8065a, 131072)) {
            this.f8077m = dVar.f8077m;
        }
        if (H(dVar.f8065a, 2048)) {
            this.f8082r.putAll(dVar.f8082r);
        }
        if (H(dVar.f8065a, 524288)) {
            this.f8088x = dVar.f8088x;
        }
        if (!this.f8078n) {
            this.f8082r.clear();
            int i7 = this.f8065a;
            this.f8077m = false;
            this.f8065a = i7 & (-133121);
        }
        this.f8065a |= dVar.f8065a;
        this.f8081q.d(dVar.f8081q);
        return W();
    }

    public d a0(float f7) {
        if (this.f8086v) {
            return clone().a0(f7);
        }
        if (f7 < 0.0f || f7 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f8066b = f7;
        this.f8065a |= 2;
        return W();
    }

    public d b() {
        if (this.f8084t && !this.f8086v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f8086v = true;
        return M();
    }

    public d b0(boolean z7) {
        if (this.f8086v) {
            return clone().b0(true);
        }
        this.f8073i = !z7;
        this.f8065a |= 256;
        return W();
    }

    public d c() {
        return d0(k.f12561b, new w0.h());
    }

    public d c0(l0.m mVar) {
        if (this.f8086v) {
            return clone().c0(mVar);
        }
        R(mVar);
        this.f8077m = true;
        this.f8065a |= 131072;
        return W();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            j jVar = new j();
            dVar.f8081q = jVar;
            jVar.d(this.f8081q);
            HashMap map = new HashMap();
            dVar.f8082r = map;
            map.putAll(this.f8082r);
            dVar.f8084t = false;
            dVar.f8086v = false;
            return dVar;
        } catch (CloneNotSupportedException e8) {
            throw new RuntimeException(e8);
        }
    }

    final d d0(k kVar, l0.m mVar) {
        if (this.f8086v) {
            return clone().d0(kVar, mVar);
        }
        j(kVar);
        return c0(mVar);
    }

    public d e(Class cls) {
        if (this.f8086v) {
            return clone().e(cls);
        }
        this.f8083s = (Class) j1.h.d(cls);
        this.f8065a |= 4096;
        return W();
    }

    public d g(h hVar) {
        if (this.f8086v) {
            return clone().g(hVar);
        }
        this.f8067c = (h) j1.h.d(hVar);
        this.f8065a |= 4;
        return W();
    }

    public d i() {
        if (this.f8086v) {
            return clone().i();
        }
        l0.i iVar = a1.a.f71h;
        Boolean bool = Boolean.TRUE;
        X(iVar, bool);
        X(a1.i.f116d, bool);
        return W();
    }

    public d j(k kVar) {
        return X(l.f12571f, j1.h.d(kVar));
    }

    public d k(int i7) {
        if (this.f8086v) {
            return clone().k(i7);
        }
        this.f8070f = i7;
        this.f8065a |= 32;
        return W();
    }

    public final h l() {
        return this.f8067c;
    }

    public final int m() {
        return this.f8070f;
    }

    public final Drawable n() {
        return this.f8069e;
    }

    public final Drawable o() {
        return this.f8079o;
    }

    public final int p() {
        return this.f8080p;
    }

    public final boolean q() {
        return this.f8088x;
    }

    public final j r() {
        return this.f8081q;
    }

    public final int s() {
        return this.f8074j;
    }

    public final int t() {
        return this.f8075k;
    }

    public final Drawable u() {
        return this.f8071g;
    }

    public final int v() {
        return this.f8072h;
    }

    public final i0.g w() {
        return this.f8068d;
    }

    public final Class x() {
        return this.f8083s;
    }

    public final l0.h y() {
        return this.f8076l;
    }

    public final float z() {
        return this.f8066b;
    }
}
