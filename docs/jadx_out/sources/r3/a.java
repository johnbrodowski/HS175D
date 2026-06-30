package r3;

import a0.i;
import z.a;

/* JADX INFO: loaded from: classes.dex */
public class a extends z.a {
    public boolean A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public n.a H;
    protected int I;
    private final i J;
    private final i K;
    protected C0107a L;
    private i M;
    private i N;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10358n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10359o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10360p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10361q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10362r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10363s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f10364t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f10365u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f10366v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10367w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i f10368x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10369y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f10370z;

    /* JADX INFO: renamed from: r3.a$a, reason: collision with other inner class name */
    protected static class C0107a extends a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f10371a;

        protected C0107a() {
        }

        @Override // z.a.c
        public boolean a(float f7, float f8) {
            return false;
        }
    }

    protected a(C0107a c0107a, n.a aVar, i iVar) {
        super(c0107a);
        this.f10358n = 0;
        this.f10359o = 360.0f;
        this.f10360p = 1;
        this.f10361q = 10.0f;
        this.f10362r = 2;
        this.f10363s = 0;
        this.f10364t = true;
        this.f10365u = -0.1f;
        this.f10366v = 10.0f;
        this.f10367w = true;
        this.f10368x = new i();
        this.f10369y = true;
        this.f10370z = true;
        this.A = false;
        this.B = 51;
        this.C = 47;
        this.D = 32;
        this.E = 29;
        this.F = 45;
        this.G = 33;
        this.I = -1;
        this.J = new i();
        this.K = new i();
        this.M = new i();
        this.N = new i();
        this.L = c0107a;
        c0107a.f10371a = this;
        this.H = aVar;
    }

    public a(n.a aVar, i iVar) {
        this(new C0107a(), aVar, iVar);
    }
}
