package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.m;
import com.google.android.material.internal.q;
import j2.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AttachedBehavior {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f1559v = R$style.Widget_MaterialComponents_BottomAppBar;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v2.h f1561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Animator f1562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animator f1563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f1567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f1568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f1569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1570k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList f1571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1572m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1573n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1574o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Behavior f1575p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1576q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1577r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1578s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    AnimatorListenerAdapter f1579t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    k f1580u;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1587b;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f1586a);
            parcel.writeInt(this.f1587b ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1586a = parcel.readInt();
            this.f1587b = parcel.readInt() != 0;
        }
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.f1573n) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.T(bottomAppBar.f1564e, BottomAppBar.this.f1574o);
        }
    }

    class b implements k {
        b() {
        }

        @Override // j2.k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(FloatingActionButton floatingActionButton) {
            BottomAppBar.this.f1561b.b0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // j2.k
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(FloatingActionButton floatingActionButton) {
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().h() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().n(translationX);
                BottomAppBar.this.f1561b.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().c() != fMax) {
                BottomAppBar.this.getTopEdgeTreatment().i(fMax);
                BottomAppBar.this.f1561b.invalidateSelf();
            }
            BottomAppBar.this.f1561b.b0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    class c implements q.e {
        c() {
        }

        @Override // com.google.android.material.internal.q.e
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, q.f fVar) {
            boolean z7;
            if (BottomAppBar.this.f1567h) {
                BottomAppBar.this.f1576q = windowInsetsCompat.getSystemWindowInsetBottom();
            }
            boolean z8 = false;
            if (BottomAppBar.this.f1568i) {
                z7 = BottomAppBar.this.f1578s != windowInsetsCompat.getSystemWindowInsetLeft();
                BottomAppBar.this.f1578s = windowInsetsCompat.getSystemWindowInsetLeft();
            } else {
                z7 = false;
            }
            if (BottomAppBar.this.f1569j) {
                boolean z9 = BottomAppBar.this.f1577r != windowInsetsCompat.getSystemWindowInsetRight();
                BottomAppBar.this.f1577r = windowInsetsCompat.getSystemWindowInsetRight();
                z8 = z9;
            }
            if (z7 || z8) {
                BottomAppBar.this.I();
                BottomAppBar.this.X();
                BottomAppBar.this.W();
            }
            return windowInsetsCompat;
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.M();
            BottomAppBar.this.f1562c = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.N();
        }
    }

    class e extends FloatingActionButton.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1592a;

        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.M();
            }
        }

        e(int i7) {
            this.f1592a = i7;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.R(this.f1592a));
            floatingActionButton.u(new a());
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.M();
            BottomAppBar.this.f1573n = false;
            BottomAppBar.this.f1563d = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.N();
        }
    }

    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f1597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f1599d;

        g(ActionMenuView actionMenuView, int i7, boolean z7) {
            this.f1597b = actionMenuView;
            this.f1598c = i7;
            this.f1599d = z7;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1596a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f1596a) {
                return;
            }
            boolean z7 = BottomAppBar.this.f1572m != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.V(bottomAppBar.f1572m);
            BottomAppBar.this.b0(this.f1597b, this.f1598c, this.f1599d, z7);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f1601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1603c;

        h(ActionMenuView actionMenuView, int i7, boolean z7) {
            this.f1601a = actionMenuView;
            this.f1602b = i7;
            this.f1603c = z7;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1601a.setTranslationX(BottomAppBar.this.Q(r0, this.f1602b, this.f1603c));
        }
    }

    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f1579t.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonO = BottomAppBar.this.O();
            if (floatingActionButtonO != null) {
                floatingActionButtonO.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    public BottomAppBar(@NonNull Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(FloatingActionButton floatingActionButton) {
        floatingActionButton.e(this.f1579t);
        floatingActionButton.f(new i());
        floatingActionButton.g(this.f1580u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        Animator animator = this.f1563d;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f1562c;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void K(int i7, List list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(O(), "translationX", R(i7));
        objectAnimatorOfFloat.setDuration(300L);
        list.add(objectAnimatorOfFloat);
    }

    private void L(int i7, boolean z7, List list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        if (Math.abs(actionMenuView.getTranslationX() - Q(actionMenuView, i7, z7)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(objectAnimatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat2.addListener(new g(actionMenuView, i7, z7));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(150L);
            animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        ArrayList arrayList;
        int i7 = this.f1570k - 1;
        this.f1570k = i7;
        if (i7 != 0 || (arrayList = this.f1571l) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        ArrayList arrayList;
        int i7 = this.f1570k;
        this.f1570k = i7 + 1;
        if (i7 != 0 || (arrayList = this.f1571l) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton O() {
        View viewP = P();
        if (viewP instanceof FloatingActionButton) {
            return (FloatingActionButton) viewP;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View P() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).getDependents(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float R(int i7) {
        boolean zH = q.h(this);
        if (i7 == 1) {
            return ((getMeasuredWidth() / 2) - (this.f1560a + (zH ? this.f1578s : this.f1577r))) * (zH ? -1 : 1);
        }
        return 0.0f;
    }

    private boolean S() {
        FloatingActionButton floatingActionButtonO = O();
        return floatingActionButtonO != null && floatingActionButtonO.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(int i7, boolean z7) {
        if (!ViewCompat.isLaidOut(this)) {
            this.f1573n = false;
            V(this.f1572m);
            return;
        }
        Animator animator = this.f1563d;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!S()) {
            i7 = 0;
            z7 = false;
        }
        L(i7, z7, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f1563d = animatorSet;
        animatorSet.addListener(new f());
        this.f1563d.start();
    }

    private void U(int i7) {
        if (this.f1564e == i7 || !ViewCompat.isLaidOut(this)) {
            return;
        }
        Animator animator = this.f1562c;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f1565f == 1) {
            K(i7, arrayList);
        } else {
            J(i7, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f1562c = animatorSet;
        animatorSet.addListener(new d());
        this.f1562c.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f1563d != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (S()) {
            a0(actionMenuView, this.f1564e, this.f1574o);
        } else {
            a0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        getTopEdgeTreatment().n(getFabTranslationX());
        View viewP = P();
        this.f1561b.b0((this.f1574o && S()) ? 1.0f : 0.0f);
        if (viewP != null) {
            viewP.setTranslationY(getFabTranslationY());
            viewP.setTranslationX(getFabTranslationX());
        }
    }

    private void a0(ActionMenuView actionMenuView, int i7, boolean z7) {
        b0(actionMenuView, i7, z7, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(ActionMenuView actionMenuView, int i7, boolean z7, boolean z8) {
        h hVar = new h(actionMenuView, i7, z7);
        if (z8) {
            actionMenuView.post(hVar);
        } else {
            hVar.run();
        }
    }

    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f1576q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return R(this.f1564e);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f1578s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f1577r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public com.google.android.material.bottomappbar.a getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.a) this.f1561b.D().p();
    }

    protected void J(int i7, List list) {
        FloatingActionButton floatingActionButtonO = O();
        if (floatingActionButtonO == null || floatingActionButtonO.o()) {
            return;
        }
        N();
        floatingActionButtonO.m(new e(i7));
    }

    protected int Q(ActionMenuView actionMenuView, int i7, boolean z7) {
        if (i7 != 1 || !z7) {
            return 0;
        }
        boolean zH = q.h(this);
        int measuredWidth = zH ? getMeasuredWidth() : 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).gravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK) == 8388611) {
                measuredWidth = zH ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zH ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zH ? this.f1577r : -this.f1578s));
    }

    public void V(int i7) {
        if (i7 != 0) {
            this.f1572m = 0;
            getMenu().clear();
            inflateMenu(i7);
        }
    }

    public void Y(int i7, int i8) {
        this.f1572m = i8;
        this.f1573n = true;
        T(i7, this.f1574o);
        U(i7);
        this.f1564e = i7;
    }

    boolean Z(int i7) {
        float f7 = i7;
        if (f7 == getTopEdgeTreatment().g()) {
            return false;
        }
        getTopEdgeTreatment().m(f7);
        this.f1561b.invalidateSelf();
        return true;
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.f1561b.H();
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().c();
    }

    public int getFabAlignmentMode() {
        return this.f1564e;
    }

    public int getFabAnimationMode() {
        return this.f1565f;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().e();
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f();
    }

    public boolean getHideOnScroll() {
        return this.f1566g;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        v2.i.f(this, this.f1561b);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
        if (z7) {
            I();
            X();
        }
        W();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f1564e = savedState.f1586a;
        this.f1574o = savedState.f1587b;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1586a = this.f1564e;
        savedState.f1587b = this.f1574o;
        return savedState;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        DrawableCompat.setTintList(this.f1561b, colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f7) {
        if (f7 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().i(f7);
            this.f1561b.invalidateSelf();
            X();
        }
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        this.f1561b.Z(f7);
        getBehavior().c(this, this.f1561b.C() - this.f1561b.B());
    }

    public void setFabAlignmentMode(int i7) {
        Y(i7, 0);
    }

    public void setFabAnimationMode(int i7) {
        this.f1565f = i7;
    }

    void setFabCornerSize(@Dimension float f7) {
        if (f7 != getTopEdgeTreatment().d()) {
            getTopEdgeTreatment().j(f7);
            this.f1561b.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@Dimension float f7) {
        if (f7 != getFabCradleMargin()) {
            getTopEdgeTreatment().k(f7);
            this.f1561b.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f7) {
        if (f7 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().l(f7);
            this.f1561b.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z7) {
        this.f1566g = z7;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.bottomAppBarStyle);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public Behavior getBehavior() {
        if (this.f1575p == null) {
            this.f1575p = new Behavior();
        }
        return this.f1575p;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Rect f1581e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference f1582f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f1583g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final View.OnLayoutChangeListener f1584h;

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f1582f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.j(Behavior.this.f1581e);
                int iHeight = Behavior.this.f1581e.height();
                bottomAppBar.Z(iHeight);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.f1581e)));
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
                if (Behavior.this.f1583g == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R$dimen.mtrl_bottomappbar_fab_bottom_margin) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bottomAppBar.getRightInset();
                    if (q.h(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin += bottomAppBar.f1560a;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin += bottomAppBar.f1560a;
                    }
                }
            }
        }

        public Behavior() {
            this.f1584h = new a();
            this.f1581e = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i7) {
            this.f1582f = new WeakReference(bottomAppBar);
            View viewP = bottomAppBar.P();
            if (viewP != null && !ViewCompat.isLaidOut(viewP)) {
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) viewP.getLayoutParams();
                layoutParams.anchorGravity = 49;
                this.f1583g = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                if (viewP instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewP;
                    floatingActionButton.addOnLayoutChangeListener(this.f1584h);
                    bottomAppBar.H(floatingActionButton);
                }
                bottomAppBar.X();
            }
            coordinatorLayout.onLayoutChild(bottomAppBar, i7);
            return super.onLayoutChild(coordinatorLayout, bottomAppBar, i7);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i7, int i8) {
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view, view2, i7, i8);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1584h = new a();
            this.f1581e = new Rect();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = f1559v;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        v2.h hVar = new v2.h();
        this.f1561b = hVar;
        this.f1570k = 0;
        this.f1572m = 0;
        this.f1573n = false;
        this.f1574o = true;
        this.f1579t = new a();
        this.f1580u = new b();
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.BottomAppBar, i7, i8, new int[0]);
        ColorStateList colorStateListA = s2.c.a(context2, typedArrayH, R$styleable.BottomAppBar_backgroundTint);
        int dimensionPixelSize = typedArrayH.getDimensionPixelSize(R$styleable.BottomAppBar_elevation, 0);
        float dimensionPixelOffset = typedArrayH.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleMargin, 0);
        float dimensionPixelOffset2 = typedArrayH.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0);
        float dimensionPixelOffset3 = typedArrayH.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleVerticalOffset, 0);
        this.f1564e = typedArrayH.getInt(R$styleable.BottomAppBar_fabAlignmentMode, 0);
        this.f1565f = typedArrayH.getInt(R$styleable.BottomAppBar_fabAnimationMode, 0);
        this.f1566g = typedArrayH.getBoolean(R$styleable.BottomAppBar_hideOnScroll, false);
        this.f1567h = typedArrayH.getBoolean(R$styleable.BottomAppBar_paddingBottomSystemWindowInsets, false);
        this.f1568i = typedArrayH.getBoolean(R$styleable.BottomAppBar_paddingLeftSystemWindowInsets, false);
        this.f1569j = typedArrayH.getBoolean(R$styleable.BottomAppBar_paddingRightSystemWindowInsets, false);
        typedArrayH.recycle();
        this.f1560a = getResources().getDimensionPixelOffset(R$dimen.mtrl_bottomappbar_fabOffsetEndMode);
        hVar.setShapeAppearanceModel(v2.m.a().B(new com.google.android.material.bottomappbar.a(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3)).m());
        hVar.h0(2);
        hVar.d0(Paint.Style.FILL);
        hVar.P(context2);
        setElevation(dimensionPixelSize);
        DrawableCompat.setTintList(hVar, colorStateListA);
        ViewCompat.setBackground(this, hVar);
        q.a(this, attributeSet, i7, i8, new c());
    }
}
