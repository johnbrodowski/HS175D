package y;

import com.badlogic.gdx.utils.BufferUtils;
import f0.s;
import f0.t;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public class g implements f0.f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static String f13089u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static String f13090v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final t f13091w = new t();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final IntBuffer f13092x = BufferUtils.d(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13094b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f13098f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String[] f13102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f13104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f13105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final FloatBuffer f13106n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f13107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f13108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13109q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f13093a = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f13095c = new s();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f13096d = new s();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f13097e = new s();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f13099g = new s();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s f13100h = new s();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s f13101i = new s();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13110r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    IntBuffer f13111s = BufferUtils.d(1);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    IntBuffer f13112t = BufferUtils.d(1);

    public g(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("vertex shader must not be null");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("fragment shader must not be null");
        }
        String str3 = f13089u;
        if (str3 != null && str3.length() > 0) {
            str = f13089u + str;
        }
        String str4 = f13090v;
        if (str4 != null && str4.length() > 0) {
            str2 = f13090v + str2;
        }
        this.f13107o = str;
        this.f13108p = str2;
        this.f13106n = BufferUtils.c(16);
        h(str, str2);
        if (o()) {
            j();
            k();
            e(f.f.f7817a, this);
        }
    }

    private void e(f.a aVar, g gVar) {
        t tVar = f13091w;
        f0.a aVar2 = (f0.a) tVar.d(aVar);
        if (aVar2 == null) {
            aVar2 = new f0.a();
        }
        aVar2.a(gVar);
        tVar.l(aVar, aVar2);
    }

    private void f() {
        if (this.f13109q) {
            h(this.f13107o, this.f13108p);
            this.f13109q = false;
        }
    }

    public static void g(f.a aVar) {
        f13091w.o(aVar);
    }

    private void h(String str, String str2) {
        this.f13104l = q(35633, str);
        int iQ = q(35632, str2);
        this.f13105m = iQ;
        if (this.f13104l == -1 || iQ == -1) {
            this.f13094b = false;
            return;
        }
        int iP = p(i());
        this.f13103k = iP;
        if (iP == -1) {
            this.f13094b = false;
        } else {
            this.f13094b = true;
        }
    }

    private void j() {
        this.f13111s.clear();
        f.f.f7823g.g(this.f13103k, 35721, this.f13111s);
        int i7 = this.f13111s.get(0);
        this.f13102j = new String[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            this.f13111s.clear();
            this.f13111s.put(0, 1);
            this.f13112t.clear();
            String strN = f.f.f7823g.n(this.f13103k, i8, this.f13111s, this.f13112t);
            this.f13099g.j(strN, f.f.f7823g.I(this.f13103k, strN));
            this.f13100h.j(strN, this.f13112t.get(0));
            this.f13101i.j(strN, this.f13111s.get(0));
            this.f13102j[i8] = strN;
        }
    }

    private void k() {
        this.f13111s.clear();
        f.f.f7823g.g(this.f13103k, 35718, this.f13111s);
        int i7 = this.f13111s.get(0);
        this.f13098f = new String[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            this.f13111s.clear();
            this.f13111s.put(0, 1);
            this.f13112t.clear();
            String strJ = f.f.f7823g.J(this.f13103k, i8, this.f13111s, this.f13112t);
            this.f13095c.j(strJ, f.f.f7823g.A(this.f13103k, strJ));
            this.f13096d.j(strJ, this.f13112t.get(0));
            this.f13097e.j(strJ, this.f13111s.get(0));
            this.f13098f[i8] = strJ;
        }
    }

    public static String m() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed shaders/app: { ");
        t.c it = f13091w.j().iterator();
        while (it.hasNext()) {
            sb.append(((f0.a) f13091w.d((f.a) it.next())).f7834b);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void n(f.a aVar) {
        f0.a aVar2;
        if (f.f.f7823g == null || (aVar2 = (f0.a) f13091w.d(aVar)) == null) {
            return;
        }
        for (int i7 = 0; i7 < aVar2.f7834b; i7++) {
            ((g) aVar2.get(i7)).f13109q = true;
            ((g) aVar2.get(i7)).f();
        }
    }

    private int p(int i7) {
        n.e eVar = f.f.f7823g;
        if (i7 == -1) {
            return -1;
        }
        eVar.E(i7, this.f13104l);
        eVar.E(i7, this.f13105m);
        eVar.b(i7);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect.asIntBuffer();
        eVar.g(i7, 35714, intBufferAsIntBuffer);
        if (intBufferAsIntBuffer.get(0) != 0) {
            return i7;
        }
        this.f13093a = f.f.f7823g.y(i7);
        return -1;
    }

    private int q(int i7, String str) {
        n.e eVar = f.f.f7823g;
        IntBuffer intBufferD = BufferUtils.d(1);
        int iP = eVar.P(i7);
        if (iP == 0) {
            return -1;
        }
        eVar.m(iP, str);
        eVar.p(iP);
        eVar.k(iP, 35713, intBufferD);
        if (intBufferD.get(0) != 0) {
            return iP;
        }
        String strF = eVar.F(iP);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13093a);
        sb.append(i7 == 35633 ? "Vertex shader\n" : "Fragment shader:\n");
        this.f13093a = sb.toString();
        this.f13093a += strF;
        return -1;
    }

    @Override // f0.f
    public void dispose() {
        n.e eVar = f.f.f7823g;
        eVar.x(0);
        eVar.D(this.f13104l);
        eVar.D(this.f13105m);
        eVar.j(this.f13103k);
        t tVar = f13091w;
        if (tVar.d(f.f.f7817a) != null) {
            ((f0.a) tVar.d(f.f.f7817a)).h(this, true);
        }
    }

    protected int i() {
        int iL = f.f.f7823g.L();
        if (iL != 0) {
            return iL;
        }
        return -1;
    }

    public String l() {
        if (!this.f13094b) {
            return this.f13093a;
        }
        String strY = f.f.f7823g.y(this.f13103k);
        this.f13093a = strY;
        return strY;
    }

    public boolean o() {
        return this.f13094b;
    }
}
