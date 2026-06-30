package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pools;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.DecorView
public class TabLayout extends HorizontalScrollView {
    private static final int Q = R$style.Widget_Design_TabLayout;
    private static final Pools.Pool R = new Pools.SynchronizedPool(16);
    boolean A;
    boolean B;
    int C;
    boolean D;
    private com.google.android.material.tabs.b E;
    private c F;
    private final ArrayList G;
    private c H;
    private ValueAnimator I;
    ViewPager J;
    private PagerAdapter K;
    private DataSetObserver L;
    private h M;
    private b N;
    private boolean O;
    private final Pools.Pool P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f2618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f2619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final f f2620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f2621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f2624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f2625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ColorStateList f2626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ColorStateList f2627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ColorStateList f2628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Drawable f2629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2630m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    PorterDuff.Mode f2631n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f2632o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f2633p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f2634q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f2635r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f2636s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f2637t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f2638u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2639v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f2640w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f2641x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f2642y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f2643z;

    public final class TabView extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g f2644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f2645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f2646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View f2647d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private BadgeDrawable f2648e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f2649f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private TextView f2650g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ImageView f2651h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Drawable f2652i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f2653j;

        class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f2655a;

            a(View view) {
                this.f2655a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
                if (this.f2655a.getVisibility() == 0) {
                    TabView.this.s(this.f2655a);
                }
            }
        }

        public TabView(Context context) {
            super(context);
            this.f2653j = 2;
            u(context);
            ViewCompat.setPaddingRelative(this, TabLayout.this.f2621d, TabLayout.this.f2622e, TabLayout.this.f2623f, TabLayout.this.f2624g);
            setGravity(17);
            setOrientation(!TabLayout.this.A ? 1 : 0);
            setClickable(true);
            ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), PointerIconCompat.TYPE_HAND));
        }

        private void f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new a(view));
        }

        private float g(Layout layout, int i7, float f7) {
            return layout.getLineWidth(i7) * (f7 / layout.getPaint().getTextSize());
        }

        @Nullable
        private BadgeDrawable getBadge() {
            return this.f2648e;
        }

        @NonNull
        private BadgeDrawable getOrCreateBadge() {
            if (this.f2648e == null) {
                this.f2648e = BadgeDrawable.c(getContext());
            }
            r();
            BadgeDrawable badgeDrawable = this.f2648e;
            if (badgeDrawable != null) {
                return badgeDrawable;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        private void h(boolean z7) {
            setClipChildren(z7);
            setClipToPadding(z7);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z7);
                viewGroup.setClipToPadding(z7);
            }
        }

        private FrameLayout i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Canvas canvas) {
            Drawable drawable = this.f2652i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f2652i.draw(canvas);
            }
        }

        private FrameLayout k(View view) {
            if ((view == this.f2646c || view == this.f2645b) && com.google.android.material.badge.a.f1536a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean l() {
            return this.f2648e != null;
        }

        private void m() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.a.f1536a) {
                FrameLayout frameLayoutI = i();
                addView(frameLayoutI, 0);
                viewGroup = frameLayoutI;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_icon, viewGroup, false);
            this.f2646c = imageView;
            viewGroup.addView(imageView, 0);
        }

        private void n() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.a.f1536a) {
                FrameLayout frameLayoutI = i();
                addView(frameLayoutI);
                viewGroup = frameLayoutI;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_text, viewGroup, false);
            this.f2645b = textView;
            viewGroup.addView(textView);
        }

        private void p(View view) {
            if (l() && view != null) {
                h(false);
                com.google.android.material.badge.a.a(this.f2648e, view, k(view));
                this.f2647d = view;
            }
        }

        private void q() {
            if (l()) {
                h(true);
                View view = this.f2647d;
                if (view != null) {
                    com.google.android.material.badge.a.d(this.f2648e, view);
                    this.f2647d = null;
                }
            }
        }

        private void r() {
            g gVar;
            g gVar2;
            if (l()) {
                if (this.f2649f != null) {
                    q();
                    return;
                }
                if (this.f2646c != null && (gVar2 = this.f2644a) != null && gVar2.f() != null) {
                    View view = this.f2647d;
                    ImageView imageView = this.f2646c;
                    if (view == imageView) {
                        s(imageView);
                        return;
                    } else {
                        q();
                        p(this.f2646c);
                        return;
                    }
                }
                if (this.f2645b == null || (gVar = this.f2644a) == null || gVar.h() != 1) {
                    q();
                    return;
                }
                View view2 = this.f2647d;
                TextView textView = this.f2645b;
                if (view2 == textView) {
                    s(textView);
                } else {
                    q();
                    p(this.f2645b);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            if (l() && view == this.f2647d) {
                com.google.android.material.badge.a.e(this.f2648e, view, k(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(Context context) {
            int i7 = TabLayout.this.f2634q;
            if (i7 != 0) {
                Drawable drawable = AppCompatResources.getDrawable(context, i7);
                this.f2652i = drawable;
                if (drawable != null && drawable.isStateful()) {
                    this.f2652i.setState(getDrawableState());
                }
            } else {
                this.f2652i = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (TabLayout.this.f2628k != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListA = t2.b.a(TabLayout.this.f2628k);
                boolean z7 = TabLayout.this.D;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z7) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable3, z7 ? null : gradientDrawable2);
            }
            ViewCompat.setBackground(this, rippleDrawable);
            TabLayout.this.invalidate();
        }

        private void w(TextView textView, ImageView imageView) {
            g gVar = this.f2644a;
            Drawable drawableMutate = (gVar == null || gVar.f() == null) ? null : DrawableCompat.wrap(this.f2644a.f()).mutate();
            g gVar2 = this.f2644a;
            CharSequence charSequenceI = gVar2 != null ? gVar2.i() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z7 = !TextUtils.isEmpty(charSequenceI);
            if (textView != null) {
                if (z7) {
                    textView.setText(charSequenceI);
                    if (this.f2644a.f2677g == 1) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iC = (z7 && imageView.getVisibility() == 0) ? (int) q.c(getContext(), 8) : 0;
                if (TabLayout.this.A) {
                    if (iC != MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) {
                        MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, iC);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iC != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iC;
                    MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.f2644a;
            CharSequence charSequence = gVar3 != null ? gVar3.f2674d : null;
            if (!z7) {
                charSequenceI = charSequence;
            }
            TooltipCompat.setTooltipText(this, charSequenceI);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f2652i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f2652i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        int getContentHeight() {
            View[] viewArr = {this.f2645b, this.f2646c, this.f2649f};
            int iMax = 0;
            int iMin = 0;
            boolean z7 = false;
            for (int i7 = 0; i7 < 3; i7++) {
                View view = viewArr[i7];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z7 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z7 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z7 = true;
                }
            }
            return iMax - iMin;
        }

        int getContentWidth() {
            View[] viewArr = {this.f2645b, this.f2646c, this.f2649f};
            int iMax = 0;
            int iMin = 0;
            boolean z7 = false;
            for (int i7 = 0; i7 < 3; i7++) {
                View view = viewArr[i7];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z7 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z7 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z7 = true;
                }
            }
            return iMax - iMin;
        }

        @Nullable
        public g getTab() {
            return this.f2644a;
        }

        void o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            BadgeDrawable badgeDrawable = this.f2648e;
            if (badgeDrawable != null && badgeDrawable.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f2648e.h()));
            }
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
            accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.f2644a.g(), 1, false, isSelected()));
            if (isSelected()) {
                accessibilityNodeInfoCompatWrap.setClickable(false);
                accessibilityNodeInfoCompatWrap.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            }
            accessibilityNodeInfoCompatWrap.setRoleDescription(getResources().getString(R$string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i7, int i8) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i7);
            int mode = View.MeasureSpec.getMode(i7);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i7 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f2635r, Integer.MIN_VALUE);
            }
            super.onMeasure(i7, i8);
            if (this.f2645b != null) {
                float f7 = TabLayout.this.f2632o;
                int i9 = this.f2653j;
                ImageView imageView = this.f2646c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f2645b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f7 = TabLayout.this.f2633p;
                    }
                } else {
                    i9 = 1;
                }
                float textSize = this.f2645b.getTextSize();
                int lineCount = this.f2645b.getLineCount();
                int maxLines = TextViewCompat.getMaxLines(this.f2645b);
                if (f7 != textSize || (maxLines >= 0 && i9 != maxLines)) {
                    if (TabLayout.this.f2643z != 1 || f7 <= textSize || lineCount != 1 || ((layout = this.f2645b.getLayout()) != null && g(layout, 0, f7) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.f2645b.setTextSize(0, f7);
                        this.f2645b.setMaxLines(i9);
                        super.onMeasure(i7, i8);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f2644a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f2644a.l();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z7) {
            isSelected();
            super.setSelected(z7);
            TextView textView = this.f2645b;
            if (textView != null) {
                textView.setSelected(z7);
            }
            ImageView imageView = this.f2646c;
            if (imageView != null) {
                imageView.setSelected(z7);
            }
            View view = this.f2649f;
            if (view != null) {
                view.setSelected(z7);
            }
        }

        void setTab(@Nullable g gVar) {
            if (gVar != this.f2644a) {
                this.f2644a = gVar;
                t();
            }
        }

        final void t() {
            g gVar = this.f2644a;
            Drawable drawableMutate = null;
            View viewE = gVar != null ? gVar.e() : null;
            if (viewE != null) {
                ViewParent parent = viewE.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewE);
                    }
                    addView(viewE);
                }
                this.f2649f = viewE;
                TextView textView = this.f2645b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f2646c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f2646c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewE.findViewById(R.id.text1);
                this.f2650g = textView2;
                if (textView2 != null) {
                    this.f2653j = TextViewCompat.getMaxLines(textView2);
                }
                this.f2651h = (ImageView) viewE.findViewById(R.id.icon);
            } else {
                View view = this.f2649f;
                if (view != null) {
                    removeView(view);
                    this.f2649f = null;
                }
                this.f2650g = null;
                this.f2651h = null;
            }
            if (this.f2649f == null) {
                if (this.f2646c == null) {
                    m();
                }
                if (gVar != null && gVar.f() != null) {
                    drawableMutate = DrawableCompat.wrap(gVar.f()).mutate();
                }
                if (drawableMutate != null) {
                    DrawableCompat.setTintList(drawableMutate, TabLayout.this.f2627j);
                    PorterDuff.Mode mode = TabLayout.this.f2631n;
                    if (mode != null) {
                        DrawableCompat.setTintMode(drawableMutate, mode);
                    }
                }
                if (this.f2645b == null) {
                    n();
                    this.f2653j = TextViewCompat.getMaxLines(this.f2645b);
                }
                TextViewCompat.setTextAppearance(this.f2645b, TabLayout.this.f2625h);
                ColorStateList colorStateList = TabLayout.this.f2626i;
                if (colorStateList != null) {
                    this.f2645b.setTextColor(colorStateList);
                }
                w(this.f2645b, this.f2646c);
                r();
                f(this.f2646c);
                f(this.f2645b);
            } else {
                TextView textView3 = this.f2650g;
                if (textView3 != null || this.f2651h != null) {
                    w(textView3, this.f2651h);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f2674d)) {
                setContentDescription(gVar.f2674d);
            }
            setSelected(gVar != null && gVar.j());
        }

        final void v() {
            setOrientation(!TabLayout.this.A ? 1 : 0);
            TextView textView = this.f2650g;
            if (textView == null && this.f2651h == null) {
                w(this.f2645b, this.f2646c);
            } else {
                w(textView, this.f2651h);
            }
        }
    }

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    private class b implements ViewPager.OnAdapterChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2658a;

        b() {
        }

        void a(boolean z7) {
            this.f2658a = z7;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.J == viewPager) {
                tabLayout.H(pagerAdapter2, this.f2658a);
            }
        }
    }

    public interface c {
        void a(g gVar);

        void b(g gVar);

        void c(g gVar);
    }

    public interface d extends c {
    }

    private class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.A();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.A();
        }
    }

    class f extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator f2661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f2663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f2664d;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f2666a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f2667b;

            a(View view, View view2) {
                this.f2666a = view;
                this.f2667b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.this.g(this.f2666a, this.f2667b, valueAnimator.getAnimatedFraction());
            }
        }

        class b extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f2669a;

            b(int i7) {
                this.f2669a = i7;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                f.this.f2662b = this.f2669a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                f.this.f2662b = this.f2669a;
            }
        }

        f(Context context) {
            super(context);
            this.f2662b = -1;
            this.f2664d = -1;
            setWillNotDraw(false);
        }

        private void d() {
            View childAt = getChildAt(this.f2662b);
            com.google.android.material.tabs.b bVar = TabLayout.this.E;
            TabLayout tabLayout = TabLayout.this;
            bVar.d(tabLayout, childAt, tabLayout.f2629l);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(View view, View view2, float f7) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.f2629l;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f2629l.getBounds().bottom);
            } else {
                com.google.android.material.tabs.b bVar = TabLayout.this.E;
                TabLayout tabLayout = TabLayout.this;
                bVar.c(tabLayout, view, view2, f7, tabLayout.f2629l);
            }
            ViewCompat.postInvalidateOnAnimation(this);
        }

        private void h(boolean z7, int i7, int i8) {
            View childAt = getChildAt(this.f2662b);
            View childAt2 = getChildAt(i7);
            if (childAt2 == null) {
                d();
                return;
            }
            a aVar = new a(childAt, childAt2);
            if (!z7) {
                this.f2661a.removeAllUpdateListeners();
                this.f2661a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f2661a = valueAnimator;
            valueAnimator.setInterpolator(j2.a.f8601b);
            valueAnimator.setDuration(i8);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.addListener(new b(i7));
            valueAnimator.start();
        }

        void b(int i7, int i8) {
            ValueAnimator valueAnimator = this.f2661a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f2661a.cancel();
            }
            h(true, i7, i8);
        }

        boolean c() {
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                if (getChildAt(i7).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.f2629l.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.f2629l.getIntrinsicHeight();
            }
            int i7 = TabLayout.this.f2642y;
            if (i7 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i7 != 1) {
                height = 0;
                if (i7 != 2) {
                    iHeight = i7 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.f2629l.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f2629l.getBounds();
                TabLayout.this.f2629l.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout tabLayout = TabLayout.this;
                Drawable drawableWrap = tabLayout.f2629l;
                if (tabLayout.f2630m != 0) {
                    drawableWrap = DrawableCompat.wrap(drawableWrap);
                    DrawableCompat.setTint(drawableWrap, TabLayout.this.f2630m);
                }
                drawableWrap.draw(canvas);
            }
            super.draw(canvas);
        }

        void e(int i7, float f7) {
            ValueAnimator valueAnimator = this.f2661a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f2661a.cancel();
            }
            this.f2662b = i7;
            this.f2663c = f7;
            g(getChildAt(i7), getChildAt(this.f2662b + 1), this.f2663c);
        }

        void f(int i7) {
            Rect bounds = TabLayout.this.f2629l.getBounds();
            TabLayout.this.f2629l.setBounds(bounds.left, 0, bounds.right, i7);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
            super.onLayout(z7, i7, i8, i9, i10);
            ValueAnimator valueAnimator = this.f2661a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                d();
            } else {
                h(false, this.f2662b, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i7, int i8) {
            super.onMeasure(i7, i8);
            if (View.MeasureSpec.getMode(i7) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z7 = true;
            if (tabLayout.f2640w == 1 || tabLayout.f2643z == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = getChildAt(i9);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) q.c(getContext(), 16)) * 2)) {
                    boolean z8 = false;
                    for (int i10 = 0; i10 < childCount; i10++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i10).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z8 = true;
                        }
                    }
                    z7 = z8;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f2640w = 0;
                    tabLayout2.O(false);
                }
                if (z7) {
                    super.onMeasure(i7, i8);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i7) {
            super.onRtlPropertiesChanged(i7);
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f2671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Drawable f2672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f2673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f2674d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f2676f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public TabLayout f2678h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public TabView f2679i;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2675e = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f2677g = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f2680j = -1;

        public View e() {
            return this.f2676f;
        }

        public Drawable f() {
            return this.f2672b;
        }

        public int g() {
            return this.f2675e;
        }

        public int h() {
            return this.f2677g;
        }

        public CharSequence i() {
            return this.f2673c;
        }

        public boolean j() {
            TabLayout tabLayout = this.f2678h;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f2675e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void k() {
            this.f2678h = null;
            this.f2679i = null;
            this.f2671a = null;
            this.f2672b = null;
            this.f2680j = -1;
            this.f2673c = null;
            this.f2674d = null;
            this.f2675e = -1;
            this.f2676f = null;
        }

        public void l() {
            TabLayout tabLayout = this.f2678h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.F(this);
        }

        public g m(CharSequence charSequence) {
            this.f2674d = charSequence;
            s();
            return this;
        }

        public g n(int i7) {
            return o(LayoutInflater.from(this.f2679i.getContext()).inflate(i7, (ViewGroup) this.f2679i, false));
        }

        public g o(View view) {
            this.f2676f = view;
            s();
            return this;
        }

        public g p(Drawable drawable) {
            this.f2672b = drawable;
            TabLayout tabLayout = this.f2678h;
            if (tabLayout.f2640w == 1 || tabLayout.f2643z == 2) {
                tabLayout.O(true);
            }
            s();
            if (com.google.android.material.badge.a.f1536a && this.f2679i.l() && this.f2679i.f2648e.isVisible()) {
                this.f2679i.invalidate();
            }
            return this;
        }

        void q(int i7) {
            this.f2675e = i7;
        }

        public g r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f2674d) && !TextUtils.isEmpty(charSequence)) {
                this.f2679i.setContentDescription(charSequence);
            }
            this.f2673c = charSequence;
            s();
            return this;
        }

        void s() {
            TabView tabView = this.f2679i;
            if (tabView != null) {
                tabView.t();
            }
        }
    }

    public static class h implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f2681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f2683c;

        public h(TabLayout tabLayout) {
            this.f2681a = new WeakReference(tabLayout);
        }

        void a() {
            this.f2683c = 0;
            this.f2682b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i7) {
            this.f2682b = this.f2683c;
            this.f2683c = i7;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i7, float f7, int i8) {
            TabLayout tabLayout = (TabLayout) this.f2681a.get();
            if (tabLayout != null) {
                int i9 = this.f2683c;
                tabLayout.J(i7, f7, i9 != 2 || this.f2682b == 1, (i9 == 2 && this.f2682b == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i7) {
            TabLayout tabLayout = (TabLayout) this.f2681a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i7 || i7 >= tabLayout.getTabCount()) {
                return;
            }
            int i8 = this.f2683c;
            tabLayout.G(tabLayout.x(i7), i8 == 0 || (i8 == 2 && this.f2682b == 0));
        }
    }

    public static class i implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewPager f2684a;

        public i(ViewPager viewPager) {
            this.f2684a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(g gVar) {
            this.f2684a.setCurrentItem(gVar.g());
        }
    }

    public TabLayout(@NonNull Context context) {
        this(context, null);
    }

    private void E(int i7) {
        TabView tabView = (TabView) this.f2620c.getChildAt(i7);
        this.f2620c.removeViewAt(i7);
        if (tabView != null) {
            tabView.o();
            this.P.release(tabView);
        }
        requestLayout();
    }

    private void L(ViewPager viewPager, boolean z7, boolean z8) {
        ViewPager viewPager2 = this.J;
        if (viewPager2 != null) {
            h hVar = this.M;
            if (hVar != null) {
                viewPager2.removeOnPageChangeListener(hVar);
            }
            b bVar = this.N;
            if (bVar != null) {
                this.J.removeOnAdapterChangeListener(bVar);
            }
        }
        c cVar = this.H;
        if (cVar != null) {
            D(cVar);
            this.H = null;
        }
        if (viewPager != null) {
            this.J = viewPager;
            if (this.M == null) {
                this.M = new h(this);
            }
            this.M.a();
            viewPager.addOnPageChangeListener(this.M);
            i iVar = new i(viewPager);
            this.H = iVar;
            c(iVar);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                H(adapter, z7);
            }
            if (this.N == null) {
                this.N = new b();
            }
            this.N.a(z7);
            viewPager.addOnAdapterChangeListener(this.N);
            I(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.J = null;
            H(null, false);
        }
        this.O = z8;
    }

    private void M() {
        int size = this.f2618a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((g) this.f2618a.get(i7)).s();
        }
    }

    private void N(LinearLayout.LayoutParams layoutParams) {
        if (this.f2643z == 1 && this.f2640w == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    @Dimension(unit = 0)
    private int getDefaultHeight() {
        int size = this.f2618a.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                break;
            }
            g gVar = (g) this.f2618a.get(i7);
            if (gVar == null || gVar.f() == null || TextUtils.isEmpty(gVar.i())) {
                i7++;
            } else if (!this.A) {
                return 72;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i7 = this.f2636s;
        if (i7 != -1) {
            return i7;
        }
        int i8 = this.f2643z;
        if (i8 == 0 || i8 == 2) {
            return this.f2638u;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f2620c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void h(TabItem tabItem) {
        g gVarZ = z();
        CharSequence charSequence = tabItem.f2615a;
        if (charSequence != null) {
            gVarZ.r(charSequence);
        }
        Drawable drawable = tabItem.f2616b;
        if (drawable != null) {
            gVarZ.p(drawable);
        }
        int i7 = tabItem.f2617c;
        if (i7 != 0) {
            gVarZ.n(i7);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            gVarZ.m(tabItem.getContentDescription());
        }
        e(gVarZ);
    }

    private void i(g gVar) {
        TabView tabView = gVar.f2679i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f2620c.addView(tabView, gVar.g(), q());
    }

    private void j(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        h((TabItem) view);
    }

    private void k(int i7) {
        if (i7 == -1) {
            return;
        }
        if (getWindowToken() == null || !ViewCompat.isLaidOut(this) || this.f2620c.c()) {
            I(i7, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iN = n(i7, 0.0f);
        if (scrollX != iN) {
            w();
            this.I.setIntValues(scrollX, iN);
            this.I.start();
        }
        this.f2620c.b(i7, this.f2641x);
    }

    private void l(int i7) {
        if (i7 == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i7 == 1) {
            this.f2620c.setGravity(1);
            return;
        } else if (i7 != 2) {
            return;
        }
        this.f2620c.setGravity(GravityCompat.START);
    }

    private void m() {
        int i7 = this.f2643z;
        ViewCompat.setPaddingRelative(this.f2620c, (i7 == 0 || i7 == 2) ? Math.max(0, this.f2639v - this.f2621d) : 0, 0, 0, 0);
        int i8 = this.f2643z;
        if (i8 == 0) {
            l(this.f2640w);
        } else if (i8 == 1 || i8 == 2) {
            if (this.f2640w == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f2620c.setGravity(1);
        }
        O(true);
    }

    private int n(int i7, float f7) {
        int i8 = this.f2643z;
        if (i8 != 0 && i8 != 2) {
            return 0;
        }
        View childAt = this.f2620c.getChildAt(i7);
        int i9 = i7 + 1;
        View childAt2 = i9 < this.f2620c.getChildCount() ? this.f2620c.getChildAt(i9) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i10 = (int) ((width + width2) * 0.5f * f7);
        return ViewCompat.getLayoutDirection(this) == 0 ? left + i10 : left - i10;
    }

    private void o(g gVar, int i7) {
        gVar.q(i7);
        this.f2618a.add(i7, gVar);
        int size = this.f2618a.size();
        while (true) {
            i7++;
            if (i7 >= size) {
                return;
            } else {
                ((g) this.f2618a.get(i7)).q(i7);
            }
        }
    }

    private static ColorStateList p(int i7, int i8) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i8, i7});
    }

    private LinearLayout.LayoutParams q() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        N(layoutParams);
        return layoutParams;
    }

    private TabView s(g gVar) {
        Pools.Pool pool = this.P;
        TabView tabView = pool != null ? (TabView) pool.acquire() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(gVar);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(gVar.f2674d)) {
            tabView.setContentDescription(gVar.f2673c);
        } else {
            tabView.setContentDescription(gVar.f2674d);
        }
        return tabView;
    }

    private void setSelectedTabView(int i7) {
        int childCount = this.f2620c.getChildCount();
        if (i7 < childCount) {
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.f2620c.getChildAt(i8);
                boolean z7 = true;
                childAt.setSelected(i8 == i7);
                if (i8 != i7) {
                    z7 = false;
                }
                childAt.setActivated(z7);
                i8++;
            }
        }
    }

    private void t(g gVar) {
        for (int size = this.G.size() - 1; size >= 0; size--) {
            ((c) this.G.get(size)).a(gVar);
        }
    }

    private void u(g gVar) {
        for (int size = this.G.size() - 1; size >= 0; size--) {
            ((c) this.G.get(size)).c(gVar);
        }
    }

    private void v(g gVar) {
        for (int size = this.G.size() - 1; size >= 0; size--) {
            ((c) this.G.get(size)).b(gVar);
        }
    }

    private void w() {
        if (this.I == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.I = valueAnimator;
            valueAnimator.setInterpolator(j2.a.f8601b);
            this.I.setDuration(this.f2641x);
            this.I.addUpdateListener(new a());
        }
    }

    void A() {
        int currentItem;
        C();
        PagerAdapter pagerAdapter = this.K;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i7 = 0; i7 < count; i7++) {
                g(z().r(this.K.getPageTitle(i7)), false);
            }
            ViewPager viewPager = this.J;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            F(x(currentItem));
        }
    }

    protected boolean B(g gVar) {
        return R.release(gVar);
    }

    public void C() {
        for (int childCount = this.f2620c.getChildCount() - 1; childCount >= 0; childCount--) {
            E(childCount);
        }
        Iterator it = this.f2618a.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            it.remove();
            gVar.k();
            B(gVar);
        }
        this.f2619b = null;
    }

    public void D(c cVar) {
        this.G.remove(cVar);
    }

    public void F(g gVar) {
        G(gVar, true);
    }

    public void G(g gVar, boolean z7) {
        g gVar2 = this.f2619b;
        if (gVar2 == gVar) {
            if (gVar2 != null) {
                t(gVar);
                k(gVar.g());
                return;
            }
            return;
        }
        int iG = gVar != null ? gVar.g() : -1;
        if (z7) {
            if ((gVar2 == null || gVar2.g() == -1) && iG != -1) {
                I(iG, 0.0f, true);
            } else {
                k(iG);
            }
            if (iG != -1) {
                setSelectedTabView(iG);
            }
        }
        this.f2619b = gVar;
        if (gVar2 != null) {
            v(gVar2);
        }
        if (gVar != null) {
            u(gVar);
        }
    }

    void H(PagerAdapter pagerAdapter, boolean z7) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.K;
        if (pagerAdapter2 != null && (dataSetObserver = this.L) != null) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.K = pagerAdapter;
        if (z7 && pagerAdapter != null) {
            if (this.L == null) {
                this.L = new e();
            }
            pagerAdapter.registerDataSetObserver(this.L);
        }
        A();
    }

    public void I(int i7, float f7, boolean z7) {
        J(i7, f7, z7, true);
    }

    public void J(int i7, float f7, boolean z7, boolean z8) {
        int iRound = Math.round(i7 + f7);
        if (iRound < 0 || iRound >= this.f2620c.getChildCount()) {
            return;
        }
        if (z8) {
            this.f2620c.e(i7, f7);
        }
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.I.cancel();
        }
        scrollTo(n(i7, f7), 0);
        if (z7) {
            setSelectedTabView(iRound);
        }
    }

    public void K(ViewPager viewPager, boolean z7) {
        L(viewPager, z7, false);
    }

    void O(boolean z7) {
        for (int i7 = 0; i7 < this.f2620c.getChildCount(); i7++) {
            View childAt = this.f2620c.getChildAt(i7);
            childAt.setMinimumWidth(getTabMinWidth());
            N((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z7) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        j(view);
    }

    public void c(c cVar) {
        if (this.G.contains(cVar)) {
            return;
        }
        this.G.add(cVar);
    }

    public void d(d dVar) {
        c(dVar);
    }

    public void e(g gVar) {
        g(gVar, this.f2618a.isEmpty());
    }

    public void f(g gVar, int i7, boolean z7) {
        if (gVar.f2678h != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        o(gVar, i7);
        i(gVar);
        if (z7) {
            gVar.l();
        }
    }

    public void g(g gVar, boolean z7) {
        f(gVar, this.f2618a.size(), z7);
    }

    public int getSelectedTabPosition() {
        g gVar = this.f2619b;
        if (gVar != null) {
            return gVar.g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f2618a.size();
    }

    public int getTabGravity() {
        return this.f2640w;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f2627j;
    }

    public int getTabIndicatorAnimationMode() {
        return this.C;
    }

    public int getTabIndicatorGravity() {
        return this.f2642y;
    }

    int getTabMaxWidth() {
        return this.f2635r;
    }

    public int getTabMode() {
        return this.f2643z;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f2628k;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f2629l;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f2626i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        v2.i.e(this);
        if (this.J == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                L((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.O) {
            setupWithViewPager(null);
            this.O = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i7 = 0; i7 < this.f2620c.getChildCount(); i7++) {
            View childAt = this.f2620c.getChildAt(i7);
            if (childAt instanceof TabView) {
                ((TabView) childAt).j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getTabCount(), false, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = com.google.android.material.internal.q.c(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f2637t
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.q.c(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f2635r = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto La9
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.f2643z
            if (r0 == 0) goto L81
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L81
            goto La9
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto La9
            goto L8b
        L81:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto La9
        L8b:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r0, r1)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            r7.measure(r0, r8)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    protected g r() {
        g gVar = (g) R.acquire();
        return gVar == null ? new g() : gVar;
    }

    @Override // android.view.View
    @RequiresApi(21)
    public void setElevation(float f7) {
        super.setElevation(f7);
        v2.i.d(this, f7);
    }

    public void setInlineLabel(boolean z7) {
        if (this.A != z7) {
            this.A = z7;
            for (int i7 = 0; i7 < this.f2620c.getChildCount(); i7++) {
                View childAt = this.f2620c.getChildAt(i7);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).v();
                }
            }
            m();
        }
    }

    public void setInlineLabelResource(@BoolRes int i7) {
        setInlineLabel(getResources().getBoolean(i7));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        w();
        this.I.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (this.f2629l != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f2629l = drawable;
        }
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i7) {
        this.f2630m = i7;
    }

    public void setSelectedTabIndicatorGravity(int i7) {
        if (this.f2642y != i7) {
            this.f2642y = i7;
            ViewCompat.postInvalidateOnAnimation(this.f2620c);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i7) {
        this.f2620c.f(i7);
    }

    public void setTabGravity(int i7) {
        if (this.f2640w != i7) {
            this.f2640w = i7;
            m();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f2627j != colorStateList) {
            this.f2627j = colorStateList;
            M();
        }
    }

    public void setTabIconTintResource(@ColorRes int i7) {
        setTabIconTint(AppCompatResources.getColorStateList(getContext(), i7));
    }

    public void setTabIndicatorAnimationMode(int i7) {
        this.C = i7;
        if (i7 == 0) {
            this.E = new com.google.android.material.tabs.b();
        } else {
            if (i7 == 1) {
                this.E = new com.google.android.material.tabs.a();
                return;
            }
            throw new IllegalArgumentException(i7 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z7) {
        this.B = z7;
        ViewCompat.postInvalidateOnAnimation(this.f2620c);
    }

    public void setTabMode(int i7) {
        if (i7 != this.f2643z) {
            this.f2643z = i7;
            m();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f2628k != colorStateList) {
            this.f2628k = colorStateList;
            for (int i7 = 0; i7 < this.f2620c.getChildCount(); i7++) {
                View childAt = this.f2620c.getChildAt(i7);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ColorRes int i7) {
        setTabRippleColor(AppCompatResources.getColorStateList(getContext(), i7));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f2626i != colorStateList) {
            this.f2626i = colorStateList;
            M();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter) {
        H(pagerAdapter, false);
    }

    public void setUnboundedRipple(boolean z7) {
        if (this.D != z7) {
            this.D = z7;
            for (int i7 = 0; i7 < this.f2620c.getChildCount(); i7++) {
                View childAt = this.f2620c.getChildAt(i7);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i7) {
        setUnboundedRipple(getResources().getBoolean(i7));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        K(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public g x(int i7) {
        if (i7 < 0 || i7 >= getTabCount()) {
            return null;
        }
        return (g) this.f2618a.get(i7);
    }

    public boolean y() {
        return this.B;
    }

    public g z() {
        g gVarR = r();
        gVarR.f2678h = this;
        gVarR.f2679i = s(gVarR);
        if (gVarR.f2680j != -1) {
            gVarR.f2679i.setId(gVarR.f2680j);
        }
        return gVarR;
    }

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i7) {
        j(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable c cVar) {
        c cVar2 = this.F;
        if (cVar2 != null) {
            D(cVar2);
        }
        this.F = cVar;
        if (cVar != null) {
            c(cVar);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = Q;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        this.f2618a = new ArrayList();
        this.f2629l = new GradientDrawable();
        this.f2630m = 0;
        this.f2635r = Integer.MAX_VALUE;
        this.G = new ArrayList();
        this.P = new Pools.SimplePool(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f fVar = new f(context2);
        this.f2620c = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        int[] iArr = R$styleable.TabLayout;
        int i9 = R$styleable.TabLayout_tabTextAppearance;
        TypedArray typedArrayH = m.h(context2, attributeSet, iArr, i7, i8, i9);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            v2.h hVar = new v2.h();
            hVar.a0(ColorStateList.valueOf(colorDrawable.getColor()));
            hVar.P(context2);
            hVar.Z(ViewCompat.getElevation(this));
            ViewCompat.setBackground(this, hVar);
        }
        setSelectedTabIndicator(s2.c.d(context2, typedArrayH, R$styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayH.getColor(R$styleable.TabLayout_tabIndicatorColor, 0));
        fVar.f(typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayH.getInt(R$styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorFullWidth(typedArrayH.getBoolean(R$styleable.TabLayout_tabIndicatorFullWidth, true));
        setTabIndicatorAnimationMode(typedArrayH.getInt(R$styleable.TabLayout_tabIndicatorAnimationMode, 0));
        int dimensionPixelSize = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPadding, 0);
        this.f2624g = dimensionPixelSize;
        this.f2623f = dimensionPixelSize;
        this.f2622e = dimensionPixelSize;
        this.f2621d = dimensionPixelSize;
        this.f2621d = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.f2622e = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingTop, this.f2622e);
        this.f2623f = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingEnd, this.f2623f);
        this.f2624g = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingBottom, this.f2624g);
        int resourceId = typedArrayH.getResourceId(i9, R$style.TextAppearance_Design_Tab);
        this.f2625h = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, androidx.appcompat.R.styleable.TextAppearance);
        try {
            this.f2632o = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.TextAppearance_android_textSize, 0);
            this.f2626i = s2.c.a(context2, typedArrayObtainStyledAttributes, androidx.appcompat.R.styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes.recycle();
            int i10 = R$styleable.TabLayout_tabTextColor;
            if (typedArrayH.hasValue(i10)) {
                this.f2626i = s2.c.a(context2, typedArrayH, i10);
            }
            int i11 = R$styleable.TabLayout_tabSelectedTextColor;
            if (typedArrayH.hasValue(i11)) {
                this.f2626i = p(this.f2626i.getDefaultColor(), typedArrayH.getColor(i11, 0));
            }
            this.f2627j = s2.c.a(context2, typedArrayH, R$styleable.TabLayout_tabIconTint);
            this.f2631n = q.i(typedArrayH.getInt(R$styleable.TabLayout_tabIconTintMode, -1), null);
            this.f2628k = s2.c.a(context2, typedArrayH, R$styleable.TabLayout_tabRippleColor);
            this.f2641x = typedArrayH.getInt(R$styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f2636s = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabMinWidth, -1);
            this.f2637t = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabMaxWidth, -1);
            this.f2634q = typedArrayH.getResourceId(R$styleable.TabLayout_tabBackground, 0);
            this.f2639v = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabContentStart, 0);
            this.f2643z = typedArrayH.getInt(R$styleable.TabLayout_tabMode, 1);
            this.f2640w = typedArrayH.getInt(R$styleable.TabLayout_tabGravity, 0);
            this.A = typedArrayH.getBoolean(R$styleable.TabLayout_tabInlineLabel, false);
            this.D = typedArrayH.getBoolean(R$styleable.TabLayout_tabUnboundedRipple, false);
            typedArrayH.recycle();
            Resources resources = getResources();
            this.f2633p = resources.getDimensionPixelSize(R$dimen.design_tab_text_size_2line);
            this.f2638u = resources.getDimensionPixelSize(R$dimen.design_tab_scrollable_min_width);
            m();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        j(view);
    }

    public void setSelectedTabIndicator(@DrawableRes int i7) {
        if (i7 != 0) {
            setSelectedTabIndicator(AppCompatResources.getDrawable(getContext(), i7));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        j(view);
    }
}
