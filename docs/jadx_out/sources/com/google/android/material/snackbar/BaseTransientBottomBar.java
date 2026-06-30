package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.c;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f2538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final SnackbarBaseLayout f2540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.snackbar.a f2541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f2544g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f2548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2550m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2551n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2552o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2553p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f2554q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Behavior f2555r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AccessibilityManager f2556s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f2535v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int[] f2536w = {R$attr.snackbarStyle};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f2537x = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final Handler f2534u = new Handler(Looper.getMainLooper(), new j());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2545h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f2546i = new k();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f2547j = new l();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    c.b f2557t = new o();

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final s f2558k = new s(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void l(BaseTransientBottomBar baseTransientBottomBar) {
            this.f2558k.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean a(View view) {
            return this.f2558k.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f2558k.b(coordinatorLayout, view, motionEvent);
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected static class SnackbarBaseLayout extends FrameLayout {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final View.OnTouchListener f2559h = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u f2560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private t f2561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f2562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f2563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f2564e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ColorStateList f2565f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private PorterDuff.Mode f2566g;

        static class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected SnackbarBaseLayout(Context context) {
            this(context, null);
        }

        private Drawable a() {
            float dimension = getResources().getDimension(R$dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(l2.a.i(this, R$attr.colorSurface, R$attr.colorOnSurface, getBackgroundOverlayColorAlpha()));
            if (this.f2565f == null) {
                return DrawableCompat.wrap(gradientDrawable);
            }
            Drawable drawableWrap = DrawableCompat.wrap(gradientDrawable);
            DrawableCompat.setTintList(drawableWrap, this.f2565f);
            return drawableWrap;
        }

        float getActionTextColorAlpha() {
            return this.f2564e;
        }

        int getAnimationMode() {
            return this.f2562c;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f2563d;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            t tVar = this.f2561b;
            if (tVar != null) {
                tVar.onViewAttachedToWindow(this);
            }
            ViewCompat.requestApplyInsets(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            t tVar = this.f2561b;
            if (tVar != null) {
                tVar.onViewDetachedFromWindow(this);
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
            super.onLayout(z7, i7, i8, i9, i10);
            u uVar = this.f2560a;
            if (uVar != null) {
                uVar.a(this, i7, i8, i9, i10);
            }
        }

        void setAnimationMode(int i7) {
            this.f2562c = i7;
        }

        @Override // android.view.View
        public void setBackground(@Nullable Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@Nullable Drawable drawable) {
            if (drawable != null && this.f2565f != null) {
                drawable = DrawableCompat.wrap(drawable.mutate());
                DrawableCompat.setTintList(drawable, this.f2565f);
                DrawableCompat.setTintMode(drawable, this.f2566g);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            this.f2565f = colorStateList;
            if (getBackground() != null) {
                Drawable drawableWrap = DrawableCompat.wrap(getBackground().mutate());
                DrawableCompat.setTintList(drawableWrap, colorStateList);
                DrawableCompat.setTintMode(drawableWrap, this.f2566g);
                if (drawableWrap != getBackground()) {
                    super.setBackgroundDrawable(drawableWrap);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            this.f2566g = mode;
            if (getBackground() != null) {
                Drawable drawableWrap = DrawableCompat.wrap(getBackground().mutate());
                DrawableCompat.setTintMode(drawableWrap, mode);
                if (drawableWrap != getBackground()) {
                    super.setBackgroundDrawable(drawableWrap);
                }
            }
        }

        void setOnAttachStateChangeListener(t tVar) {
            this.f2561b = tVar;
        }

        @Override // android.view.View
        public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f2559h);
            super.setOnClickListener(onClickListener);
        }

        void setOnLayoutChangeListener(u uVar) {
            this.f2560a = uVar;
        }

        protected SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(w2.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.SnackbarLayout);
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SnackbarLayout_elevation)) {
                ViewCompat.setElevation(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(r1, 0));
            }
            this.f2562c = typedArrayObtainStyledAttributes.getInt(R$styleable.SnackbarLayout_animationMode, 0);
            this.f2563d = typedArrayObtainStyledAttributes.getFloat(R$styleable.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(s2.c.a(context2, typedArrayObtainStyledAttributes, R$styleable.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(com.google.android.material.internal.q.i(typedArrayObtainStyledAttributes.getInt(R$styleable.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f2564e = typedArrayObtainStyledAttributes.getFloat(R$styleable.SnackbarLayout_actionTextColorAlpha, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f2559h);
            setFocusable(true);
            if (getBackground() == null) {
                ViewCompat.setBackground(this, a());
            }
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f2540c;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.f2540c.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f2540c.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.T();
            } else {
                BaseTransientBottomBar.this.V();
            }
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.L();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2569a;

        c(int i7) {
            this.f2569a = i7;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.K(this.f2569a);
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f2540c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f2540c.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f2540c.setScaleY(fFloatValue);
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.L();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f2541d.a(70, SubsamplingScaleImageView.ORIENTATION_180);
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2575b;

        g(int i7) {
            this.f2575b = i7;
            this.f2574a = i7;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f2535v) {
                ViewCompat.offsetTopAndBottom(BaseTransientBottomBar.this.f2540c, iIntValue - this.f2574a);
            } else {
                BaseTransientBottomBar.this.f2540c.setTranslationY(iIntValue);
            }
            this.f2574a = iIntValue;
        }
    }

    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2577a;

        h(int i7) {
            this.f2577a = i7;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.K(this.f2577a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f2541d.b(0, SubsamplingScaleImageView.ORIENTATION_180);
        }
    }

    class i implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2579a = 0;

        i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f2535v) {
                ViewCompat.offsetTopAndBottom(BaseTransientBottomBar.this.f2540c, iIntValue - this.f2579a);
            } else {
                BaseTransientBottomBar.this.f2540c.setTranslationY(iIntValue);
            }
            this.f2579a = iIntValue;
        }
    }

    static class j implements Handler.Callback {
        j() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                ((BaseTransientBottomBar) message.obj).R();
                return true;
            }
            if (i7 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).H(message.arg1);
            return true;
        }
    }

    class k implements ViewTreeObserver.OnGlobalLayoutListener {
        k() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (BaseTransientBottomBar.this.f2545h) {
                BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
                baseTransientBottomBar.f2553p = baseTransientBottomBar.u();
                BaseTransientBottomBar.this.X();
            }
        }
    }

    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iC;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f2540c == null || baseTransientBottomBar.f2539b == null || (iC = (BaseTransientBottomBar.this.C() - BaseTransientBottomBar.this.F()) + ((int) BaseTransientBottomBar.this.f2540c.getTranslationY())) >= BaseTransientBottomBar.this.f2552o) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f2540c.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f2537x, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f2552o - iC;
            BaseTransientBottomBar.this.f2540c.requestLayout();
        }
    }

    class m implements OnApplyWindowInsetsListener {
        m() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            BaseTransientBottomBar.this.f2549l = windowInsetsCompat.getSystemWindowInsetBottom();
            BaseTransientBottomBar.this.f2550m = windowInsetsCompat.getSystemWindowInsetLeft();
            BaseTransientBottomBar.this.f2551n = windowInsetsCompat.getSystemWindowInsetRight();
            BaseTransientBottomBar.this.X();
            return windowInsetsCompat;
        }
    }

    class n extends AccessibilityDelegateCompat {
        n() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.addAction(1048576);
            accessibilityNodeInfoCompat.setDismissable(true);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
            if (i7 != 1048576) {
                return super.performAccessibilityAction(view, i7, bundle);
            }
            BaseTransientBottomBar.this.v();
            return true;
        }
    }

    class o implements c.b {
        o() {
        }

        @Override // com.google.android.material.snackbar.c.b
        public void a(int i7) {
            Handler handler = BaseTransientBottomBar.f2534u;
            handler.sendMessage(handler.obtainMessage(1, i7, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.c.b
        public void show() {
            Handler handler = BaseTransientBottomBar.f2534u;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    class p implements t {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BaseTransientBottomBar.this.K(3);
            }
        }

        p() {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.t
        public void onViewAttachedToWindow(View view) {
            WindowInsets rootWindowInsets;
            if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = BaseTransientBottomBar.this.f2540c.getRootWindowInsets()) == null) {
                return;
            }
            BaseTransientBottomBar.this.f2552o = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            BaseTransientBottomBar.this.X();
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.t
        public void onViewDetachedFromWindow(View view) {
            if (BaseTransientBottomBar.this.I()) {
                BaseTransientBottomBar.f2534u.post(new a());
            }
        }
    }

    class q implements u {
        q() {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.u
        public void a(View view, int i7, int i8, int i9, int i10) {
            BaseTransientBottomBar.this.f2540c.setOnLayoutChangeListener(null);
            BaseTransientBottomBar.this.S();
        }
    }

    class r implements SwipeDismissBehavior.c {
        r() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.w(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i7) {
            if (i7 == 0) {
                com.google.android.material.snackbar.c.c().k(BaseTransientBottomBar.this.f2557t);
            } else if (i7 == 1 || i7 == 2) {
                com.google.android.material.snackbar.c.c().j(BaseTransientBottomBar.this.f2557t);
            }
        }
    }

    public static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c.b f2590a;

        public s(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.h(0.1f);
            swipeDismissBehavior.f(0.6f);
            swipeDismissBehavior.i(0);
        }

        public boolean a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.c.c().j(this.f2590a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.c.c().k(this.f2590a);
            }
        }

        public void c(BaseTransientBottomBar baseTransientBottomBar) {
            this.f2590a = baseTransientBottomBar.f2557t;
        }
    }

    protected interface t {
        void onViewAttachedToWindow(View view);

        void onViewDetachedFromWindow(View view);
    }

    protected interface u {
        void a(View view, int i7, int i8, int i9, int i10);
    }

    protected BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f2538a = viewGroup;
        this.f2541d = aVar;
        this.f2539b = context;
        com.google.android.material.internal.m.a(context);
        SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(D(), viewGroup, false);
        this.f2540c = snackbarBaseLayout;
        if (view instanceof SnackbarContentLayout) {
            ((SnackbarContentLayout) view).c(snackbarBaseLayout.getActionTextColorAlpha());
        }
        snackbarBaseLayout.addView(view);
        ViewGroup.LayoutParams layoutParams = snackbarBaseLayout.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.f2548k = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        ViewCompat.setAccessibilityLiveRegion(snackbarBaseLayout, 1);
        ViewCompat.setImportantForAccessibility(snackbarBaseLayout, 1);
        ViewCompat.setFitsSystemWindows(snackbarBaseLayout, true);
        ViewCompat.setOnApplyWindowInsetsListener(snackbarBaseLayout, new m());
        ViewCompat.setAccessibilityDelegate(snackbarBaseLayout, new n());
        this.f2556s = (AccessibilityManager) context.getSystemService("accessibility");
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(j2.a.f8603d);
        valueAnimatorOfFloat.addUpdateListener(new e());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C() {
        WindowManager windowManager = (WindowManager) this.f2539b.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    private int E() {
        int height = this.f2540c.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f2540c.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F() {
        int[] iArr = new int[2];
        this.f2540c.getLocationOnScreen(iArr);
        return iArr[1] + this.f2540c.getHeight();
    }

    private boolean J() {
        ViewGroup.LayoutParams layoutParams = this.f2540c.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.LayoutParams) && (((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof SwipeDismissBehavior);
    }

    private void N(CoordinatorLayout.LayoutParams layoutParams) {
        SwipeDismissBehavior swipeDismissBehaviorA = this.f2555r;
        if (swipeDismissBehaviorA == null) {
            swipeDismissBehaviorA = A();
        }
        if (swipeDismissBehaviorA instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorA).l(this);
        }
        swipeDismissBehaviorA.g(new r());
        layoutParams.setBehavior(swipeDismissBehaviorA);
        if (this.f2544g == null) {
            layoutParams.insetEdge = 80;
        }
    }

    private boolean P() {
        return this.f2552o > 0 && !this.f2543f && J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (O()) {
            s();
            return;
        }
        if (this.f2540c.getParent() != null) {
            this.f2540c.setVisibility(0);
        }
        L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        ValueAnimator valueAnimatorX = x(0.0f, 1.0f);
        ValueAnimator valueAnimatorB = B(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorX, valueAnimatorB);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new b());
        animatorSet.start();
    }

    private void U(int i7) {
        ValueAnimator valueAnimatorX = x(1.0f, 0.0f);
        valueAnimatorX.setDuration(75L);
        valueAnimatorX.addListener(new c(i7));
        valueAnimatorX.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        int iE = E();
        if (f2535v) {
            ViewCompat.offsetTopAndBottom(this.f2540c, iE);
        } else {
            this.f2540c.setTranslationY(iE);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iE, 0);
        valueAnimator.setInterpolator(j2.a.f8601b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new f());
        valueAnimator.addUpdateListener(new g(iE));
        valueAnimator.start();
    }

    private void W(int i7) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, E());
        valueAnimator.setInterpolator(j2.a.f8601b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new h(i7));
        valueAnimator.addUpdateListener(new i());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        Rect rect;
        ViewGroup.LayoutParams layoutParams = this.f2540c.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.f2548k) == null) {
            Log.w(f2537x, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + (this.f2544g != null ? this.f2553p : this.f2549l);
        marginLayoutParams.leftMargin = rect.left + this.f2550m;
        marginLayoutParams.rightMargin = rect.right + this.f2551n;
        this.f2540c.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || !P()) {
            return;
        }
        this.f2540c.removeCallbacks(this.f2547j);
        this.f2540c.post(this.f2547j);
    }

    private void t(int i7) {
        if (this.f2540c.getAnimationMode() == 1) {
            U(i7);
        } else {
            W(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int u() {
        View view = this.f2544g;
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i7 = iArr[1];
        int[] iArr2 = new int[2];
        this.f2538a.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f2538a.getHeight()) - i7;
    }

    private ValueAnimator x(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(j2.a.f8600a);
        valueAnimatorOfFloat.addUpdateListener(new d());
        return valueAnimatorOfFloat;
    }

    protected SwipeDismissBehavior A() {
        return new Behavior();
    }

    protected int D() {
        return G() ? R$layout.mtrl_layout_snackbar : R$layout.design_layout_snackbar;
    }

    protected boolean G() {
        TypedArray typedArrayObtainStyledAttributes = this.f2539b.obtainStyledAttributes(f2536w);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    final void H(int i7) {
        if (O() && this.f2540c.getVisibility() == 0) {
            t(i7);
        } else {
            K(i7);
        }
    }

    public boolean I() {
        return com.google.android.material.snackbar.c.c().e(this.f2557t);
    }

    void K(int i7) {
        int size;
        com.google.android.material.snackbar.c.c().h(this.f2557t);
        if (this.f2554q != null && r2.size() - 1 >= 0) {
            h.c.a(this.f2554q.get(size));
            throw null;
        }
        ViewParent parent = this.f2540c.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f2540c);
        }
    }

    void L() {
        int size;
        com.google.android.material.snackbar.c.c().i(this.f2557t);
        if (this.f2554q == null || r0.size() - 1 < 0) {
            return;
        }
        h.c.a(this.f2554q.get(size));
        throw null;
    }

    public BaseTransientBottomBar M(int i7) {
        this.f2542e = i7;
        return this;
    }

    boolean O() {
        AccessibilityManager accessibilityManager = this.f2556s;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public void Q() {
        com.google.android.material.snackbar.c.c().m(z(), this.f2557t);
    }

    final void R() {
        this.f2540c.setOnAttachStateChangeListener(new p());
        if (this.f2540c.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f2540c.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                N((CoordinatorLayout.LayoutParams) layoutParams);
            }
            this.f2553p = u();
            X();
            this.f2540c.setVisibility(4);
            this.f2538a.addView(this.f2540c);
        }
        if (ViewCompat.isLaidOut(this.f2540c)) {
            S();
        } else {
            this.f2540c.setOnLayoutChangeListener(new q());
        }
    }

    void s() {
        this.f2540c.post(new a());
    }

    public void v() {
        w(3);
    }

    protected void w(int i7) {
        com.google.android.material.snackbar.c.c().b(this.f2557t, i7);
    }

    public Context y() {
        return this.f2539b;
    }

    public int z() {
        return this.f2542e;
    }
}
