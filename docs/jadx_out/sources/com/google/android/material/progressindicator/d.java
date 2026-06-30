package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final FloatPropertyCompat f2430u = new a("indicatorLevel");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f2431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final SpringForce f2432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final SpringAnimation f2433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f2434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2435t;

    static class a extends FloatPropertyCompat {
        a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(d dVar) {
            return dVar.v() * 10000.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(d dVar, float f7) {
            dVar.x(f7 / 10000.0f);
        }
    }

    d(Context context, com.google.android.material.progressindicator.a aVar, f fVar) {
        super(context, aVar);
        this.f2435t = false;
        w(fVar);
        SpringForce springForce = new SpringForce();
        this.f2432q = springForce;
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(50.0f);
        SpringAnimation springAnimation = new SpringAnimation(this, f2430u);
        this.f2433r = springAnimation;
        springAnimation.setSpring(springForce);
        l(1.0f);
    }

    public static d s(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new d(context, circularProgressIndicatorSpec, new b(circularProgressIndicatorSpec));
    }

    public static d t(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new d(context, linearProgressIndicatorSpec, new i(linearProgressIndicatorSpec));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float v() {
        return this.f2434s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(float f7) {
        this.f2434s = f7;
        invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.e, androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public /* bridge */ /* synthetic */ void clearAnimationCallbacks() {
        super.clearAnimationCallbacks();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f2431p.g(canvas, g());
            this.f2431p.c(canvas, this.f2449m);
            this.f2431p.b(canvas, this.f2449m, 0.0f, v(), l2.a.a(this.f2438b.f2407c[0], getAlpha()));
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2431p.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2431p.e();
    }

    @Override // com.google.android.material.progressindicator.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.e
    public /* bridge */ /* synthetic */ boolean h() {
        return super.h();
    }

    @Override // com.google.android.material.progressindicator.e
    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    @Override // com.google.android.material.progressindicator.e, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.e
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f2433r.cancel();
        x(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.e
    public /* bridge */ /* synthetic */ boolean o(boolean z7, boolean z8, boolean z9) {
        return super.o(z7, z8, z9);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i7) {
        if (this.f2435t) {
            this.f2433r.cancel();
            x(i7 / 10000.0f);
            return true;
        }
        this.f2433r.setStartValue(v() * 10000.0f);
        this.f2433r.animateToFinalPosition(i7);
        return true;
    }

    @Override // com.google.android.material.progressindicator.e
    boolean p(boolean z7, boolean z8, boolean z9) {
        boolean zP = super.p(z7, z8, z9);
        float fA = this.f2439c.a(this.f2437a.getContentResolver());
        if (fA == 0.0f) {
            this.f2435t = true;
        } else {
            this.f2435t = false;
            this.f2432q.setStiffness(50.0f / fA);
        }
        return zP;
    }

    @Override // com.google.android.material.progressindicator.e, androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public /* bridge */ /* synthetic */ void registerAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        super.registerAnimationCallback(animationCallback);
    }

    @Override // com.google.android.material.progressindicator.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i7) {
        super.setAlpha(i7);
    }

    @Override // com.google.android.material.progressindicator.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z7, boolean z8) {
        return super.setVisible(z7, z8);
    }

    @Override // com.google.android.material.progressindicator.e, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.e, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    f u() {
        return this.f2431p;
    }

    @Override // com.google.android.material.progressindicator.e, androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public /* bridge */ /* synthetic */ boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        return super.unregisterAnimationCallback(animationCallback);
    }

    void w(f fVar) {
        this.f2431p = fVar;
        fVar.f(this);
    }

    void y(float f7) {
        setLevel((int) (f7 * 10000.0f));
    }
}
