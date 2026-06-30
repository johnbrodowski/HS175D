package com.github.barteksc.pdfviewer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PDFView f765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ValueAnimator f766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Scroller f767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ValueAnimator f768d;

    /* JADX INFO: renamed from: com.github.barteksc.pdfviewer.a$a, reason: collision with other inner class name */
    class C0013a implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
        C0013a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f765a.D();
            a.this.d();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (a.this.f767c.isFinished()) {
                return;
            }
            a.this.f767c.computeScrollOffset();
            a.this.f765a.F(a.this.f767c.getCurrX(), a.this.f767c.getCurrY());
            a.this.f765a.C();
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f765a.F(((Float) valueAnimator.getAnimatedValue()).floatValue(), a.this.f765a.getCurrentYOffset());
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f765a.F(a.this.f765a.getCurrentXOffset(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f773b;

        public d(float f7, float f8) {
            this.f772a = f7;
            this.f773b = f8;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f765a.D();
            a.this.d();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f765a.Q(((Float) valueAnimator.getAnimatedValue()).floatValue(), new PointF(this.f772a, this.f773b));
        }
    }

    public a(PDFView pDFView) {
        this.f765a = pDFView;
        this.f767c = new Scroller(pDFView.getContext(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.f765a.getScrollHandle() != null) {
            this.f765a.getScrollHandle().a();
        }
    }

    public void e(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        i();
        this.f768d = ValueAnimator.ofFloat(0.0f, 1.0f);
        C0013a c0013a = new C0013a();
        this.f768d.addUpdateListener(c0013a);
        this.f768d.addListener(c0013a);
        this.f767c.fling(i7, i8, i9, i10, i11, i12, i13, i14);
        this.f768d.setDuration(this.f767c.getDuration());
        this.f768d.start();
    }

    public void f(float f7, float f8) {
        i();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f7, f8);
        this.f766b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        this.f766b.addUpdateListener(new b());
        this.f766b.setDuration(400L);
        this.f766b.start();
    }

    public void g(float f7, float f8) {
        i();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f7, f8);
        this.f766b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        this.f766b.addUpdateListener(new c());
        this.f766b.setDuration(400L);
        this.f766b.start();
    }

    public void h(float f7, float f8, float f9, float f10) {
        i();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f9, f10);
        this.f766b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        d dVar = new d(f7, f8);
        this.f766b.addUpdateListener(dVar);
        this.f766b.addListener(dVar);
        this.f766b.setDuration(400L);
        this.f766b.start();
    }

    public void i() {
        ValueAnimator valueAnimator = this.f766b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f766b = null;
        }
        j();
    }

    public void j() {
        if (this.f768d != null) {
            this.f767c.forceFinished(true);
            this.f768d.cancel();
            this.f768d = null;
        }
    }
}
