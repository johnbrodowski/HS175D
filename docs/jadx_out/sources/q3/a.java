package q3;

import android.content.Context;
import com.hy.syma.helper.g;
import f.h;
import g.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import n.i;
import p.f;
import p3.n;

/* JADX INFO: loaded from: classes.dex */
public class a extends h implements p3.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f10268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f10269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f10270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p.c f10271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f10273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f10274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f10275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f10276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g f10277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Context f10278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r3.a f10279n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10266a = 1280;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10267b = 720;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f10280o = 20;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a0.i f10281p = new a0.i(40.0f, 0.0f, 40.0f);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a0.i f10282q = new a0.i();

    public a(Context context, r3.b bVar) {
        this.f10278m = context;
        this.f10277l = g.a(context);
    }

    private void h() {
        Iterator it = this.f10273h.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    @Override // f.b
    public void b() {
        this.f10273h = new ArrayList();
        this.f10275j = new ArrayList();
        this.f10276k = new ArrayList();
        this.f10274i = new ArrayList();
        this.f10270e = new d(new i.a());
        d(null, true);
        l();
    }

    @Override // p3.d
    public void c(r3.b bVar) {
        Iterator it = this.f10274i.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
        for (String str : this.f10275j) {
        }
    }

    @Override // p3.d
    public void d(Object obj, boolean z7) {
        this.f10277l.b();
        if (z7) {
            Iterator it = this.f10273h.iterator();
            if (it.hasNext()) {
                h.c.a(it.next());
                throw null;
            }
            Iterator it2 = this.f10274i.iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                h.c.a(it2.next());
                if (i7 != 0) {
                    throw null;
                }
                i7++;
            }
            this.f10273h.clear();
            this.f10275j.clear();
            this.f10276k.clear();
        }
        this.f10272g = false;
        if (obj == null) {
            return;
        }
        h.c.a(obj);
        throw null;
    }

    @Override // f.b, p3.d
    public void dispose() {
        f fVar = this.f10269d;
        if (fVar != null) {
            fVar.dispose();
            this.f10269d = null;
        }
        d dVar = this.f10270e;
        if (dVar != null) {
            dVar.dispose();
            this.f10270e = null;
        }
        this.f10274i.clear();
        this.f10273h.clear();
        this.f10275j.clear();
        this.f10276k.clear();
        this.f10277l.b();
    }

    @Override // p3.d
    public void f(r3.b bVar) {
        for (String str : this.f10275j) {
        }
    }

    @Override // f.b
    public void g() {
        n.a();
        if (this.f10272g && this.f10270e.B()) {
            h();
        }
        if (this.f10274i.size() > 0) {
            this.f10269d.e(this.f10268c);
            Iterator it = this.f10274i.iterator();
            while (it.hasNext()) {
                h.c.a(it.next());
                if (m(this.f10268c, null)) {
                    f.f.f7818b.b();
                    throw null;
                }
            }
            this.f10269d.f();
        }
    }

    @Override // p3.d
    public void i(r3.b bVar) {
        for (String str : this.f10275j) {
        }
    }

    @Override // p3.d
    public void j(p3.b bVar) {
        if (this.f10268c != null) {
            throw null;
        }
    }

    @Override // p3.d
    public void k(r3.b bVar) {
        for (String str : this.f10275j) {
        }
        Iterator it = this.f10274i.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    public void l() {
        this.f10269d = new f();
        p.c cVar = new p.c();
        this.f10271f = cVar;
        cVar.i(new q.b(q.b.f10207j, 0.8f, 0.8f, 0.8f, 1.0f));
        this.f10271f.k(new r.b().b(0.8f, 0.8f, 0.8f, -1.0f, -0.8f, -0.2f));
        i iVar = new i(67.0f, f.f.f7818b.a(), f.f.f7818b.getHeight());
        this.f10268c = iVar;
        iVar.f9066a.o(this.f10281p);
        this.f10268c.d(a0.i.f58e, 45.0f);
        this.f10268c.b(this.f10281p);
        i iVar2 = this.f10268c;
        iVar2.f9073h = 1.0f;
        iVar2.f9074i = 800.0f;
        iVar2.e();
        this.f10279n = new r3.a(this.f10268c, this.f10281p);
    }

    protected boolean m(n.a aVar, r3.c cVar) {
        throw null;
    }

    @Override // f.b
    public void a() {
    }

    @Override // f.b
    public void pause() {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
    }

    @Override // f.b
    public void e(int i7, int i8) {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i7, int i8) {
    }
}
