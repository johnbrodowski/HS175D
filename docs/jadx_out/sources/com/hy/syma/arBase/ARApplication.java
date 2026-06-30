package com.hy.syma.arBase;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import com.hy.syma.map.MapActivity;
import f.a;
import f.c;
import f.f;
import f.i;
import f0.c0;
import f0.j;
import k.d;
import k.e;
import k.g;
import k.l;
import k.n;
import q3.b;

/* JADX INFO: loaded from: classes.dex */
public class ARApplication extends MapActivity implements k.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public b f5615d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    protected d f5616e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected g f5617f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected l f5618g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected e f5619h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected q3.a f5620i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Handler f5621j0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    protected c f5628q0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    protected boolean f5622k0 = true;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    protected final f0.a f5623l0 = new f0.a();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected final f0.a f5624m0 = new f0.a();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    protected final c0 f5625n0 = new c0(i.class);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final f0.a f5626o0 = new f0.a();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected int f5627p0 = 2;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    protected boolean f5629r0 = false;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    protected boolean f5630s0 = false;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f5631t0 = -1;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f5632u0 = false;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f5633v0 = false;

    class a implements i {
        a() {
        }

        @Override // f.i
        public void a() {
        }

        @Override // f.i
        public void dispose() {
            ARApplication.this.f5616e0.c();
        }

        @Override // f.i
        public void pause() {
            ARApplication.this.f5616e0.d();
        }
    }

    static {
        f0.i.a();
    }

    private void V0(q3.a aVar, k.b bVar, boolean z7) {
        if (U0() < 9) {
            throw new j("LibGDX requires Android API Level 9 or later.");
        }
        Y0(new k.c());
        com.badlogic.gdx.backends.android.surfaceview.b aVar2 = bVar.f8647r;
        if (aVar2 == null) {
            aVar2 = new com.badlogic.gdx.backends.android.surfaceview.a();
        }
        this.f5615d0 = new b(this, bVar, aVar2, aVar);
        this.f5616e0 = new d(this, bVar);
        this.f5617f0 = new g(getAssets(), getFilesDir().getAbsolutePath());
        this.f5618g0 = new l(this, bVar);
        this.f5620i0 = aVar;
        this.f5621j0 = new Handler();
        this.f5629r0 = bVar.f8649t;
        this.f5630s0 = bVar.f8644o;
        this.f5619h0 = new e(this);
        H0(new a());
        f.f7817a = this;
        Q0();
        f.f7819c = L0();
        f.f7820d = N0();
        f.f7818b = P0();
        f.f7821e = S0();
        if (!z7) {
            try {
                requestWindowFeature(1);
            } catch (Exception e8) {
                X0("AndroidApplication", "Content already displayed, cannot request FEATURE_NO_TITLE", e8);
            }
            getWindow().setFlags(1024, 1024);
            getWindow().clearFlags(2048);
            setContentView(this.f5615d0.r(), I0());
        }
        J0(bVar.f8643n);
        a1(this.f5629r0);
        if (this.f5629r0 && U0() >= 19) {
            try {
                n.class.getDeclaredMethod("createListener", k.a.class).invoke(n.class.newInstance(), this);
            } catch (Exception e9) {
                X0("AndroidApplication", "Failed to create AndroidVisibilityListener", e9);
            }
        }
        if (getResources().getConfiguration().keyboard == 1) {
            return;
        }
        Q0();
        throw null;
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void D0() {
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void F0(double d8, double d9) {
    }

    public void H0(i iVar) {
        synchronized (this.f5625n0) {
            this.f5625n0.a(iVar);
        }
    }

    protected FrameLayout.LayoutParams I0() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        return layoutParams;
    }

    protected void J0(boolean z7) {
        if (z7) {
            getWindow().addFlags(128);
        }
    }

    public Context K0() {
        return this;
    }

    public f.d L0() {
        return this.f5616e0;
    }

    public f0.a M0() {
        return this.f5624m0;
    }

    public f.e N0() {
        return this.f5617f0;
    }

    public q3.c O0() {
        b bVar = this.f5615d0;
        if (bVar == null) {
            return null;
        }
        return ((SurfaceViewAPI18) bVar.r()).getmGLThread();
    }

    public f.g P0() {
        return this.f5615d0;
    }

    public k.j Q0() {
        return null;
    }

    public c0 R0() {
        return this.f5625n0;
    }

    public f.j S0() {
        return this.f5618g0;
    }

    public f0.a T0() {
        return this.f5623l0;
    }

    public int U0() {
        return Build.VERSION.SDK_INT;
    }

    public View W0(q3.a aVar, k.b bVar, int[] iArr) {
        V0(aVar, bVar, true);
        O0().i(iArr);
        this.f5633v0 = true;
        return this.f5615d0.r();
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void X(boolean z7) {
    }

    public void X0(String str, String str2, Throwable th) {
    }

    public void Y0(c cVar) {
        this.f5628q0 = cVar;
    }

    public void Z0(boolean z7) {
        this.f5633v0 = z7;
    }

    public void a1(boolean z7) {
        if (!z7 || U0() < 19) {
            return;
        }
        try {
            View.class.getMethod("setSystemUiVisibility", Integer.TYPE).invoke(getWindow().getDecorView(), 5894);
        } catch (Exception e8) {
            X0("AndroidApplication", "Can't set immersive mode", e8);
        }
    }

    @Override // f.a
    public a.EnumC0068a c() {
        return a.EnumC0068a.Android;
    }

    @Override // f.a
    public void d(String str, String str2) {
    }

    @Override // f.a
    public void e(String str, String str2) {
    }

    @Override // f.a
    public void f(String str, String str2) {
    }

    @Override // f.a
    public void g(String str, String str2, Throwable th) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        synchronized (this.f5626o0) {
            try {
                f0.a aVar = this.f5626o0;
                if (aVar.f7834b > 0) {
                    h.c.a(aVar.get(0));
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.libsdl.app.SDLActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i7 = configuration.hardKeyboardHidden;
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        b bVar = this.f5615d0;
        if (bVar == null) {
            super.onPause();
            return;
        }
        boolean zG = bVar.g();
        boolean z7 = b.J;
        b.J = true;
        this.f5615d0.z(false);
        if (this.f5633v0) {
            this.f5615d0.w();
        }
        if (isFinishing()) {
            this.f5615d0.m();
            if (this.f5633v0) {
                this.f5615d0.o();
            }
        }
        b.J = z7;
        this.f5615d0.z(zG);
        this.f5615d0.u();
        super.onPause();
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        f.f7817a = this;
        Q0();
        f.f7819c = L0();
        f.f7820d = N0();
        f.f7818b = P0();
        f.f7821e = S0();
        b bVar = this.f5615d0;
        if (bVar != null) {
            bVar.v();
        }
        if (this.f5622k0) {
            this.f5622k0 = false;
        } else {
            b bVar2 = this.f5615d0;
            if (bVar2 != null) {
                bVar2.y();
            }
        }
        this.f5632u0 = true;
        int i7 = this.f5631t0;
        if (i7 == 1 || i7 == -1) {
            this.f5632u0 = false;
        }
        super.onResume();
    }

    @Override // org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z7) {
        d dVar;
        super.onWindowFocusChanged(z7);
        a1(this.f5629r0);
        if (!z7) {
            this.f5631t0 = 0;
            return;
        }
        this.f5631t0 = 1;
        if (!this.f5632u0 || (dVar = this.f5616e0) == null) {
            return;
        }
        dVar.e();
        this.f5632u0 = false;
    }
}
