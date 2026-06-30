package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f2261a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f2262b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ValueAnimator f2263c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Animator.AnimatorListener f2264d = new a();

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h hVar = h.this;
            if (hVar.f2263c == animator) {
                hVar.f2263c = null;
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f2266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ValueAnimator f2267b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f2266a = iArr;
            this.f2267b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f2264d);
        this.f2261a.add(bVar);
    }
}
