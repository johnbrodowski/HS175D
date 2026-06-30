package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class j extends g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Property f2463j = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f2464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FastOutSlowInInterpolator f2465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.a f2466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f2469i;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            j jVar = j.this;
            jVar.f2467g = (jVar.f2467g + 1) % j.this.f2466f.f2407c.length;
            j.this.f2468h = true;
        }
    }

    static class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(j jVar) {
            return Float.valueOf(jVar.n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(j jVar, Float f7) {
            jVar.r(f7.floatValue());
        }
    }

    public j(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f2467g = 1;
        this.f2466f = linearProgressIndicatorSpec;
        this.f2465e = new FastOutSlowInInterpolator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.f2469i;
    }

    private void o() {
        if (this.f2464d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<j, Float>) f2463j, 0.0f, 1.0f);
            this.f2464d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f2464d.setInterpolator(null);
            this.f2464d.setRepeatCount(-1);
            this.f2464d.addListener(new a());
        }
    }

    private void p() {
        if (!this.f2468h || this.f2456b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.f2457c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = l2.a.a(this.f2466f.f2407c[this.f2467g], this.f2455a.getAlpha());
        this.f2468h = false;
    }

    private void s(int i7) {
        this.f2456b[0] = 0.0f;
        float fB = b(i7, 0, 667);
        float[] fArr = this.f2456b;
        float interpolation = this.f2465e.getInterpolation(fB);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f2456b;
        float interpolation2 = this.f2465e.getInterpolation(fB + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f2456b[5] = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.g
    public void a() {
        ObjectAnimator objectAnimator = this.f2464d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void c() {
        q();
    }

    @Override // com.google.android.material.progressindicator.g
    public void d(Animatable2Compat.AnimationCallback animationCallback) {
    }

    @Override // com.google.android.material.progressindicator.g
    public void f() {
    }

    @Override // com.google.android.material.progressindicator.g
    public void g() {
        o();
        q();
        this.f2464d.start();
    }

    @Override // com.google.android.material.progressindicator.g
    public void h() {
    }

    void q() {
        this.f2468h = true;
        this.f2467g = 1;
        Arrays.fill(this.f2457c, l2.a.a(this.f2466f.f2407c[0], this.f2455a.getAlpha()));
    }

    void r(float f7) {
        this.f2469i = f7;
        s((int) (f7 * 333.0f));
        p();
        this.f2455a.invalidateSelf();
    }
}
