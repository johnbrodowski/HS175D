package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private static final int Y = R$style.Widget_Design_BottomSheet_Modal;
    float A;
    int B;
    float C;
    boolean D;
    private boolean E;
    private boolean F;
    int G;
    ViewDragHelper H;
    private boolean I;
    private int J;
    private boolean K;
    private int L;
    int M;
    int N;
    WeakReference O;
    WeakReference P;
    private final ArrayList Q;
    private VelocityTracker R;
    int S;
    private int T;
    boolean U;
    private Map V;
    private int W;
    private final ViewDragHelper.Callback X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private v2.h f1626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1630n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1632p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1634r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1635s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private m f1636t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1637u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private h f1638v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ValueAnimator f1639w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f1640x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f1641y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f1642z;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup.LayoutParams f1649b;

        a(View view, ViewGroup.LayoutParams layoutParams) {
            this.f1648a = view;
            this.f1649b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1648a.setLayoutParams(this.f1649b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1652b;

        b(View view, int i7) {
            this.f1651a = view;
            this.f1652b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.X(this.f1651a, this.f1652b);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f1626j != null) {
                BottomSheetBehavior.this.f1626j.b0(fFloatValue);
            }
        }
    }

    class d implements q.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f1655a;

        d(boolean z7) {
            this.f1655a = z7;
        }

        @Override // com.google.android.material.internal.q.e
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, q.f fVar) {
            BottomSheetBehavior.this.f1635s = windowInsetsCompat.getSystemWindowInsetTop();
            boolean zH = q.h(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f1630n) {
                BottomSheetBehavior.this.f1634r = windowInsetsCompat.getSystemWindowInsetBottom();
                paddingBottom = fVar.f2304d + BottomSheetBehavior.this.f1634r;
            }
            if (BottomSheetBehavior.this.f1631o) {
                paddingLeft = (zH ? fVar.f2303c : fVar.f2301a) + windowInsetsCompat.getSystemWindowInsetLeft();
            }
            if (BottomSheetBehavior.this.f1632p) {
                paddingRight = (zH ? fVar.f2301a : fVar.f2303c) + windowInsetsCompat.getSystemWindowInsetRight();
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f1655a) {
                BottomSheetBehavior.this.f1628l = windowInsetsCompat.getMandatorySystemGestureInsets().bottom;
            }
            if (BottomSheetBehavior.this.f1630n || this.f1655a) {
                BottomSheetBehavior.this.e0(false);
            }
            return windowInsetsCompat;
        }
    }

    class e extends ViewDragHelper.Callback {
        e() {
        }

        private boolean a(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.N + bottomSheetBehavior.z()) / 2;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i7, int i8) {
            return view.getLeft();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i7, int i8) {
            int iZ = BottomSheetBehavior.this.z();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return MathUtils.clamp(i7, iZ, bottomSheetBehavior.D ? bottomSheetBehavior.N : bottomSheetBehavior.B);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.D ? bottomSheetBehavior.N : bottomSheetBehavior.B;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i7) {
            if (i7 == 1 && BottomSheetBehavior.this.F) {
                BottomSheetBehavior.this.V(1);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i7, int i8, int i9, int i10) {
            BottomSheetBehavior.this.w(i8);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f7, float f8) {
            int iZ;
            int i7 = 6;
            if (f8 < 0.0f) {
                if (BottomSheetBehavior.this.f1618b) {
                    iZ = BottomSheetBehavior.this.f1641y;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    int i8 = bottomSheetBehavior.f1642z;
                    if (top > i8) {
                        iZ = i8;
                    } else {
                        iZ = bottomSheetBehavior.z();
                    }
                }
                i7 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (bottomSheetBehavior2.D && bottomSheetBehavior2.Z(view, f8)) {
                    if ((Math.abs(f7) >= Math.abs(f8) || f8 <= 500.0f) && !a(view)) {
                        if (BottomSheetBehavior.this.f1618b) {
                            iZ = BottomSheetBehavior.this.f1641y;
                        } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.z()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f1642z)) {
                            iZ = BottomSheetBehavior.this.z();
                        } else {
                            iZ = BottomSheetBehavior.this.f1642z;
                        }
                        i7 = 3;
                    } else {
                        iZ = BottomSheetBehavior.this.N;
                        i7 = 5;
                    }
                } else if (f8 == 0.0f || Math.abs(f7) > Math.abs(f8)) {
                    int top2 = view.getTop();
                    if (!BottomSheetBehavior.this.f1618b) {
                        BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                        int i9 = bottomSheetBehavior3.f1642z;
                        if (top2 < i9) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior3.B)) {
                                iZ = BottomSheetBehavior.this.z();
                                i7 = 3;
                            } else {
                                iZ = BottomSheetBehavior.this.f1642z;
                            }
                        } else if (Math.abs(top2 - i9) < Math.abs(top2 - BottomSheetBehavior.this.B)) {
                            iZ = BottomSheetBehavior.this.f1642z;
                        } else {
                            iZ = BottomSheetBehavior.this.B;
                            i7 = 4;
                        }
                    } else if (Math.abs(top2 - BottomSheetBehavior.this.f1641y) < Math.abs(top2 - BottomSheetBehavior.this.B)) {
                        iZ = BottomSheetBehavior.this.f1641y;
                        i7 = 3;
                    } else {
                        iZ = BottomSheetBehavior.this.B;
                        i7 = 4;
                    }
                } else {
                    if (BottomSheetBehavior.this.f1618b) {
                        iZ = BottomSheetBehavior.this.B;
                    } else {
                        int top3 = view.getTop();
                        if (Math.abs(top3 - BottomSheetBehavior.this.f1642z) < Math.abs(top3 - BottomSheetBehavior.this.B)) {
                            iZ = BottomSheetBehavior.this.f1642z;
                        } else {
                            iZ = BottomSheetBehavior.this.B;
                        }
                    }
                    i7 = 4;
                }
            }
            BottomSheetBehavior.this.a0(view, i7, iZ, true);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i7) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i8 = bottomSheetBehavior.G;
            if (i8 == 1 || bottomSheetBehavior.U) {
                return false;
            }
            if (i8 == 3 && bottomSheetBehavior.S == i7) {
                WeakReference weakReference = bottomSheetBehavior.P;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference weakReference2 = BottomSheetBehavior.this.O;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class f implements AccessibilityViewCommand {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1658a;

        f(int i7) {
            this.f1658a = i7;
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            BottomSheetBehavior.this.U(this.f1658a);
            return true;
        }
    }

    public static abstract class g {
        public abstract void a(View view, float f7);

        public abstract void b(View view, int i7);
    }

    private class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f1660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1662c;

        h(View view, int i7) {
            this.f1660a = view;
            this.f1662c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper viewDragHelper = BottomSheetBehavior.this.H;
            if (viewDragHelper == null || !viewDragHelper.continueSettling(true)) {
                BottomSheetBehavior.this.V(this.f1662c);
            } else {
                ViewCompat.postOnAnimation(this.f1660a, this);
            }
            this.f1661b = false;
        }
    }

    public BottomSheetBehavior() {
        this.f1617a = 0;
        this.f1618b = true;
        this.f1619c = false;
        this.f1627k = -1;
        this.f1638v = null;
        this.A = 0.5f;
        this.C = -1.0f;
        this.F = true;
        this.G = 4;
        this.Q = new ArrayList();
        this.W = -1;
        this.X = new e();
    }

    private float D() {
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f1620d);
        return this.R.getYVelocity(this.S);
    }

    private void G(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, int i7) {
        ViewCompat.replaceAccessibilityAction(view, accessibilityActionCompat, null, s(i7));
    }

    private void H() {
        this.S = -1;
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.R = null;
        }
    }

    private void I(SavedState savedState) {
        int i7 = this.f1617a;
        if (i7 == 0) {
            return;
        }
        if (i7 == -1 || (i7 & 1) == 1) {
            this.f1621e = savedState.f1644b;
        }
        if (i7 == -1 || (i7 & 2) == 2) {
            this.f1618b = savedState.f1645c;
        }
        if (i7 == -1 || (i7 & 4) == 4) {
            this.D = savedState.f1646d;
        }
        if (i7 == -1 || (i7 & 8) == 8) {
            this.E = savedState.f1647e;
        }
    }

    private void W(View view) {
        boolean z7 = (Build.VERSION.SDK_INT < 29 || E() || this.f1622f) ? false : true;
        if (this.f1630n || this.f1631o || this.f1632p || z7) {
            q.b(view, new d(z7));
        }
    }

    private void Y(int i7) {
        View view = (View) this.O.get();
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
            view.post(new b(view, i7));
        } else {
            X(view, i7);
        }
    }

    private void b0() {
        View view;
        WeakReference weakReference = this.O;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ViewCompat.removeAccessibilityAction(view, 524288);
        ViewCompat.removeAccessibilityAction(view, 262144);
        ViewCompat.removeAccessibilityAction(view, 1048576);
        int i7 = this.W;
        if (i7 != -1) {
            ViewCompat.removeAccessibilityAction(view, i7);
        }
        if (!this.f1618b && this.G != 6) {
            this.W = n(view, R$string.bottomsheet_action_expand_halfway, 6);
        }
        if (this.D && this.G != 5) {
            G(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, 5);
        }
        int i8 = this.G;
        if (i8 == 3) {
            G(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, this.f1618b ? 4 : 6);
            return;
        }
        if (i8 == 4) {
            G(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, this.f1618b ? 3 : 6);
        } else {
            if (i8 != 6) {
                return;
            }
            G(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, 4);
            G(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, 3);
        }
    }

    private void c0(int i7) {
        ValueAnimator valueAnimator;
        if (i7 == 2) {
            return;
        }
        boolean z7 = i7 == 3;
        if (this.f1637u != z7) {
            this.f1637u = z7;
            if (this.f1626j == null || (valueAnimator = this.f1639w) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.f1639w.reverse();
                return;
            }
            float f7 = z7 ? 0.0f : 1.0f;
            this.f1639w.setFloatValues(1.0f - f7, f7);
            this.f1639w.start();
        }
    }

    private void d0(boolean z7) {
        Map map;
        WeakReference weakReference = this.O;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z7) {
                if (this.V != null) {
                    return;
                } else {
                    this.V = new HashMap(childCount);
                }
            }
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if (childAt != this.O.get()) {
                    if (z7) {
                        this.V.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f1619c) {
                            ViewCompat.setImportantForAccessibility(childAt, 4);
                        }
                    } else if (this.f1619c && (map = this.V) != null && map.containsKey(childAt)) {
                        ViewCompat.setImportantForAccessibility(childAt, ((Integer) this.V.get(childAt)).intValue());
                    }
                }
            }
            if (!z7) {
                this.V = null;
            } else if (this.f1619c) {
                ((View) this.O.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(boolean z7) {
        View view;
        if (this.O != null) {
            p();
            if (this.G != 4 || (view = (View) this.O.get()) == null) {
                return;
            }
            if (z7) {
                Y(this.G);
            } else {
                view.requestLayout();
            }
        }
    }

    private int n(View view, int i7, int i8) {
        return ViewCompat.addAccessibilityAction(view, view.getResources().getString(i7), s(i8));
    }

    private void p() {
        int iR = r();
        if (this.f1618b) {
            this.B = Math.max(this.N - iR, this.f1641y);
        } else {
            this.B = this.N - iR;
        }
    }

    private void q() {
        this.f1642z = (int) (this.N * (1.0f - this.A));
    }

    private int r() {
        int i7;
        return this.f1622f ? Math.min(Math.max(this.f1623g, this.N - ((this.M * 9) / 16)), this.L) + this.f1634r : (this.f1629m || this.f1630n || (i7 = this.f1628l) <= 0) ? this.f1621e + this.f1634r : Math.max(this.f1621e, i7 + this.f1624h);
    }

    private AccessibilityViewCommand s(int i7) {
        return new f(i7);
    }

    private void t(Context context, AttributeSet attributeSet, boolean z7) {
        u(context, attributeSet, z7, null);
    }

    private void u(Context context, AttributeSet attributeSet, boolean z7, ColorStateList colorStateList) {
        if (this.f1625i) {
            this.f1636t = m.e(context, attributeSet, R$attr.bottomSheetStyle, Y).m();
            v2.h hVar = new v2.h(this.f1636t);
            this.f1626j = hVar;
            hVar.P(context);
            if (z7 && colorStateList != null) {
                this.f1626j.a0(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.f1626j.setTint(typedValue.data);
        }
    }

    private void v() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1639w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f1639w.addUpdateListener(new c());
    }

    public static BottomSheetBehavior y(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    v2.h A() {
        return this.f1626j;
    }

    public int B() {
        if (this.f1622f) {
            return -1;
        }
        return this.f1621e;
    }

    public int C() {
        return this.G;
    }

    public boolean E() {
        return this.f1629m;
    }

    public void F(g gVar) {
        this.Q.remove(gVar);
    }

    public void J(boolean z7) {
        this.F = z7;
    }

    public void K(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f1640x = i7;
    }

    public void L(boolean z7) {
        if (this.f1618b == z7) {
            return;
        }
        this.f1618b = z7;
        if (this.O != null) {
            p();
        }
        V((this.f1618b && this.G == 6) ? 3 : this.G);
        b0();
    }

    public void M(boolean z7) {
        this.f1629m = z7;
    }

    public void N(float f7) {
        if (f7 <= 0.0f || f7 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.A = f7;
        if (this.O != null) {
            q();
        }
    }

    public void O(boolean z7) {
        if (this.D != z7) {
            this.D = z7;
            if (!z7 && this.G == 5) {
                U(4);
            }
            b0();
        }
    }

    public void P(int i7) {
        this.f1627k = i7;
    }

    public void Q(int i7) {
        R(i7, false);
    }

    public final void R(int i7, boolean z7) {
        if (i7 == -1) {
            if (this.f1622f) {
                return;
            } else {
                this.f1622f = true;
            }
        } else {
            if (!this.f1622f && this.f1621e == i7) {
                return;
            }
            this.f1622f = false;
            this.f1621e = Math.max(0, i7);
        }
        e0(z7);
    }

    public void S(int i7) {
        this.f1617a = i7;
    }

    public void T(boolean z7) {
        this.E = z7;
    }

    public void U(int i7) {
        if (i7 == this.G) {
            return;
        }
        if (this.O != null) {
            Y(i7);
            return;
        }
        if (i7 == 4 || i7 == 3 || i7 == 6 || (this.D && i7 == 5)) {
            this.G = i7;
        }
    }

    void V(int i7) {
        View view;
        if (this.G == i7) {
            return;
        }
        this.G = i7;
        WeakReference weakReference = this.O;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i7 == 3) {
            d0(true);
        } else if (i7 == 6 || i7 == 5 || i7 == 4) {
            d0(false);
        }
        c0(i7);
        for (int i8 = 0; i8 < this.Q.size(); i8++) {
            ((g) this.Q.get(i8)).b(view, i7);
        }
        b0();
    }

    void X(View view, int i7) {
        int iZ;
        int i8;
        if (i7 == 4) {
            iZ = this.B;
        } else if (i7 == 6) {
            iZ = this.f1642z;
            if (this.f1618b && iZ <= (i8 = this.f1641y)) {
                i7 = 3;
                iZ = i8;
            }
        } else if (i7 == 3) {
            iZ = z();
        } else {
            if (!this.D || i7 != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i7);
            }
            iZ = this.N;
        }
        a0(view, i7, iZ, false);
    }

    boolean Z(View view, float f7) {
        if (this.E) {
            return true;
        }
        if (view.getTop() < this.B) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f7 * 0.1f)) - ((float) this.B)) / ((float) r()) > 0.5f;
    }

    void a0(View view, int i7, int i8, boolean z7) {
        ViewDragHelper viewDragHelper = this.H;
        if (viewDragHelper == null || (!z7 ? viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i8) : viewDragHelper.settleCapturedViewAt(view.getLeft(), i8))) {
            V(i7);
            return;
        }
        V(2);
        c0(i7);
        if (this.f1638v == null) {
            this.f1638v = new h(view, i7);
        }
        if (this.f1638v.f1661b) {
            this.f1638v.f1662c = i7;
            return;
        }
        h hVar = this.f1638v;
        hVar.f1662c = i7;
        ViewCompat.postOnAnimation(view, hVar);
        this.f1638v.f1661b = true;
    }

    public void o(g gVar) {
        if (this.Q.contains(gVar)) {
            return;
        }
        this.Q.add(gVar);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.O = null;
        this.H = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.O = null;
        this.H = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper;
        if (!view.isShown() || !this.F) {
            this.I = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            H();
        }
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        this.R.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x7 = (int) motionEvent.getX();
            this.T = (int) motionEvent.getY();
            if (this.G != 2) {
                WeakReference weakReference = this.P;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.isPointInChildBounds(view2, x7, this.T)) {
                    this.S = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.U = true;
                }
            }
            this.I = this.S == -1 && !coordinatorLayout.isPointInChildBounds(view, x7, this.T);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.U = false;
            this.S = -1;
            if (this.I) {
                this.I = false;
                return false;
            }
        }
        if (!this.I && (viewDragHelper = this.H) != null && viewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.P;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.I || this.G == 1 || coordinatorLayout.isPointInChildBounds(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.H == null || Math.abs(((float) this.T) - motionEvent.getY()) <= ((float) this.H.getTouchSlop())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
        v2.h hVar;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.O == null) {
            this.f1623g = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            W(view);
            this.O = new WeakReference(view);
            if (this.f1625i && (hVar = this.f1626j) != null) {
                ViewCompat.setBackground(view, hVar);
            }
            v2.h hVar2 = this.f1626j;
            if (hVar2 != null) {
                float elevation = this.C;
                if (elevation == -1.0f) {
                    elevation = ViewCompat.getElevation(view);
                }
                hVar2.Z(elevation);
                boolean z7 = this.G == 3;
                this.f1637u = z7;
                this.f1626j.b0(z7 ? 0.0f : 1.0f);
            }
            b0();
            if (ViewCompat.getImportantForAccessibility(view) == 0) {
                ViewCompat.setImportantForAccessibility(view, 1);
            }
            int measuredWidth = view.getMeasuredWidth();
            int i8 = this.f1627k;
            if (measuredWidth > i8 && i8 != -1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = this.f1627k;
                view.post(new a(view, layoutParams));
            }
        }
        if (this.H == null) {
            this.H = ViewDragHelper.create(coordinatorLayout, this.X);
        }
        int top = view.getTop();
        coordinatorLayout.onLayoutChild(view, i7);
        this.M = coordinatorLayout.getWidth();
        this.N = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.L = height;
        int i9 = this.N;
        int i10 = i9 - height;
        int i11 = this.f1635s;
        if (i10 < i11) {
            if (this.f1633q) {
                this.L = i9;
            } else {
                this.L = i9 - i11;
            }
        }
        this.f1641y = Math.max(0, i9 - this.L);
        q();
        p();
        int i12 = this.G;
        if (i12 == 3) {
            ViewCompat.offsetTopAndBottom(view, z());
        } else if (i12 == 6) {
            ViewCompat.offsetTopAndBottom(view, this.f1642z);
        } else if (this.D && i12 == 5) {
            ViewCompat.offsetTopAndBottom(view, this.N);
        } else if (i12 == 4) {
            ViewCompat.offsetTopAndBottom(view, this.B);
        } else if (i12 == 1 || i12 == 2) {
            ViewCompat.offsetTopAndBottom(view, top - view.getTop());
        }
        this.P = new WeakReference(x(view));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f7, float f8) {
        WeakReference weakReference = this.P;
        if (weakReference == null || view2 != weakReference.get()) {
            return false;
        }
        return this.G != 3 || super.onNestedPreFling(coordinatorLayout, view, view2, f7, f8);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i8, int[] iArr, int i9) {
        if (i9 == 1) {
            return;
        }
        WeakReference weakReference = this.P;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i10 = top - i8;
        if (i8 > 0) {
            if (i10 < z()) {
                int iZ = top - z();
                iArr[1] = iZ;
                ViewCompat.offsetTopAndBottom(view, -iZ);
                V(3);
            } else {
                if (!this.F) {
                    return;
                }
                iArr[1] = i8;
                ViewCompat.offsetTopAndBottom(view, -i8);
                V(1);
            }
        } else if (i8 < 0 && !view2.canScrollVertically(-1)) {
            int i11 = this.B;
            if (i10 > i11 && !this.D) {
                int i12 = top - i11;
                iArr[1] = i12;
                ViewCompat.offsetTopAndBottom(view, -i12);
                V(4);
            } else {
                if (!this.F) {
                    return;
                }
                iArr[1] = i8;
                ViewCompat.offsetTopAndBottom(view, -i8);
                V(1);
            }
        }
        w(view.getTop());
        this.J = i8;
        this.K = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i8, int i9, int i10, int i11, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, view, savedState.getSuperState());
        I(savedState);
        int i7 = savedState.f1643a;
        if (i7 == 1 || i7 == 2) {
            this.G = 4;
        } else {
            this.G = i7;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, view), this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i8) {
        this.J = 0;
        this.K = false;
        return (i7 & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i7) {
        int iZ;
        int i8 = 3;
        if (view.getTop() == z()) {
            V(3);
            return;
        }
        WeakReference weakReference = this.P;
        if (weakReference != null && view2 == weakReference.get() && this.K) {
            if (this.J > 0) {
                if (this.f1618b) {
                    iZ = this.f1641y;
                } else {
                    int top = view.getTop();
                    int i9 = this.f1642z;
                    if (top > i9) {
                        i8 = 6;
                        iZ = i9;
                    } else {
                        iZ = z();
                    }
                }
            } else if (this.D && Z(view, D())) {
                iZ = this.N;
                i8 = 5;
            } else if (this.J == 0) {
                int top2 = view.getTop();
                if (!this.f1618b) {
                    int i10 = this.f1642z;
                    if (top2 < i10) {
                        if (top2 < Math.abs(top2 - this.B)) {
                            iZ = z();
                        } else {
                            iZ = this.f1642z;
                        }
                    } else if (Math.abs(top2 - i10) < Math.abs(top2 - this.B)) {
                        iZ = this.f1642z;
                    } else {
                        iZ = this.B;
                        i8 = 4;
                    }
                    i8 = 6;
                } else if (Math.abs(top2 - this.f1641y) < Math.abs(top2 - this.B)) {
                    iZ = this.f1641y;
                } else {
                    iZ = this.B;
                    i8 = 4;
                }
            } else {
                if (this.f1618b) {
                    iZ = this.B;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - this.f1642z) < Math.abs(top3 - this.B)) {
                        iZ = this.f1642z;
                        i8 = 6;
                    } else {
                        iZ = this.B;
                    }
                }
                i8 = 4;
            }
            a0(view, i8, iZ, false);
            this.K = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.G == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.H;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            H();
        }
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        this.R.addMovement(motionEvent);
        if (this.H != null && actionMasked == 2 && !this.I && Math.abs(this.T - motionEvent.getY()) > this.H.getTouchSlop()) {
            this.H.captureChildView(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.I;
    }

    void w(int i7) {
        float f7;
        float fZ;
        View view = (View) this.O.get();
        if (view == null || this.Q.isEmpty()) {
            return;
        }
        int i8 = this.B;
        if (i7 > i8 || i8 == z()) {
            int i9 = this.B;
            f7 = i9 - i7;
            fZ = this.N - i9;
        } else {
            int i10 = this.B;
            f7 = i10 - i7;
            fZ = i10 - z();
        }
        float f8 = f7 / fZ;
        for (int i11 = 0; i11 < this.Q.size(); i11++) {
            ((g) this.Q.get(i11)).a(view, f8);
        }
    }

    View x(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View viewX = x(viewGroup.getChildAt(i7));
            if (viewX != null) {
                return viewX;
            }
        }
        return null;
    }

    public int z() {
        if (this.f1618b) {
            return this.f1641y;
        }
        return Math.max(this.f1640x, this.f1633q ? 0 : this.f1635s);
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f1643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f1647e;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1643a = parcel.readInt();
            this.f1644b = parcel.readInt();
            this.f1645c = parcel.readInt() == 1;
            this.f1646d = parcel.readInt() == 1;
            this.f1647e = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f1643a);
            parcel.writeInt(this.f1644b);
            parcel.writeInt(this.f1645c ? 1 : 0);
            parcel.writeInt(this.f1646d ? 1 : 0);
            parcel.writeInt(this.f1647e ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f1643a = bottomSheetBehavior.G;
            this.f1644b = bottomSheetBehavior.f1621e;
            this.f1645c = bottomSheetBehavior.f1618b;
            this.f1646d = bottomSheetBehavior.D;
            this.f1647e = bottomSheetBehavior.E;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i7;
        super(context, attributeSet);
        this.f1617a = 0;
        this.f1618b = true;
        this.f1619c = false;
        this.f1627k = -1;
        this.f1638v = null;
        this.A = 0.5f;
        this.C = -1.0f;
        this.F = true;
        this.G = 4;
        this.Q = new ArrayList();
        this.W = -1;
        this.X = new e();
        this.f1624h = context.getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        this.f1625i = typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance);
        int i8 = R$styleable.BottomSheetBehavior_Layout_backgroundTint;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i8);
        if (zHasValue) {
            u(context, attributeSet, zHasValue, s2.c.a(context, typedArrayObtainStyledAttributes, i8));
        } else {
            t(context, attributeSet, zHasValue);
        }
        v();
        this.C = typedArrayObtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i9 = R$styleable.BottomSheetBehavior_Layout_android_maxWidth;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            P(typedArrayObtainStyledAttributes.getDimensionPixelSize(i9, -1));
        }
        int i10 = R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i10);
        if (typedValuePeekValue != null && (i7 = typedValuePeekValue.data) == -1) {
            Q(i7);
        } else {
            Q(typedArrayObtainStyledAttributes.getDimensionPixelSize(i10, -1));
        }
        O(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        M(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        L(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        T(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        J(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        S(typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        N(typedArrayObtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        int i11 = R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i11);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            K(typedValuePeekValue2.data);
        } else {
            K(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i11, 0));
        }
        this.f1630n = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f1631o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f1632p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f1633q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f1620d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
