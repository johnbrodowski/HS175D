package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.m;

/* JADX INFO: loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    private static final int D = R$style.Widget_Design_CollapsingToolbar;
    private boolean A;
    private int B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f1450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f1452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Rect f1457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final com.google.android.material.internal.a f1458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final o2.a f1459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1460m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1461n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f1462o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Drawable f1463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ValueAnimator f1466s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f1467t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1468u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AppBarLayout.e f1469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f1470w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f1471x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    WindowInsetsCompat f1472y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1473z;

    class a implements OnApplyWindowInsetsListener {
        a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            return CollapsingToolbarLayout.this.n(windowInsetsCompat);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    private class d implements AppBarLayout.e {
        d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c
        public void a(AppBarLayout appBarLayout, int i7) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f1470w = i7;
            WindowInsetsCompat windowInsetsCompat = collapsingToolbarLayout.f1472y;
            int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i8);
                c cVar = (c) childAt.getLayoutParams();
                e eVarJ = CollapsingToolbarLayout.j(childAt);
                int i9 = cVar.f1476a;
                if (i9 == 1) {
                    eVarJ.j(MathUtils.clamp(-i7, 0, CollapsingToolbarLayout.this.h(childAt)));
                } else if (i9 == 2) {
                    eVarJ.j(Math.round((-i7) * cVar.f1477b));
                }
            }
            CollapsingToolbarLayout.this.u();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f1463p != null && systemWindowInsetTop > 0) {
                ViewCompat.postInvalidateOnAnimation(collapsingToolbarLayout2);
            }
            int height = (CollapsingToolbarLayout.this.getHeight() - ViewCompat.getMinimumHeight(CollapsingToolbarLayout.this)) - systemWindowInsetTop;
            float f7 = height;
            CollapsingToolbarLayout.this.f1458k.r0(Math.min(1.0f, (r0 - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f7));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.f1458k.f0(collapsingToolbarLayout3.f1470w + height);
            CollapsingToolbarLayout.this.f1458k.p0(Math.abs(i7) / f7);
        }
    }

    public CollapsingToolbarLayout(@NonNull Context context) {
        this(context, null);
    }

    private void a(int i7) {
        c();
        ValueAnimator valueAnimator = this.f1466s;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f1466s = valueAnimator2;
            valueAnimator2.setDuration(this.f1467t);
            this.f1466s.setInterpolator(i7 > this.f1464q ? j2.a.f8602c : j2.a.f8603d);
            this.f1466s.addUpdateListener(new b());
        } else if (valueAnimator.isRunning()) {
            this.f1466s.cancel();
        }
        this.f1466s.setIntValues(this.f1464q, i7);
        this.f1466s.start();
    }

    private void b(AppBarLayout appBarLayout) {
        if (k()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    private void c() {
        if (this.f1448a) {
            ViewGroup viewGroup = null;
            this.f1450c = null;
            this.f1451d = null;
            int i7 = this.f1449b;
            if (i7 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i7);
                this.f1450c = viewGroup2;
                if (viewGroup2 != null) {
                    this.f1451d = d(viewGroup2);
                }
            }
            if (this.f1450c == null) {
                int childCount = getChildCount();
                int i8 = 0;
                while (true) {
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i8);
                    if (l(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i8++;
                }
                this.f1450c = viewGroup;
            }
            t();
            this.f1448a = false;
        }
    }

    private View d(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    private static int g(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private static CharSequence i(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    static e j(View view) {
        int i7 = R$id.view_offset_helper;
        e eVar = (e) view.getTag(i7);
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(view);
        view.setTag(i7, eVar2);
        return eVar2;
    }

    private boolean k() {
        return this.f1471x == 1;
    }

    private static boolean l(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    private boolean m(View view) {
        View view2 = this.f1451d;
        if (view2 == null || view2 == this) {
            if (view != this.f1450c) {
                return false;
            }
        } else if (view != view2) {
            return false;
        }
        return true;
    }

    private void p(boolean z7) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.f1451d;
        if (view == null) {
            view = this.f1450c;
        }
        int iH = h(view);
        com.google.android.material.internal.c.a(this, this.f1452e, this.f1457j);
        ViewGroup viewGroup = this.f1450c;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        com.google.android.material.internal.a aVar = this.f1458k;
        Rect rect = this.f1457j;
        int i7 = rect.left + (z7 ? titleMarginEnd : titleMarginStart);
        int i8 = rect.top + iH + titleMarginTop;
        int i9 = rect.right;
        if (!z7) {
            titleMarginStart = titleMarginEnd;
        }
        aVar.X(i7, i8, i9 - titleMarginStart, (rect.bottom + iH) - titleMarginBottom);
    }

    private void q() {
        setContentDescription(getTitle());
    }

    private void r(Drawable drawable, int i7, int i8) {
        s(drawable, this.f1450c, i7, i8);
    }

    private void s(Drawable drawable, View view, int i7, int i8) {
        if (k() && view != null && this.f1460m) {
            i8 = view.getBottom();
        }
        drawable.setBounds(0, 0, i7, i8);
    }

    private void t() {
        View view;
        if (!this.f1460m && (view = this.f1452e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1452e);
            }
        }
        if (!this.f1460m || this.f1450c == null) {
            return;
        }
        if (this.f1452e == null) {
            this.f1452e = new View(getContext());
        }
        if (this.f1452e.getParent() == null) {
            this.f1450c.addView(this.f1452e, -1, -1);
        }
    }

    private void v(int i7, int i8, int i9, int i10, boolean z7) {
        View view;
        if (!this.f1460m || (view = this.f1452e) == null) {
            return;
        }
        boolean z8 = ViewCompat.isAttachedToWindow(view) && this.f1452e.getVisibility() == 0;
        this.f1461n = z8;
        if (z8 || z7) {
            boolean z9 = ViewCompat.getLayoutDirection(this) == 1;
            p(z9);
            this.f1458k.g0(z9 ? this.f1455h : this.f1453f, this.f1457j.top + this.f1454g, (i9 - i7) - (z9 ? this.f1453f : this.f1455h), (i10 - i8) - this.f1456i);
            this.f1458k.V(z7);
        }
    }

    private void w() {
        if (this.f1450c != null && this.f1460m && TextUtils.isEmpty(this.f1458k.K())) {
            setTitle(i(this.f1450c));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        c();
        if (this.f1450c == null && (drawable = this.f1462o) != null && this.f1464q > 0) {
            drawable.mutate().setAlpha(this.f1464q);
            this.f1462o.draw(canvas);
        }
        if (this.f1460m && this.f1461n) {
            if (this.f1450c == null || this.f1462o == null || this.f1464q <= 0 || !k() || this.f1458k.D() >= this.f1458k.E()) {
                this.f1458k.m(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f1462o.getBounds(), Region.Op.DIFFERENCE);
                this.f1458k.m(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f1463p == null || this.f1464q <= 0) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f1472y;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f1463p.setBounds(0, -this.f1470w, getWidth(), systemWindowInsetTop - this.f1470w);
            this.f1463p.mutate().setAlpha(this.f1464q);
            this.f1463p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j7) {
        boolean z7;
        if (this.f1462o == null || this.f1464q <= 0 || !m(view)) {
            z7 = false;
        } else {
            s(this.f1462o, view, getWidth(), getHeight());
            this.f1462o.mutate().setAlpha(this.f1464q);
            this.f1462o.draw(canvas);
            z7 = true;
        }
        return super.drawChild(canvas, view, j7) || z7;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1463p;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f1462o;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.a aVar = this.f1458k;
        if (aVar != null) {
            state |= aVar.z0(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        return new c(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }

    public int getCollapsedTitleGravity() {
        return this.f1458k.r();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f1458k.v();
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.f1462o;
    }

    public int getExpandedTitleGravity() {
        return this.f1458k.A();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f1456i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f1455h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f1453f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f1454g;
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f1458k.C();
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getHyphenationFrequency() {
        return this.f1458k.F();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getLineCount() {
        return this.f1458k.G();
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getLineSpacingAdd() {
        return this.f1458k.H();
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getLineSpacingMultiplier() {
        return this.f1458k.I();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getMaxLines() {
        return this.f1458k.J();
    }

    int getScrimAlpha() {
        return this.f1464q;
    }

    public long getScrimAnimationDuration() {
        return this.f1467t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i7 = this.f1468u;
        if (i7 >= 0) {
            return i7 + this.f1473z + this.B;
        }
        WindowInsetsCompat windowInsetsCompat = this.f1472y;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        int minimumHeight = ViewCompat.getMinimumHeight(this);
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + systemWindowInsetTop, getHeight()) : getHeight() / 3;
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.f1463p;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.f1460m) {
            return this.f1458k.K();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f1471x;
    }

    final int h(View view) {
        return ((getHeight() - j(view).b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((c) view.getLayoutParams())).bottomMargin;
    }

    WindowInsetsCompat n(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.getFitsSystemWindows(this) ? windowInsetsCompat : null;
        if (!ObjectsCompat.equals(this.f1472y, windowInsetsCompat2)) {
            this.f1472y = windowInsetsCompat2;
            requestLayout();
        }
        return windowInsetsCompat.consumeSystemWindowInsets();
    }

    public void o(boolean z7, boolean z8) {
        if (this.f1465r != z7) {
            if (z8) {
                a(z7 ? 255 : 0);
            } else {
                setScrimAlpha(z7 ? 255 : 0);
            }
            this.f1465r = z7;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            b(appBarLayout);
            ViewCompat.setFitsSystemWindows(this, ViewCompat.getFitsSystemWindows(appBarLayout));
            if (this.f1469v == null) {
                this.f1469v = new d();
            }
            appBarLayout.b(this.f1469v);
            ViewCompat.requestApplyInsets(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.e eVar = this.f1469v;
        if (eVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).p(eVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
        WindowInsetsCompat windowInsetsCompat = this.f1472y;
        if (windowInsetsCompat != null) {
            int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (!ViewCompat.getFitsSystemWindows(childAt) && childAt.getTop() < systemWindowInsetTop) {
                    ViewCompat.offsetTopAndBottom(childAt, systemWindowInsetTop);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            j(getChildAt(i12)).g();
        }
        v(i7, i8, i9, i10, false);
        w();
        u();
        int childCount3 = getChildCount();
        for (int i13 = 0; i13 < childCount3; i13++) {
            j(getChildAt(i13)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        c();
        super.onMeasure(i7, i8);
        int mode = View.MeasureSpec.getMode(i8);
        WindowInsetsCompat windowInsetsCompat = this.f1472y;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        if ((mode == 0 || this.A) && systemWindowInsetTop > 0) {
            this.f1473z = systemWindowInsetTop;
            super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + systemWindowInsetTop, BasicMeasure.EXACTLY));
        }
        if (this.C && this.f1458k.J() > 1) {
            w();
            v(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int iG = this.f1458k.G();
            if (iG > 1) {
                this.B = Math.round(this.f1458k.z()) * (iG - 1);
                super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.B, BasicMeasure.EXACTLY));
            }
        }
        ViewGroup viewGroup = this.f1450c;
        if (viewGroup != null) {
            View view = this.f1451d;
            if (view == null || view == this) {
                setMinimumHeight(g(viewGroup));
            } else {
                setMinimumHeight(g(view));
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        Drawable drawable = this.f1462o;
        if (drawable != null) {
            r(drawable, i7, i8);
        }
    }

    public void setCollapsedTitleGravity(int i7) {
        this.f1458k.c0(i7);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i7) {
        this.f1458k.Z(i7);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i7) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i7));
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        this.f1458k.d0(typeface);
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f1462o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1462o = drawableMutate;
            if (drawableMutate != null) {
                r(drawableMutate, getWidth(), getHeight());
                this.f1462o.setCallback(this);
                this.f1462o.setAlpha(this.f1464q);
            }
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i7) {
        setContentScrim(new ColorDrawable(i7));
    }

    public void setContentScrimResource(@DrawableRes int i7) {
        setContentScrim(ContextCompat.getDrawable(getContext(), i7));
    }

    public void setExpandedTitleColor(@ColorInt int i7) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i7));
    }

    public void setExpandedTitleGravity(int i7) {
        this.f1458k.l0(i7);
    }

    public void setExpandedTitleMarginBottom(int i7) {
        this.f1456i = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i7) {
        this.f1455h = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i7) {
        this.f1453f = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i7) {
        this.f1454g = i7;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i7) {
        this.f1458k.i0(i7);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1458k.k0(colorStateList);
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        this.f1458k.n0(typeface);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setExtraMultilineHeightEnabled(boolean z7) {
        this.C = z7;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setForceApplySystemWindowInsetTop(boolean z7) {
        this.A = z7;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setHyphenationFrequency(int i7) {
        this.f1458k.s0(i7);
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setLineSpacingAdd(float f7) {
        this.f1458k.u0(f7);
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setLineSpacingMultiplier(@FloatRange(from = 0.0d) float f7) {
        this.f1458k.v0(f7);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setMaxLines(int i7) {
        this.f1458k.w0(i7);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setRtlTextDirectionHeuristicsEnabled(boolean z7) {
        this.f1458k.y0(z7);
    }

    void setScrimAlpha(int i7) {
        ViewGroup viewGroup;
        if (i7 != this.f1464q) {
            if (this.f1462o != null && (viewGroup = this.f1450c) != null) {
                ViewCompat.postInvalidateOnAnimation(viewGroup);
            }
            this.f1464q = i7;
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void setScrimAnimationDuration(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j7) {
        this.f1467t = j7;
    }

    public void setScrimVisibleHeightTrigger(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i7) {
        if (this.f1468u != i7) {
            this.f1468u = i7;
            u();
        }
    }

    public void setScrimsShown(boolean z7) {
        o(z7, ViewCompat.isLaidOut(this) && !isInEditMode());
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f1463p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1463p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1463p.setState(getDrawableState());
                }
                DrawableCompat.setLayoutDirection(this.f1463p, ViewCompat.getLayoutDirection(this));
                this.f1463p.setVisible(getVisibility() == 0, false);
                this.f1463p.setCallback(this);
                this.f1463p.setAlpha(this.f1464q);
            }
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i7) {
        setStatusBarScrim(new ColorDrawable(i7));
    }

    public void setStatusBarScrimResource(@DrawableRes int i7) {
        setStatusBarScrim(ContextCompat.getDrawable(getContext(), i7));
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f1458k.A0(charSequence);
        q();
    }

    public void setTitleCollapseMode(int i7) {
        this.f1471x = i7;
        boolean zK = k();
        this.f1458k.q0(zK);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            b((AppBarLayout) parent);
        }
        if (zK && this.f1462o == null) {
            setContentScrimColor(this.f1459l.d(getResources().getDimension(R$dimen.design_appbar_elevation)));
        }
    }

    public void setTitleEnabled(boolean z7) {
        if (z7 != this.f1460m) {
            this.f1460m = z7;
            q();
            t();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z7 = i7 == 0;
        Drawable drawable = this.f1463p;
        if (drawable != null && drawable.isVisible() != z7) {
            this.f1463p.setVisible(z7, false);
        }
        Drawable drawable2 = this.f1462o;
        if (drawable2 == null || drawable2.isVisible() == z7) {
            return;
        }
        this.f1462o.setVisible(z7, false);
    }

    final void u() {
        if (this.f1462o == null && this.f1463p == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f1470w < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1462o || drawable == this.f1463p;
    }

    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.collapsingToolbarLayoutStyle);
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1458k.b0(colorStateList);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = D;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        this.f1448a = true;
        this.f1457j = new Rect();
        this.f1468u = -1;
        this.f1473z = 0;
        this.B = 0;
        Context context2 = getContext();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.f1458k = aVar;
        aVar.B0(j2.a.f8604e);
        aVar.y0(false);
        this.f1459l = new o2.a(context2);
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.CollapsingToolbarLayout, i7, i8, new int[0]);
        aVar.l0(typedArrayH.getInt(R$styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        aVar.c0(typedArrayH.getInt(R$styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayH.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f1456i = dimensionPixelSize;
        this.f1455h = dimensionPixelSize;
        this.f1454g = dimensionPixelSize;
        this.f1453f = dimensionPixelSize;
        int i9 = R$styleable.CollapsingToolbarLayout_expandedTitleMarginStart;
        if (typedArrayH.hasValue(i9)) {
            this.f1453f = typedArrayH.getDimensionPixelSize(i9, 0);
        }
        int i10 = R$styleable.CollapsingToolbarLayout_expandedTitleMarginEnd;
        if (typedArrayH.hasValue(i10)) {
            this.f1455h = typedArrayH.getDimensionPixelSize(i10, 0);
        }
        int i11 = R$styleable.CollapsingToolbarLayout_expandedTitleMarginTop;
        if (typedArrayH.hasValue(i11)) {
            this.f1454g = typedArrayH.getDimensionPixelSize(i11, 0);
        }
        int i12 = R$styleable.CollapsingToolbarLayout_expandedTitleMarginBottom;
        if (typedArrayH.hasValue(i12)) {
            this.f1456i = typedArrayH.getDimensionPixelSize(i12, 0);
        }
        this.f1460m = typedArrayH.getBoolean(R$styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayH.getText(R$styleable.CollapsingToolbarLayout_title));
        aVar.i0(R$style.TextAppearance_Design_CollapsingToolbar_Expanded);
        aVar.Z(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        int i13 = R$styleable.CollapsingToolbarLayout_expandedTitleTextAppearance;
        if (typedArrayH.hasValue(i13)) {
            aVar.i0(typedArrayH.getResourceId(i13, 0));
        }
        int i14 = R$styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance;
        if (typedArrayH.hasValue(i14)) {
            aVar.Z(typedArrayH.getResourceId(i14, 0));
        }
        this.f1468u = typedArrayH.getDimensionPixelSize(R$styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        int i15 = R$styleable.CollapsingToolbarLayout_maxLines;
        if (typedArrayH.hasValue(i15)) {
            aVar.w0(typedArrayH.getInt(i15, 1));
        }
        this.f1467t = typedArrayH.getInt(R$styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(typedArrayH.getDrawable(R$styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayH.getDrawable(R$styleable.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayH.getInt(R$styleable.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.f1449b = typedArrayH.getResourceId(R$styleable.CollapsingToolbarLayout_toolbarId, -1);
        this.A = typedArrayH.getBoolean(R$styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.C = typedArrayH.getBoolean(R$styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayH.recycle();
        setWillNotDraw(false);
        ViewCompat.setOnApplyWindowInsetsListener(this, new a());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public static class c extends FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f1477b;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1476a = 0;
            this.f1477b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsingToolbarLayout_Layout);
            this.f1476a = typedArrayObtainStyledAttributes.getInt(R$styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            a(typedArrayObtainStyledAttributes.getFloat(R$styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public void a(float f7) {
            this.f1477b = f7;
        }

        public c(int i7, int i8) {
            super(i7, i8);
            this.f1476a = 0;
            this.f1477b = 0.5f;
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1476a = 0;
            this.f1477b = 0.5f;
        }
    }
}
