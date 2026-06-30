package i0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import c1.c;
import c1.m;
import c1.n;
import c1.p;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class j implements c1.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final f1.d f8439j = f1.d.f(Bitmap.class).M();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final f1.d f8440k = f1.d.f(a1.c.class).M();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final f1.d f8441l = f1.d.h(o0.h.f9676c).V(g.LOW).b0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final i0.c f8442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c1.h f8443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f8444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f8445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f8446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f8447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f8448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c1.c f8449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f1.d f8450i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j jVar = j.this;
            jVar.f8443b.b(jVar);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g1.h f8452a;

        b(g1.h hVar) {
            this.f8452a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.m(this.f8452a);
        }
    }

    private static class c implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f8454a;

        public c(n nVar) {
            this.f8454a = nVar;
        }

        @Override // c1.c.a
        public void a(boolean z7) {
            if (z7) {
                this.f8454a.d();
            }
        }
    }

    public j(i0.c cVar, c1.h hVar, m mVar) {
        this(cVar, hVar, mVar, new n(), cVar.f());
    }

    private void w(g1.h hVar) {
        if (v(hVar)) {
            return;
        }
        this.f8442a.n(hVar);
    }

    @Override // c1.i
    public void a() {
        this.f8446e.a();
        Iterator it = this.f8446e.k().iterator();
        while (it.hasNext()) {
            m((g1.h) it.next());
        }
        this.f8446e.j();
        this.f8444c.b();
        this.f8443b.a(this);
        this.f8443b.a(this.f8449h);
        this.f8448g.removeCallbacks(this.f8447f);
        this.f8442a.p(this);
    }

    public i j(Class cls) {
        return new i(this.f8442a, this, cls);
    }

    public i k() {
        return j(Bitmap.class).n(new i0.b()).a(f8439j);
    }

    public i l() {
        return j(Drawable.class).n(new y0.b());
    }

    public void m(g1.h hVar) {
        if (hVar == null) {
            return;
        }
        if (j1.i.j()) {
            w(hVar);
        } else {
            this.f8448g.post(new b(hVar));
        }
    }

    f1.d n() {
        return this.f8450i;
    }

    public i o(Object obj) {
        return l().j(obj);
    }

    @Override // c1.i
    public void onStart() {
        s();
        this.f8446e.onStart();
    }

    @Override // c1.i
    public void onStop() {
        r();
        this.f8446e.onStop();
    }

    public void p() {
        this.f8442a.h().onLowMemory();
    }

    public void q(int i7) {
        this.f8442a.h().onTrimMemory(i7);
    }

    public void r() {
        j1.i.a();
        this.f8444c.c();
    }

    public void s() {
        j1.i.a();
        this.f8444c.e();
    }

    protected void t(f1.d dVar) {
        this.f8450i = dVar.clone().b();
    }

    public String toString() {
        return super.toString() + "{tracker=" + this.f8444c + ", treeNode=" + this.f8445d + "}";
    }

    void u(g1.h hVar, f1.a aVar) {
        this.f8446e.l(hVar);
        this.f8444c.f(aVar);
    }

    boolean v(g1.h hVar) {
        f1.a aVarG = hVar.g();
        if (aVarG == null) {
            return true;
        }
        if (!this.f8444c.a(aVarG)) {
            return false;
        }
        this.f8446e.m(hVar);
        hVar.e(null);
        return true;
    }

    j(i0.c cVar, c1.h hVar, m mVar, n nVar, c1.d dVar) {
        this.f8446e = new p();
        a aVar = new a();
        this.f8447f = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f8448g = handler;
        this.f8442a = cVar;
        this.f8443b = hVar;
        this.f8445d = mVar;
        this.f8444c = nVar;
        c1.c cVarA = dVar.a(cVar.h().getBaseContext(), new c(nVar));
        this.f8449h = cVarA;
        if (j1.i.i()) {
            handler.post(aVar);
        } else {
            hVar.b(this);
        }
        hVar.b(cVarA);
        t(cVar.h().b());
        cVar.m(this);
    }
}
