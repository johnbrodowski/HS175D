package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$animator;
import java.util.ArrayList;
import java.util.Iterator;
import v2.m;
import v2.p;

/* JADX INFO: loaded from: classes.dex */
abstract class d {
    static final TimeInterpolator F = j2.a.f8602c;
    static final int[] G = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] H = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] I = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] J = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] K = {R.attr.state_enabled};
    static final int[] L = new int[0];
    private ViewTreeObserver.OnPreDrawListener E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    m f2086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    v2.h f2087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Drawable f2088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.google.android.material.floatingactionbutton.c f2089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f2090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f2091f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f2093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f2094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f2095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f2096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.material.internal.h f2097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private j2.h f2098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j2.h f2099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Animator f2100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j2.h f2101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private j2.h f2102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f2103r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2105t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList f2107v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList f2108w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ArrayList f2109x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final FloatingActionButton f2110y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final u2.b f2111z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f2092g = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f2104s = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2106u = 0;
    private final Rect A = new Rect();
    private final RectF B = new RectF();
    private final RectF C = new RectF();
    private final Matrix D = new Matrix();

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f2113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f2114c;

        a(boolean z7, j jVar) {
            this.f2113b = z7;
            this.f2114c = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2112a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.this.f2106u = 0;
            d.this.f2100o = null;
            if (this.f2112a) {
                return;
            }
            FloatingActionButton floatingActionButton = d.this.f2110y;
            boolean z7 = this.f2113b;
            floatingActionButton.b(z7 ? 8 : 4, z7);
            j jVar = this.f2114c;
            if (jVar != null) {
                jVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            d.this.f2110y.b(0, this.f2113b);
            d.this.f2106u = 1;
            d.this.f2100o = animator;
            this.f2112a = false;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f2116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f2117b;

        b(boolean z7, j jVar) {
            this.f2116a = z7;
            this.f2117b = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.this.f2106u = 0;
            d.this.f2100o = null;
            j jVar = this.f2117b;
            if (jVar != null) {
                jVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            d.this.f2110y.b(0, this.f2116a);
            d.this.f2106u = 2;
            d.this.f2100o = animator;
        }
    }

    class c extends j2.g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f7, Matrix matrix, Matrix matrix2) {
            d.this.f2104s = f7;
            return super.evaluate(f7, matrix, matrix2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    class C0023d implements TypeEvaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        FloatEvaluator f2120a = new FloatEvaluator();

        C0023d() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f7, Float f8, Float f9) {
            float fFloatValue = this.f2120a.evaluate(f7, (Number) f8, (Number) f9).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    class e implements ViewTreeObserver.OnPreDrawListener {
        e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            d.this.G();
            return true;
        }
    }

    private class f extends l {
        f() {
            super(d.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.l
        protected float a() {
            return 0.0f;
        }
    }

    private class g extends l {
        g() {
            super(d.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.l
        protected float a() {
            d dVar = d.this;
            return dVar.f2093h + dVar.f2094i;
        }
    }

    private class h extends l {
        h() {
            super(d.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.l
        protected float a() {
            d dVar = d.this;
            return dVar.f2093h + dVar.f2095j;
        }
    }

    interface i {
        void a();

        void b();
    }

    interface j {
        void a();

        void b();
    }

    private class k extends l {
        k() {
            super(d.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.l
        protected float a() {
            return d.this.f2093h;
        }
    }

    private abstract class l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f2128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f2129c;

        private l() {
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.this.f0((int) this.f2129c);
            this.f2127a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f2127a) {
                v2.h hVar = d.this.f2087b;
                this.f2128b = hVar == null ? 0.0f : hVar.w();
                this.f2129c = a();
                this.f2127a = true;
            }
            d dVar = d.this;
            float f7 = this.f2128b;
            dVar.f0((int) (f7 + ((this.f2129c - f7) * valueAnimator.getAnimatedFraction())));
        }

        /* synthetic */ l(d dVar, a aVar) {
            this();
        }
    }

    d(FloatingActionButton floatingActionButton, u2.b bVar) {
        this.f2110y = floatingActionButton;
        this.f2111z = bVar;
        com.google.android.material.internal.h hVar = new com.google.android.material.internal.h();
        this.f2097l = hVar;
        hVar.a(G, i(new h()));
        hVar.a(H, i(new g()));
        hVar.a(I, i(new g()));
        hVar.a(J, i(new g()));
        hVar.a(K, i(new k()));
        hVar.a(L, i(new f()));
        this.f2103r = floatingActionButton.getRotation();
    }

    private boolean Z() {
        return ViewCompat.isLaidOut(this.f2110y) && !this.f2110y.isInEditMode();
    }

    private void g(float f7, Matrix matrix) {
        matrix.reset();
        if (this.f2110y.getDrawable() == null || this.f2105t == 0) {
            return;
        }
        RectF rectF = this.B;
        RectF rectF2 = this.C;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i7 = this.f2105t;
        rectF2.set(0.0f, 0.0f, i7, i7);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i8 = this.f2105t;
        matrix.postScale(f7, f7, i8 / 2.0f, i8 / 2.0f);
    }

    private void g0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new C0023d());
    }

    private AnimatorSet h(j2.h hVar, float f7, float f8, float f9) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f2110y, (Property<FloatingActionButton, Float>) View.ALPHA, f7);
        hVar.h("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f2110y, (Property<FloatingActionButton, Float>) View.SCALE_X, f8);
        hVar.h("scale").a(objectAnimatorOfFloat2);
        g0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f2110y, (Property<FloatingActionButton, Float>) View.SCALE_Y, f8);
        hVar.h("scale").a(objectAnimatorOfFloat3);
        g0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        g(f9, this.D);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f2110y, new j2.f(), new c(), new Matrix(this.D));
        hVar.h("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        j2.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private ValueAnimator i(l lVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(F);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(lVar);
        valueAnimator.addUpdateListener(lVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private j2.h k() {
        if (this.f2099n == null) {
            this.f2099n = j2.h.d(this.f2110y.getContext(), R$animator.design_fab_hide_motion_spec);
        }
        return (j2.h) Preconditions.checkNotNull(this.f2099n);
    }

    private j2.h l() {
        if (this.f2098m == null) {
            this.f2098m = j2.h.d(this.f2110y.getContext(), R$animator.design_fab_show_motion_spec);
        }
        return (j2.h) Preconditions.checkNotNull(this.f2098m);
    }

    private ViewTreeObserver.OnPreDrawListener q() {
        if (this.E == null) {
            this.E = new e();
        }
        return this.E;
    }

    void A() {
        v2.h hVar = this.f2087b;
        if (hVar != null) {
            v2.i.f(this.f2110y, hVar);
        }
        if (J()) {
            this.f2110y.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }

    abstract void B();

    void C() {
        ViewTreeObserver viewTreeObserver = this.f2110y.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.E;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.E = null;
        }
    }

    abstract void D(int[] iArr);

    abstract void E(float f7, float f8, float f9);

    void F(Rect rect) {
        Preconditions.checkNotNull(this.f2090e, "Didn't initialize content background");
        if (!Y()) {
            this.f2111z.setBackgroundDrawable(this.f2090e);
        } else {
            this.f2111z.setBackgroundDrawable(new InsetDrawable(this.f2090e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void G() {
        float rotation = this.f2110y.getRotation();
        if (this.f2103r != rotation) {
            this.f2103r = rotation;
            c0();
        }
    }

    void H() {
        ArrayList arrayList = this.f2109x;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((i) it.next()).b();
            }
        }
    }

    void I() {
        ArrayList arrayList = this.f2109x;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((i) it.next()).a();
            }
        }
    }

    abstract boolean J();

    void K(ColorStateList colorStateList) {
        v2.h hVar = this.f2087b;
        if (hVar != null) {
            hVar.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.f2089d;
        if (cVar != null) {
            cVar.c(colorStateList);
        }
    }

    void L(PorterDuff.Mode mode) {
        v2.h hVar = this.f2087b;
        if (hVar != null) {
            hVar.setTintMode(mode);
        }
    }

    final void M(float f7) {
        if (this.f2093h != f7) {
            this.f2093h = f7;
            E(f7, this.f2094i, this.f2095j);
        }
    }

    void N(boolean z7) {
        this.f2091f = z7;
    }

    final void O(j2.h hVar) {
        this.f2102q = hVar;
    }

    final void P(float f7) {
        if (this.f2094i != f7) {
            this.f2094i = f7;
            E(this.f2093h, f7, this.f2095j);
        }
    }

    final void Q(float f7) {
        this.f2104s = f7;
        Matrix matrix = this.D;
        g(f7, matrix);
        this.f2110y.setImageMatrix(matrix);
    }

    final void R(int i7) {
        if (this.f2105t != i7) {
            this.f2105t = i7;
            d0();
        }
    }

    void S(int i7) {
        this.f2096k = i7;
    }

    final void T(float f7) {
        if (this.f2095j != f7) {
            this.f2095j = f7;
            E(this.f2093h, this.f2094i, f7);
        }
    }

    void U(ColorStateList colorStateList) {
        Drawable drawable = this.f2088c;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, t2.b.d(colorStateList));
        }
    }

    void V(boolean z7) {
        this.f2092g = z7;
        e0();
    }

    final void W(m mVar) {
        this.f2086a = mVar;
        v2.h hVar = this.f2087b;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(mVar);
        }
        Object obj = this.f2088c;
        if (obj instanceof p) {
            ((p) obj).setShapeAppearanceModel(mVar);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.f2089d;
        if (cVar != null) {
            cVar.f(mVar);
        }
    }

    final void X(j2.h hVar) {
        this.f2101p = hVar;
    }

    abstract boolean Y();

    final boolean a0() {
        return !this.f2091f || this.f2110y.getSizeDimension() >= this.f2096k;
    }

    void b0(j jVar, boolean z7) {
        if (y()) {
            return;
        }
        Animator animator = this.f2100o;
        if (animator != null) {
            animator.cancel();
        }
        if (!Z()) {
            this.f2110y.b(0, z7);
            this.f2110y.setAlpha(1.0f);
            this.f2110y.setScaleY(1.0f);
            this.f2110y.setScaleX(1.0f);
            Q(1.0f);
            if (jVar != null) {
                jVar.a();
                return;
            }
            return;
        }
        if (this.f2110y.getVisibility() != 0) {
            this.f2110y.setAlpha(0.0f);
            this.f2110y.setScaleY(0.0f);
            this.f2110y.setScaleX(0.0f);
            Q(0.0f);
        }
        j2.h hVarL = this.f2101p;
        if (hVarL == null) {
            hVarL = l();
        }
        AnimatorSet animatorSetH = h(hVarL, 1.0f, 1.0f, 1.0f);
        animatorSetH.addListener(new b(z7, jVar));
        ArrayList arrayList = this.f2107v;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetH.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetH.start();
    }

    abstract void c0();

    public void d(Animator.AnimatorListener animatorListener) {
        if (this.f2108w == null) {
            this.f2108w = new ArrayList();
        }
        this.f2108w.add(animatorListener);
    }

    final void d0() {
        Q(this.f2104s);
    }

    void e(Animator.AnimatorListener animatorListener) {
        if (this.f2107v == null) {
            this.f2107v = new ArrayList();
        }
        this.f2107v.add(animatorListener);
    }

    final void e0() {
        Rect rect = this.A;
        r(rect);
        F(rect);
        this.f2111z.setShadowPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    void f(i iVar) {
        if (this.f2109x == null) {
            this.f2109x = new ArrayList();
        }
        this.f2109x.add(iVar);
    }

    void f0(float f7) {
        v2.h hVar = this.f2087b;
        if (hVar != null) {
            hVar.Z(f7);
        }
    }

    final Drawable j() {
        return this.f2090e;
    }

    abstract float m();

    boolean n() {
        return this.f2091f;
    }

    final j2.h o() {
        return this.f2102q;
    }

    float p() {
        return this.f2094i;
    }

    void r(Rect rect) {
        int sizeDimension = this.f2091f ? (this.f2096k - this.f2110y.getSizeDimension()) / 2 : 0;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(this.f2092g ? m() + this.f2095j : 0.0f));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(r1 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    float s() {
        return this.f2095j;
    }

    final m t() {
        return this.f2086a;
    }

    final j2.h u() {
        return this.f2101p;
    }

    void v(j jVar, boolean z7) {
        if (x()) {
            return;
        }
        Animator animator = this.f2100o;
        if (animator != null) {
            animator.cancel();
        }
        if (!Z()) {
            this.f2110y.b(z7 ? 8 : 4, z7);
            if (jVar != null) {
                jVar.b();
                return;
            }
            return;
        }
        j2.h hVarK = this.f2102q;
        if (hVarK == null) {
            hVarK = k();
        }
        AnimatorSet animatorSetH = h(hVarK, 0.0f, 0.0f, 0.0f);
        animatorSetH.addListener(new a(z7, jVar));
        ArrayList arrayList = this.f2108w;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetH.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetH.start();
    }

    abstract void w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i7);

    boolean x() {
        return this.f2110y.getVisibility() == 0 ? this.f2106u == 1 : this.f2106u != 2;
    }

    boolean y() {
        return this.f2110y.getVisibility() != 0 ? this.f2106u == 2 : this.f2106u != 1;
    }

    abstract void z();
}
