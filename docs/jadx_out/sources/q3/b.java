package q3;

import a0.j;
import android.opengl.GLSurfaceView;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import com.hy.syma.arBase.ARApplication;
import com.hy.syma.arBase.SurfaceView20API18;
import com.hy.syma.arBase.SurfaceViewAPI18;
import f.a;
import f.g;
import f0.c0;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;
import k.h;
import k.i;
import n.e;
import n.f;
import n.l;
import n.m;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements g, d {
    public static volatile boolean J = false;
    private float A;
    private float B;
    private float C;
    protected final k.b D;
    private g.a E;
    private boolean F;
    private p3.a G;
    int[] H;
    Object I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SurfaceViewAPI18 f10283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ARApplication f10290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f10291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f10292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y.c f10293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f10294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected long f10295m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected float f10296n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected long f10297o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected long f10298p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f10299q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f10300r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected j f10301s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    volatile boolean f10302t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    volatile boolean f10303u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    volatile boolean f10304v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    volatile boolean f10305w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    volatile boolean f10306x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f10307y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f10308z;

    public b(ARApplication aRApplication, k.b bVar, com.badlogic.gdx.backends.android.surfaceview.b bVar2, p3.a aVar) {
        this(aRApplication, bVar, bVar2, true, aVar);
    }

    private int p(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i7, int i8) {
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i7, this.H) ? this.H[0] : i8;
    }

    protected void A(GL10 gl10) {
        this.f10293k = new y.c(a.EnumC0068a.Android, gl10.glGetString(7938), gl10.glGetString(7936), gl10.glGetString(7937));
        f.a aVar = f.f.f7817a;
        StringBuilder sb = new StringBuilder();
        sb.append("setupGL: ");
        sb.append(this.D.f8650u && this.f10293k.b() > 2);
        aVar.e("AndroidGraphics", sb.toString());
        if (!this.D.f8650u || this.f10293k.b() <= 2) {
            if (this.f10291i != null) {
                return;
            }
            h hVar = new h();
            this.f10291i = hVar;
            f.f.f7822f = hVar;
            f.f.f7823g = hVar;
        } else {
            if (this.f10292j != null) {
                return;
            }
            i iVar = new i();
            this.f10292j = iVar;
            this.f10291i = iVar;
            f.f.f7822f = iVar;
            f.f.f7823g = iVar;
            f.f.f7824h = iVar;
        }
        f.f.f7817a.e("AndroidGraphics", "OGL renderer: " + gl10.glGetString(7937));
        f.f.f7817a.e("AndroidGraphics", "OGL vendor: " + gl10.glGetString(7936));
        f.f.f7817a.e("AndroidGraphics", "OGL version: " + gl10.glGetString(7938));
        f.f.f7817a.e("AndroidGraphics", "OGL extensions: " + gl10.glGetString(7939));
    }

    protected void B() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f10290h.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f7 = displayMetrics.xdpi;
        this.f10307y = f7;
        float f8 = displayMetrics.ydpi;
        this.f10308z = f8;
        this.A = f7 / 2.54f;
        this.B = f8 / 2.54f;
        this.C = displayMetrics.density;
    }

    protected void C() {
        this.f10286d = 0;
        this.f10287e = 0;
        this.f10289g = 0;
        this.f10288f = 0;
    }

    @Override // f.g
    public int a() {
        return this.f10284b;
    }

    @Override // f.g
    public float b() {
        return this.f10301s.c() == 0.0f ? this.f10296n : this.f10301s.c();
    }

    @Override // p3.d
    public void c(r3.b bVar) {
        this.G.c(bVar);
    }

    @Override // p3.d
    public void d(Object obj, boolean z7) {
        this.G.d(obj, z7);
    }

    @Override // p3.d
    public void dispose() {
        this.G.dispose();
    }

    @Override // f.g
    public void e() {
        SurfaceViewAPI18 surfaceViewAPI18 = this.f10283a;
        if (surfaceViewAPI18 != null) {
            surfaceViewAPI18.e();
        }
    }

    @Override // p3.d
    public void f(r3.b bVar) {
        this.G.f(bVar);
    }

    @Override // f.g
    public boolean g() {
        return this.F;
    }

    @Override // f.g
    public int getHeight() {
        return this.f10285c;
    }

    @Override // f.g
    public boolean h(String str) {
        if (this.f10294l == null) {
            this.f10294l = f.f.f7822f.s(7939);
        }
        return this.f10294l.contains(str);
    }

    @Override // p3.d
    public void i(r3.b bVar) {
        this.G.i(bVar);
    }

    @Override // p3.d
    public void j(p3.b bVar) {
        this.G.j(bVar);
    }

    @Override // p3.d
    public void k(r3.b bVar) {
        this.G.k(bVar);
    }

    protected boolean l() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr = new int[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344}, new EGLConfig[10], 10, iArr);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
        return iArr[0] > 0;
    }

    public void m() {
        n.h.g(this.f10290h);
        l.u(this.f10290h);
        n.c.t(this.f10290h);
        m.t(this.f10290h);
        y.g.g(this.f10290h);
        y.b.e(this.f10290h);
        t();
    }

    protected SurfaceView20API18 n(ARApplication aRApplication, com.badlogic.gdx.backends.android.surfaceview.b bVar) {
        if (!l()) {
            throw new f0.j("Libgdx requires OpenGL ES 2.0");
        }
        GLSurfaceView.EGLConfigChooser eGLConfigChooserQ = q();
        SurfaceView20API18 surfaceView20API18 = new SurfaceView20API18(aRApplication.K0(), bVar);
        if (eGLConfigChooserQ != null) {
            surfaceView20API18.setEGLConfigChooser(eGLConfigChooserQ);
        } else {
            k.b bVar2 = this.D;
            surfaceView20API18.f(bVar2.f8650u ? 3 : 2, bVar2.f8630a, bVar2.f8631b, bVar2.f8632c, bVar2.f8633d, bVar2.f8634e, bVar2.f8635f);
        }
        surfaceView20API18.setRenderer(this);
        return surfaceView20API18;
    }

    public void o() {
        synchronized (this.I) {
            this.f10303u = false;
            this.f10306x = true;
            while (this.f10306x) {
                try {
                    this.I.wait();
                } catch (InterruptedException unused) {
                    f.f.f7817a.e("AndroidGraphics", "waiting for destroy synchronization failed!");
                }
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        long jNanoTime = System.nanoTime();
        this.f10296n = (jNanoTime - this.f10295m) / 1.0E9f;
        this.f10295m = jNanoTime;
        if (this.f10305w) {
            this.f10296n = 0.0f;
        } else {
            this.f10301s.a(this.f10296n);
        }
        synchronized (this.I) {
            try {
                z7 = this.f10303u;
                z8 = this.f10304v;
                z9 = this.f10306x;
                z10 = this.f10305w;
                if (this.f10305w) {
                    this.f10305w = false;
                }
                if (this.f10304v) {
                    this.f10304v = false;
                    this.I.notifyAll();
                }
                if (this.f10306x) {
                    this.f10306x = false;
                    this.I.notifyAll();
                }
            } finally {
            }
        }
        if (z10) {
            c0 c0VarR0 = this.f10290h.R0();
            synchronized (c0VarR0) {
                try {
                    f.i[] iVarArr = (f.i[]) c0VarR0.n();
                    int i7 = c0VarR0.f7834b;
                    for (int i8 = 0; i8 < i7; i8++) {
                        iVarArr[i8].a();
                    }
                    c0VarR0.o();
                } finally {
                }
            }
            this.G.a();
        }
        if (z7) {
            synchronized (this.f10290h.T0()) {
                this.f10290h.M0().clear();
                this.f10290h.M0().b(this.f10290h.T0());
                this.f10290h.T0().clear();
            }
            for (int i9 = 0; i9 < this.f10290h.M0().f7834b; i9++) {
                try {
                    ((Runnable) this.f10290h.M0().get(i9)).run();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            this.f10298p++;
            this.G.g();
        }
        if (z8) {
            c0 c0VarR02 = this.f10290h.R0();
            synchronized (c0VarR02) {
                try {
                    f.i[] iVarArr2 = (f.i[]) c0VarR02.n();
                    int i10 = c0VarR02.f7834b;
                    for (int i11 = 0; i11 < i10; i11++) {
                        iVarArr2[i11].pause();
                    }
                } finally {
                }
            }
            this.G.pause();
            f.f.f7817a.e("AndroidGraphics", "paused");
        }
        if (z9) {
            c0 c0VarR03 = this.f10290h.R0();
            synchronized (c0VarR03) {
                try {
                    f.i[] iVarArr3 = (f.i[]) c0VarR03.n();
                    int i12 = c0VarR03.f7834b;
                    for (int i13 = 0; i13 < i12; i13++) {
                        iVarArr3[i13].dispose();
                    }
                } finally {
                }
            }
            this.G.dispose();
            f.f.f7817a.e("AndroidGraphics", "destroyed");
        }
        if (jNanoTime - this.f10297o > 1000000000) {
            this.f10300r = this.f10299q;
            this.f10299q = 0;
            this.f10297o = jNanoTime;
        }
        this.f10299q++;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i7, int i8) {
        this.f10284b = i7;
        this.f10285c = i8;
        B();
        C();
        if (!this.f10302t) {
            this.G.b();
            this.f10302t = true;
            synchronized (this) {
                this.f10303u = true;
            }
        }
        this.G.e(i7, i8);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        A((GL10) ((EGL10) EGLContext.getEGL()).eglGetCurrentContext().getGL());
        s(eGLConfig);
        B();
        C();
        n.h.n(this.f10290h);
        l.z(this.f10290h);
        n.c.w(this.f10290h);
        m.u(this.f10290h);
        y.g.n(this.f10290h);
        y.b.h(this.f10290h);
        t();
        Display defaultDisplay = this.f10290h.getWindowManager().getDefaultDisplay();
        this.f10284b = defaultDisplay.getWidth();
        this.f10285c = defaultDisplay.getHeight();
        this.f10301s = new j(5);
        this.f10295m = System.nanoTime();
        gl10.glViewport(0, 0, this.f10284b, this.f10285c);
    }

    protected GLSurfaceView.EGLConfigChooser q() {
        k.b bVar = this.D;
        return new l.a(bVar.f8630a, bVar.f8631b, bVar.f8632c, bVar.f8633d, bVar.f8634e, bVar.f8635f, bVar.f8636g);
    }

    public View r() {
        return this.f10283a;
    }

    protected void s(EGLConfig eGLConfig) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        int iP = p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12324, 0);
        int iP2 = p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12323, 0);
        int iP3 = p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12322, 0);
        int iP4 = p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12321, 0);
        int iP5 = p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12325, 0);
        int iP6 = p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12326, 0);
        int iMax = Math.max(p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12337, 0), p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12513, 0));
        boolean z7 = p(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12513, 0) != 0;
        f.f.f7817a.e("AndroidGraphics", "framebuffer: (" + iP + ", " + iP2 + ", " + iP3 + ", " + iP4 + ")");
        f.a aVar = f.f.f7817a;
        StringBuilder sb = new StringBuilder();
        sb.append("depthbuffer: (");
        sb.append(iP5);
        sb.append(")");
        aVar.e("AndroidGraphics", sb.toString());
        f.f.f7817a.e("AndroidGraphics", "stencilbuffer: (" + iP6 + ")");
        f.f.f7817a.e("AndroidGraphics", "samples: (" + iMax + ")");
        f.f.f7817a.e("AndroidGraphics", "coverage sampling: (" + z7 + ")");
        this.E = new g.a(iP, iP2, iP3, iP4, iP5, iP6, iMax, z7);
    }

    protected void t() {
        f.f.f7817a.e("AndroidGraphics", n.h.k());
        f.f.f7817a.e("AndroidGraphics", l.w());
        f.f.f7817a.e("AndroidGraphics", n.c.v());
        f.f.f7817a.e("AndroidGraphics", y.g.m());
        f.f.f7817a.e("AndroidGraphics", y.b.f());
    }

    public void u() {
        SurfaceViewAPI18 surfaceViewAPI18 = this.f10283a;
        if (surfaceViewAPI18 != null) {
            surfaceViewAPI18.c();
        }
    }

    public void v() {
        SurfaceViewAPI18 surfaceViewAPI18 = this.f10283a;
        if (surfaceViewAPI18 != null) {
            surfaceViewAPI18.d();
        }
    }

    public void w() {
        synchronized (this.I) {
            try {
                if (this.f10303u) {
                    this.f10303u = false;
                    this.f10304v = true;
                    while (this.f10304v) {
                        try {
                            this.I.wait(4000L);
                            if (this.f10304v) {
                                f.f.f7817a.f("AndroidGraphics", "waiting for pause synchronization took too long; assuming deadlock and killing");
                                Process.killProcess(Process.myPid());
                            }
                        } catch (InterruptedException unused) {
                            f.f.f7817a.e("AndroidGraphics", "waiting for pause synchronization failed!");
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void x() {
        try {
            this.f10283a.getClass().getMethod("setPreserveEGLContextOnPause", Boolean.TYPE).invoke(this.f10283a, Boolean.TRUE);
        } catch (Exception unused) {
            f.f.f7817a.e("AndroidGraphics", "Method GLSurfaceView.setPreserveEGLContextOnPause not found");
        }
    }

    public void y() {
        synchronized (this.I) {
            this.f10303u = true;
            this.f10305w = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void z(boolean z7) {
        if (this.f10283a != null) {
            ?? r22 = (J || z7) ? 1 : 0;
            this.F = r22;
            this.f10283a.setRenderMode(r22);
            this.f10301s.b();
        }
    }

    public b(ARApplication aRApplication, k.b bVar, com.badlogic.gdx.backends.android.surfaceview.b bVar2, boolean z7, p3.a aVar) {
        this.f10295m = System.nanoTime();
        this.f10296n = 0.0f;
        this.f10297o = System.nanoTime();
        this.f10298p = -1L;
        this.f10299q = 0;
        this.f10301s = new j(5);
        this.f10302t = false;
        this.f10303u = false;
        this.f10304v = false;
        this.f10305w = false;
        this.f10306x = false;
        this.f10307y = 0.0f;
        this.f10308z = 0.0f;
        this.A = 0.0f;
        this.B = 0.0f;
        this.C = 1.0f;
        this.E = new g.a(5, 6, 5, 0, 16, 0, 0, false);
        this.F = true;
        this.H = new int[1];
        this.I = new Object();
        this.D = bVar;
        this.f10290h = aRApplication;
        this.G = aVar;
        SurfaceView20API18 surfaceView20API18N = n(aRApplication, bVar2);
        this.f10283a = surfaceView20API18N;
        x();
        if (z7) {
            surfaceView20API18N.setFocusable(true);
            surfaceView20API18N.setFocusableInTouchMode(true);
        }
    }
}
