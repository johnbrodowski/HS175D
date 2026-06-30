package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* JADX INFO: loaded from: classes.dex */
final class c extends g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f2415l = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f2416m = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f2417n = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Property f2418o = new C0026c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Property f2419p = new d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f2420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ObjectAnimator f2421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FastOutSlowInInterpolator f2422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.material.progressindicator.a f2423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f2425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f2426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Animatable2Compat.AnimationCallback f2427k;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            c cVar = c.this;
            cVar.f2424h = (cVar.f2424h + 4) % c.this.f2423g.f2407c.length;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.a();
            c cVar = c.this;
            cVar.f2427k.onAnimationEnd(cVar.f2455a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.c$c, reason: collision with other inner class name */
    static class C0026c extends Property {
        C0026c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(c cVar) {
            return Float.valueOf(cVar.o());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(c cVar, Float f7) {
            cVar.t(f7.floatValue());
        }
    }

    static class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(c cVar) {
            return Float.valueOf(cVar.p());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(c cVar, Float f7) {
            cVar.u(f7.floatValue());
        }
    }

    public c(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.f2424h = 0;
        this.f2427k = null;
        this.f2423g = circularProgressIndicatorSpec;
        this.f2422f = new FastOutSlowInInterpolator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float o() {
        return this.f2425i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return this.f2426j;
    }

    private void q() {
        if (this.f2420d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<c, Float>) f2418o, 0.0f, 1.0f);
            this.f2420d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.f2420d.setInterpolator(null);
            this.f2420d.setRepeatCount(-1);
            this.f2420d.addListener(new a());
        }
        if (this.f2421e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<c, Float>) f2419p, 0.0f, 1.0f);
            this.f2421e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f2421e.setInterpolator(this.f2422f);
            this.f2421e.addListener(new b());
        }
    }

    private void r(int i7) {
        for (int i8 = 0; i8 < 4; i8++) {
            float fB = b(i7, f2417n[i8], 333);
            if (fB >= 0.0f && fB <= 1.0f) {
                int i9 = i8 + this.f2424h;
                int[] iArr = this.f2423g.f2407c;
                int length = i9 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                this.f2457c[0] = j2.c.b().evaluate(this.f2422f.getInterpolation(fB), Integer.valueOf(l2.a.a(iArr[length], this.f2455a.getAlpha())), Integer.valueOf(l2.a.a(this.f2423g.f2407c[length2], this.f2455a.getAlpha()))).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(float f7) {
        this.f2426j = f7;
    }

    private void v(int i7) {
        float[] fArr = this.f2456b;
        float f7 = this.f2425i;
        fArr[0] = (f7 * 1520.0f) - 20.0f;
        fArr[1] = f7 * 1520.0f;
        for (int i8 = 0; i8 < 4; i8++) {
            float fB = b(i7, f2415l[i8], 667);
            float[] fArr2 = this.f2456b;
            fArr2[1] = fArr2[1] + (this.f2422f.getInterpolation(fB) * 250.0f);
            float fB2 = b(i7, f2416m[i8], 667);
            float[] fArr3 = this.f2456b;
            fArr3[0] = fArr3[0] + (this.f2422f.getInterpolation(fB2) * 250.0f);
        }
        float[] fArr4 = this.f2456b;
        float f8 = fArr4[0];
        float f9 = fArr4[1];
        float f10 = f8 + ((f9 - f8) * this.f2426j);
        fArr4[0] = f10;
        fArr4[0] = f10 / 360.0f;
        fArr4[1] = f9 / 360.0f;
    }

    @Override // com.google.android.material.progressindicator.g
    void a() {
        ObjectAnimator objectAnimator = this.f2420d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void c() {
        s();
    }

    @Override // com.google.android.material.progressindicator.g
    public void d(Animatable2Compat.AnimationCallback animationCallback) {
        this.f2427k = animationCallback;
    }

    @Override // com.google.android.material.progressindicator.g
    void f() {
        if (this.f2421e.isRunning()) {
            return;
        }
        if (this.f2455a.isVisible()) {
            this.f2421e.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.g
    void g() {
        q();
        s();
        this.f2420d.start();
    }

    @Override // com.google.android.material.progressindicator.g
    public void h() {
        this.f2427k = null;
    }

    void s() {
        this.f2424h = 0;
        this.f2457c[0] = l2.a.a(this.f2423g.f2407c[0], this.f2455a.getAlpha());
        this.f2426j = 0.0f;
    }

    void t(float f7) {
        this.f2425i = f7;
        int i7 = (int) (f7 * 5400.0f);
        v(i7);
        r(i7);
        this.f2455a.invalidateSelf();
    }
}
