package o0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;
import k1.a;
import o0.f;

/* JADX INFO: loaded from: classes.dex */
class j implements f.b, a.f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a f9705u = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Handler f9706v = new Handler(Looper.getMainLooper(), new b());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k1.b f9708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Pools.Pool f9709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f9710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f9711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r0.a f9712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final r0.a f9713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r0.a f9714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l0.h f9715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private s f9718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private l0.a f9719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o f9721o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f9722p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f9723q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private n f9724r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private f f9725s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile boolean f9726t;

    static class a {
        a() {
        }

        public n a(s sVar, boolean z7) {
            return new n(sVar, z7);
        }
    }

    private static class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            j jVar = (j) message.obj;
            int i7 = message.what;
            if (i7 == 1) {
                jVar.k();
            } else if (i7 == 2) {
                jVar.j();
            } else {
                if (i7 != 3) {
                    throw new IllegalStateException("Unrecognized message: " + message.what);
                }
                jVar.i();
            }
            return true;
        }
    }

    j(r0.a aVar, r0.a aVar2, r0.a aVar3, k kVar, Pools.Pool pool) {
        this(aVar, aVar2, aVar3, kVar, pool, f9705u);
    }

    private void f(f1.e eVar) {
        if (this.f9723q == null) {
            this.f9723q = new ArrayList(2);
        }
        if (this.f9723q.contains(eVar)) {
            return;
        }
        this.f9723q.add(eVar);
    }

    private r0.a h() {
        return this.f9717k ? this.f9714h : this.f9713g;
    }

    private boolean m(f1.e eVar) {
        List list = this.f9723q;
        return list != null && list.contains(eVar);
    }

    private void n(boolean z7) {
        j1.i.a();
        this.f9707a.clear();
        this.f9715i = null;
        this.f9724r = null;
        this.f9718l = null;
        List list = this.f9723q;
        if (list != null) {
            list.clear();
        }
        this.f9722p = false;
        this.f9726t = false;
        this.f9720n = false;
        this.f9725s.v(z7);
        this.f9725s = null;
        this.f9721o = null;
        this.f9719m = null;
        this.f9709c.release(this);
    }

    @Override // o0.f.b
    public void a(f fVar) {
        if (this.f9726t) {
            f9706v.obtainMessage(3, this).sendToTarget();
        } else {
            h().execute(fVar);
        }
    }

    @Override // o0.f.b
    public void b(s sVar, l0.a aVar) {
        this.f9718l = sVar;
        this.f9719m = aVar;
        f9706v.obtainMessage(1, this).sendToTarget();
    }

    @Override // o0.f.b
    public void c(o oVar) {
        this.f9721o = oVar;
        f9706v.obtainMessage(2, this).sendToTarget();
    }

    public void d(f1.e eVar) {
        j1.i.a();
        this.f9708b.c();
        if (this.f9720n) {
            eVar.b(this.f9724r, this.f9719m);
        } else if (this.f9722p) {
            eVar.c(this.f9721o);
        } else {
            this.f9707a.add(eVar);
        }
    }

    @Override // k1.a.f
    public k1.b e() {
        return this.f9708b;
    }

    void g() {
        if (this.f9722p || this.f9720n || this.f9726t) {
            return;
        }
        this.f9726t = true;
        this.f9725s.f();
        boolean z7 = this.f9712f.remove(this.f9725s) || this.f9713g.remove(this.f9725s) || this.f9714h.remove(this.f9725s);
        this.f9711e.b(this, this.f9715i);
        if (z7) {
            n(true);
        }
    }

    void i() {
        this.f9708b.c();
        if (!this.f9726t) {
            throw new IllegalStateException("Not cancelled");
        }
        this.f9711e.b(this, this.f9715i);
        n(false);
    }

    void j() {
        this.f9708b.c();
        if (this.f9726t) {
            n(false);
            return;
        }
        if (this.f9707a.isEmpty()) {
            throw new IllegalStateException("Received an exception without any callbacks to notify");
        }
        if (this.f9722p) {
            throw new IllegalStateException("Already failed once");
        }
        this.f9722p = true;
        this.f9711e.c(this.f9715i, null);
        for (f1.e eVar : this.f9707a) {
            if (!m(eVar)) {
                eVar.c(this.f9721o);
            }
        }
        n(false);
    }

    void k() {
        this.f9708b.c();
        if (this.f9726t) {
            this.f9718l.recycle();
            n(false);
            return;
        }
        if (this.f9707a.isEmpty()) {
            throw new IllegalStateException("Received a resource without any callbacks to notify");
        }
        if (this.f9720n) {
            throw new IllegalStateException("Already have resource");
        }
        n nVarA = this.f9710d.a(this.f9718l, this.f9716j);
        this.f9724r = nVarA;
        this.f9720n = true;
        nVarA.a();
        this.f9711e.c(this.f9715i, this.f9724r);
        for (f1.e eVar : this.f9707a) {
            if (!m(eVar)) {
                this.f9724r.a();
                eVar.b(this.f9724r, this.f9719m);
            }
        }
        this.f9724r.e();
        n(false);
    }

    j l(l0.h hVar, boolean z7, boolean z8) {
        this.f9715i = hVar;
        this.f9716j = z7;
        this.f9717k = z8;
        return this;
    }

    public void o(f1.e eVar) {
        j1.i.a();
        this.f9708b.c();
        if (this.f9720n || this.f9722p) {
            f(eVar);
            return;
        }
        this.f9707a.remove(eVar);
        if (this.f9707a.isEmpty()) {
            g();
        }
    }

    public void p(f fVar) {
        this.f9725s = fVar;
        (fVar.B() ? this.f9712f : h()).execute(fVar);
    }

    j(r0.a aVar, r0.a aVar2, r0.a aVar3, k kVar, Pools.Pool pool, a aVar4) {
        this.f9707a = new ArrayList(2);
        this.f9708b = k1.b.a();
        this.f9712f = aVar;
        this.f9713g = aVar2;
        this.f9714h = aVar3;
        this.f9711e = kVar;
        this.f9709c = pool;
        this.f9710d = aVar4;
    }
}
