package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class e extends Drawable implements Animatable2Compat {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Property f2436o = new c(Float.class, "growFraction");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f2437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.material.progressindicator.a f2438b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ValueAnimator f2440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator f2441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f2444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f2445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Animatable2Compat.AnimationCallback f2446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f2448l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2450n;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Paint f2449m = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    r2.a f2439c = new r2.a();

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            e.this.e();
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            e.super.setVisible(false, false);
            e.this.d();
        }
    }

    static class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(e eVar) {
            return Float.valueOf(eVar.g());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f7) {
            eVar.l(f7.floatValue());
        }
    }

    e(Context context, com.google.android.material.progressindicator.a aVar) {
        this.f2437a = context;
        this.f2438b = aVar;
        setAlpha(255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Animatable2Compat.AnimationCallback animationCallback = this.f2446j;
        if (animationCallback != null) {
            animationCallback.onAnimationEnd(this);
        }
        List list = this.f2445i;
        if (list == null || this.f2447k) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Animatable2Compat.AnimationCallback) it.next()).onAnimationEnd(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        Animatable2Compat.AnimationCallback animationCallback = this.f2446j;
        if (animationCallback != null) {
            animationCallback.onAnimationStart(this);
        }
        List list = this.f2445i;
        if (list == null || this.f2447k) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Animatable2Compat.AnimationCallback) it.next()).onAnimationStart(this);
        }
    }

    private void f(ValueAnimator... valueAnimatorArr) {
        boolean z7 = this.f2447k;
        this.f2447k = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f2447k = z7;
    }

    private void k() {
        if (this.f2440d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<e, Float>) f2436o, 0.0f, 1.0f);
            this.f2440d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f2440d.setInterpolator(j2.a.f8601b);
            n(this.f2440d);
        }
        if (this.f2441e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<e, Float>) f2436o, 1.0f, 0.0f);
            this.f2441e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f2441e.setInterpolator(j2.a.f8601b);
            m(this.f2441e);
        }
    }

    private void m(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f2441e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f2441e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    private void n(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f2440d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f2440d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    public void clearAnimationCallbacks() {
        this.f2445i.clear();
        this.f2445i = null;
    }

    float g() {
        if (this.f2438b.b() || this.f2438b.a()) {
            return (this.f2443g || this.f2442f) ? this.f2444h : this.f2448l;
        }
        return 1.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2450n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean h() {
        return o(false, false, false);
    }

    public boolean i() {
        ValueAnimator valueAnimator = this.f2441e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f2443g;
    }

    public boolean isRunning() {
        return j() || i();
    }

    public boolean j() {
        ValueAnimator valueAnimator = this.f2440d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f2442f;
    }

    void l(float f7) {
        if (this.f2448l != f7) {
            this.f2448l = f7;
            invalidateSelf();
        }
    }

    public boolean o(boolean z7, boolean z8, boolean z9) {
        return p(z7, z8, z9 && this.f2439c.a(this.f2437a.getContentResolver()) > 0.0f);
    }

    boolean p(boolean z7, boolean z8, boolean z9) {
        k();
        if (!isVisible() && !z7) {
            return false;
        }
        ValueAnimator valueAnimator = z7 ? this.f2440d : this.f2441e;
        if (!z9) {
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                f(valueAnimator);
            }
            return super.setVisible(z7, false);
        }
        if (z9 && valueAnimator.isRunning()) {
            return false;
        }
        boolean z10 = !z7 || super.setVisible(z7, false);
        if (!(z7 ? this.f2438b.b() : this.f2438b.a())) {
            f(valueAnimator);
            return z10;
        }
        if (z8 || !valueAnimator.isPaused()) {
            valueAnimator.start();
        } else {
            valueAnimator.resume();
        }
        return z10;
    }

    public void registerAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        if (this.f2445i == null) {
            this.f2445i = new ArrayList();
        }
        if (this.f2445i.contains(animationCallback)) {
            return;
        }
        this.f2445i.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f2450n = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2449m.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        return o(z7, z8, true);
    }

    public void start() {
        p(true, true, false);
    }

    public void stop() {
        p(false, true, false);
    }

    public boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        List list = this.f2445i;
        if (list == null || !list.contains(animationCallback)) {
            return false;
        }
        this.f2445i.remove(animationCallback);
        if (!this.f2445i.isEmpty()) {
            return true;
        }
        this.f2445i = null;
        return true;
    }
}
