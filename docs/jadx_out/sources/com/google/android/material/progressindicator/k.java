package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat;
import com.google.android.material.R$animator;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class k extends g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f2471l = {533, 567, 850, 750};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f2472m = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property f2473n = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f2474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Interpolator[] f2475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.a f2476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f2479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Animatable2Compat.AnimationCallback f2481k;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (k.this.f2480j) {
                k.this.f2474d.setRepeatCount(-1);
                k kVar = k.this;
                kVar.f2481k.onAnimationEnd(kVar.f2455a);
                k.this.f2480j = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            k kVar = k.this;
            kVar.f2477g = (kVar.f2477g + 1) % k.this.f2476f.f2407c.length;
            k.this.f2478h = true;
        }
    }

    static class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(k kVar) {
            return Float.valueOf(kVar.q());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, Float f7) {
            kVar.u(f7.floatValue());
        }
    }

    public k(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.f2477g = 0;
        this.f2481k = null;
        this.f2476f = linearProgressIndicatorSpec;
        this.f2475e = new Interpolator[]{AnimationUtilsCompat.loadInterpolator(context, R$animator.linear_indeterminate_line1_head_interpolator), AnimationUtilsCompat.loadInterpolator(context, R$animator.linear_indeterminate_line1_tail_interpolator), AnimationUtilsCompat.loadInterpolator(context, R$animator.linear_indeterminate_line2_head_interpolator), AnimationUtilsCompat.loadInterpolator(context, R$animator.linear_indeterminate_line2_tail_interpolator)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float q() {
        return this.f2479i;
    }

    private void r() {
        if (this.f2474d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<k, Float>) f2473n, 0.0f, 1.0f);
            this.f2474d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f2474d.setInterpolator(null);
            this.f2474d.setRepeatCount(-1);
            this.f2474d.addListener(new a());
        }
    }

    private void s() {
        if (this.f2478h) {
            Arrays.fill(this.f2457c, l2.a.a(this.f2476f.f2407c[this.f2477g], this.f2455a.getAlpha()));
            this.f2478h = false;
        }
    }

    private void v(int i7) {
        for (int i8 = 0; i8 < 4; i8++) {
            this.f2456b[i8] = Math.max(0.0f, Math.min(1.0f, this.f2475e[i8].getInterpolation(b(i7, f2472m[i8], f2471l[i8]))));
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void a() {
        ObjectAnimator objectAnimator = this.f2474d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void c() {
        t();
    }

    @Override // com.google.android.material.progressindicator.g
    public void d(Animatable2Compat.AnimationCallback animationCallback) {
        this.f2481k = animationCallback;
    }

    @Override // com.google.android.material.progressindicator.g
    public void f() {
        if (!this.f2455a.isVisible()) {
            a();
        } else {
            this.f2480j = true;
            this.f2474d.setRepeatCount(0);
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void g() {
        r();
        t();
        this.f2474d.start();
    }

    @Override // com.google.android.material.progressindicator.g
    public void h() {
        this.f2481k = null;
    }

    void t() {
        this.f2477g = 0;
        int iA = l2.a.a(this.f2476f.f2407c[0], this.f2455a.getAlpha());
        int[] iArr = this.f2457c;
        iArr[0] = iA;
        iArr[1] = iA;
    }

    void u(float f7) {
        this.f2479i = f7;
        v((int) (f7 * 1800.0f));
        s();
        this.f2455a.invalidateSelf();
    }
}
