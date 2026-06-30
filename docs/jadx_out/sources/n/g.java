package n;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.FloatBuffer;
import n.j;
import n.l;
import n.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements f0.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static float f9110h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f9112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected l.b f9113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected l.b f9114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected l.c f9115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected l.c f9116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float f9117g;

    public g(int i7) {
        this(i7, f.f.f7822f.r());
    }

    public static float h() {
        float f7 = f9110h;
        if (f7 > 0.0f) {
            return f7;
        }
        if (!f.f.f7818b.h("GL_EXT_texture_filter_anisotropic")) {
            f9110h = 1.0f;
            return 1.0f;
        }
        FloatBuffer floatBufferC = BufferUtils.c(16);
        floatBufferC.position(0);
        floatBufferC.limit(floatBufferC.capacity());
        f.f.f7823g.l(34047, floatBufferC);
        float f8 = floatBufferC.get(0);
        f9110h = f8;
        return f8;
    }

    protected static void r(int i7, n nVar) {
        s(i7, nVar, 0);
    }

    public static void s(int i7, n nVar, int i8) {
        if (nVar == null) {
            return;
        }
        if (!nVar.d()) {
            nVar.prepare();
        }
        if (nVar.c() == n.b.Custom) {
            nVar.g(i7);
            return;
        }
        j jVarH = nVar.h();
        boolean zF = nVar.f();
        if (nVar.j() != jVarH.h()) {
            j jVar = new j(jVarH.n(), jVarH.l(), nVar.j());
            jVar.o(j.a.None);
            jVar.e(jVarH, 0, 0, 0, 0, jVarH.n(), jVarH.l());
            if (nVar.f()) {
                jVarH.dispose();
            }
            jVarH = jVar;
            zF = true;
        }
        f.f.f7822f.O(3317, 1);
        if (nVar.i()) {
            y.f.a(i7, jVarH, jVarH.n(), jVarH.l());
        } else {
            f.f.f7822f.G(i7, i8, jVarH.j(), jVarH.n(), jVarH.l(), 0, jVarH.i(), jVarH.k(), jVarH.m());
        }
        if (zF) {
            jVarH.dispose();
        }
    }

    public void e() {
        f.f.f7822f.i(this.f9111a, this.f9112b);
    }

    protected void f() {
        int i7 = this.f9112b;
        if (i7 != 0) {
            f.f.f7822f.K(i7);
            this.f9112b = 0;
        }
    }

    public l.b g() {
        return this.f9114d;
    }

    public l.b i() {
        return this.f9113c;
    }

    public int j() {
        return this.f9112b;
    }

    public l.c k() {
        return this.f9115e;
    }

    public l.c l() {
        return this.f9116f;
    }

    public void m(l.b bVar, l.b bVar2) {
        this.f9113c = bVar;
        this.f9114d = bVar2;
        e();
        f.f.f7822f.c(this.f9111a, 10241, bVar.b());
        f.f.f7822f.c(this.f9111a, 10240, bVar2.b());
    }

    public void n(l.c cVar, l.c cVar2) {
        this.f9115e = cVar;
        this.f9116f = cVar2;
        e();
        f.f.f7822f.c(this.f9111a, 10242, cVar.b());
        f.f.f7822f.c(this.f9111a, 10243, cVar2.b());
    }

    public float o(float f7, boolean z7) {
        float fH = h();
        if (fH == 1.0f) {
            return 1.0f;
        }
        float fMin = Math.min(f7, fH);
        if (!z7 && a0.d.b(fMin, this.f9117g, 0.1f)) {
            return this.f9117g;
        }
        f.f.f7823g.w(3553, 34046, fMin);
        this.f9117g = fMin;
        return fMin;
    }

    public void p(l.b bVar, l.b bVar2, boolean z7) {
        if (bVar != null && (z7 || this.f9113c != bVar)) {
            f.f.f7822f.c(this.f9111a, 10241, bVar.b());
            this.f9113c = bVar;
        }
        if (bVar2 != null) {
            if (z7 || this.f9114d != bVar2) {
                f.f.f7822f.c(this.f9111a, 10240, bVar2.b());
                this.f9114d = bVar2;
            }
        }
    }

    public void q(l.c cVar, l.c cVar2, boolean z7) {
        if (cVar != null && (z7 || this.f9115e != cVar)) {
            f.f.f7822f.c(this.f9111a, 10242, cVar.b());
            this.f9115e = cVar;
        }
        if (cVar2 != null) {
            if (z7 || this.f9116f != cVar2) {
                f.f.f7822f.c(this.f9111a, 10243, cVar2.b());
                this.f9116f = cVar2;
            }
        }
    }

    public g(int i7, int i8) {
        l.b bVar = l.b.Nearest;
        this.f9113c = bVar;
        this.f9114d = bVar;
        l.c cVar = l.c.ClampToEdge;
        this.f9115e = cVar;
        this.f9116f = cVar;
        this.f9117g = 1.0f;
        this.f9111a = i7;
        this.f9112b = i8;
    }
}
