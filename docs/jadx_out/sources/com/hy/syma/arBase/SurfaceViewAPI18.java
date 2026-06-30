package com.hy.syma.arBase;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.lang.ref.WeakReference;
import p3.d;
import p3.f;
import p3.g;
import p3.h;
import p3.i;
import p3.j;
import p3.k;
import p3.m;
import q3.c;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceViewAPI18 extends SurfaceView implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f5647l = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f5648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f5649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f5650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f5651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public GLSurfaceView.EGLConfigChooser f5653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f5654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f5655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5658k;

    public interface a {
    }

    public SurfaceViewAPI18(Context context) {
        super(context);
        this.f5649b = new WeakReference(this);
        this.f5648a = context;
        b();
    }

    private void a() {
        if (this.f5650c != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    private void b() {
        getHolder().addCallback(this);
    }

    public void c() {
        this.f5650c.w();
    }

    public void d() {
        this.f5650c.y();
    }

    public void e() {
        Log.i("requestRender '", "TimeUtil xxxx-requestRender");
        this.f5650c.o();
    }

    public void f(int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        setEGLConfigChooser(new f(i7, i8, i9, i10, i11, i12, i13));
    }

    protected void finalize() throws Throwable {
        try {
            c cVar = this.f5650c;
            if (cVar != null) {
                cVar.F();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f5656i;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f5658k;
    }

    public int getRenderMode() {
        return this.f5650c.d();
    }

    public c getmGLThread() {
        return this.f5650c;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f5652e && this.f5651d != null) {
            c cVar = new c(this.f5648a, f5647l, this.f5649b);
            this.f5650c = cVar;
            cVar.start();
        }
        this.f5652e = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        c cVar = this.f5650c;
        if (cVar != null) {
            cVar.F();
        }
        this.f5652e = true;
        super.onDetachedFromWindow();
    }

    public void setDebugFlags(int i7) {
        this.f5656i = i7;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        a();
        this.f5653f = eGLConfigChooser;
    }

    public void setEGLContextClientVersion(int i7) {
        a();
        this.f5657j = i7;
    }

    public void setEGLContextFactory(i iVar) {
        a();
        this.f5654g = iVar;
    }

    public void setEGLWindowSurfaceFactory(j jVar) {
        a();
        this.f5655h = jVar;
    }

    public void setGLWrapper(a aVar) {
    }

    public void setPreserveEGLContextOnPause(boolean z7) {
        this.f5658k = z7;
    }

    public void setRenderMode(int i7) {
        this.f5650c.O(i7);
    }

    public void setRenderer(d dVar) {
        a();
        if (this.f5653f == null) {
            this.f5653f = new m(this.f5657j, true);
        }
        if (this.f5654g == null) {
            this.f5654g = new g(this.f5657j);
        }
        if (this.f5655h == null) {
            this.f5655h = new h();
        }
        this.f5651d = dVar;
        c cVar = new c(this.f5648a, f5647l, this.f5649b);
        this.f5650c = cVar;
        cVar.start();
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
        this.f5650c.l(i8, i9);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f5650c.s();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f5650c.t();
    }

    public SurfaceViewAPI18(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5649b = new WeakReference(this);
        this.f5648a = context;
        b();
    }
}
