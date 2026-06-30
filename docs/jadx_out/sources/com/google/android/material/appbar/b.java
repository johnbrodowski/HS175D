package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
abstract class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f1483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    OverScroller f1484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private VelocityTracker f1489g;

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f1490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f1491b;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.f1490a = coordinatorLayout;
            this.f1491b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f1491b == null || (overScroller = b.this.f1484b) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                b.this.g(this.f1490a, this.f1491b);
                return;
            }
            b bVar = b.this;
            bVar.i(this.f1490a, this.f1491b, bVar.f1484b.getCurrY());
            ViewCompat.postOnAnimation(this.f1491b, this);
        }
    }

    public b() {
        this.f1486d = -1;
        this.f1488f = -1;
    }

    private void b() {
        if (this.f1489g == null) {
            this.f1489g = VelocityTracker.obtain();
        }
    }

    abstract boolean a(View view);

    final boolean c(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, float f7) {
        Runnable runnable = this.f1483a;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f1483a = null;
        }
        if (this.f1484b == null) {
            this.f1484b = new OverScroller(view.getContext());
        }
        this.f1484b.fling(0, getTopAndBottomOffset(), 0, Math.round(f7), 0, 0, i7, i8);
        if (!this.f1484b.computeScrollOffset()) {
            g(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.f1483a = aVar;
        ViewCompat.postOnAnimation(view, aVar);
        return true;
    }

    abstract int d(View view);

    abstract int e(View view);

    abstract int f();

    abstract void g(CoordinatorLayout coordinatorLayout, View view);

    final int h(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9) {
        return j(coordinatorLayout, view, f() - i7, i8, i9);
    }

    int i(CoordinatorLayout coordinatorLayout, View view, int i7) {
        return j(coordinatorLayout, view, i7, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    abstract int j(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f1488f < 0) {
            this.f1488f = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f1485c) {
            int i7 = this.f1486d;
            if (i7 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i7)) == -1) {
                return false;
            }
            int y7 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y7 - this.f1487e) > this.f1488f) {
                this.f1487e = y7;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f1486d = -1;
            int x7 = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            boolean z7 = a(view) && coordinatorLayout.isPointInChildBounds(view, x7, y8);
            this.f1485c = z7;
            if (z7) {
                this.f1487e = y8;
                this.f1486d = motionEvent.getPointerId(0);
                b();
                OverScroller overScroller = this.f1484b;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f1484b.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f1489g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r12, android.view.View r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r14.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L4e
            r4 = 2
            if (r0 == r4) goto L2d
            r12 = 3
            if (r0 == r12) goto L72
            r12 = 6
            if (r0 == r12) goto L13
            goto L4c
        L13:
            int r12 = r14.getActionIndex()
            if (r12 != 0) goto L1b
            r12 = r2
            goto L1c
        L1b:
            r12 = r3
        L1c:
            int r13 = r14.getPointerId(r12)
            r11.f1486d = r13
            float r12 = r14.getY(r12)
            r13 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 + r13
            int r12 = (int) r12
            r11.f1487e = r12
            goto L4c
        L2d:
            int r0 = r11.f1486d
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r1) goto L36
            return r3
        L36:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r1 = r11.f1487e
            int r7 = r1 - r0
            r11.f1487e = r0
            int r8 = r11.d(r13)
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.h(r5, r6, r7, r8, r9)
        L4c:
            r12 = r3
            goto L81
        L4e:
            android.view.VelocityTracker r0 = r11.f1489g
            if (r0 == 0) goto L72
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f1489g
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f1489g
            int r4 = r11.f1486d
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.e(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.c(r6, r7, r8, r9, r10)
            r12 = r2
            goto L73
        L72:
            r12 = r3
        L73:
            r11.f1485c = r3
            r11.f1486d = r1
            android.view.VelocityTracker r13 = r11.f1489g
            if (r13 == 0) goto L81
            r13.recycle()
            r13 = 0
            r11.f1489g = r13
        L81:
            android.view.VelocityTracker r13 = r11.f1489g
            if (r13 == 0) goto L88
            r13.addMovement(r14)
        L88:
            boolean r13 = r11.f1485c
            if (r13 != 0) goto L90
            if (r12 == 0) goto L8f
            goto L90
        L8f:
            r2 = r3
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.b.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1486d = -1;
        this.f1488f = -1;
    }
}
