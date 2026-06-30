package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewPropertyAnimator f1540d;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f1540d = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f1537a = 0;
        this.f1538b = 2;
        this.f1539c = 0;
    }

    private void b(View view, int i7, long j7, TimeInterpolator timeInterpolator) {
        this.f1540d = view.animate().translationY(i7).setInterpolator(timeInterpolator).setDuration(j7).setListener(new a());
    }

    public void c(View view, int i7) {
        this.f1539c = i7;
        if (this.f1538b == 1) {
            view.setTranslationY(this.f1537a + i7);
        }
    }

    public void d(View view) {
        if (this.f1538b == 1) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f1540d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f1538b = 1;
        b(view, this.f1537a + this.f1539c, 175L, j2.a.f8602c);
    }

    public void e(View view) {
        if (this.f1538b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f1540d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f1538b = 2;
        b(view, 0, 225L, j2.a.f8603d);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
        this.f1537a = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        return super.onLayoutChild(coordinatorLayout, view, i7);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i8, int i9, int i10, int i11, int[] iArr) {
        if (i8 > 0) {
            d(view);
        } else if (i8 < 0) {
            e(view);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i8) {
        return i7 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1537a = 0;
        this.f1538b = 2;
        this.f1539c = 0;
    }
}
