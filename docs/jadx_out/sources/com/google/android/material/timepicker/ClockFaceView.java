package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import s2.c;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClockHandView f2845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f2846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f2847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SparseArray f2848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityDelegateCompat f2849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f2850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f2851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f2852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f2853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f2854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f2855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String[] f2856o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f2857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ColorStateList f2858q;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.d(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f2845d.g()) - ClockFaceView.this.f2852k);
            return true;
        }
    }

    class b extends AccessibilityDelegateCompat {
        b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            int iIntValue = ((Integer) view.getTag(R$id.material_value_index)).intValue();
            if (iIntValue > 0) {
                accessibilityNodeInfoCompat.setTraversalAfter((View) ClockFaceView.this.f2848g.get(iIntValue - 1));
            }
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, iIntValue, 1, false, view.isSelected()));
        }
    }

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialClockStyle);
    }

    private void k() {
        RectF rectFD = this.f2845d.d();
        for (int i7 = 0; i7 < this.f2848g.size(); i7++) {
            TextView textView = (TextView) this.f2848g.get(i7);
            if (textView != null) {
                textView.getDrawingRect(this.f2846e);
                this.f2846e.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.f2846e);
                this.f2847f.set(this.f2846e);
                textView.getPaint().setShader(l(rectFD, this.f2847f));
                textView.invalidate();
            }
        }
    }

    private RadialGradient l(RectF rectF, RectF rectF2) {
        if (RectF.intersects(rectF, rectF2)) {
            return new RadialGradient(rectF.centerX() - this.f2847f.left, rectF.centerY() - this.f2847f.top, rectF.width() * 0.5f, this.f2850i, this.f2851j, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private static float m(float f7, float f8, float f9) {
        return Math.max(Math.max(f7, f8), f9);
    }

    private void o(int i7) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f2848g.size();
        for (int i8 = 0; i8 < Math.max(this.f2856o.length, size); i8++) {
            TextView textView = (TextView) this.f2848g.get(i8);
            if (i8 >= this.f2856o.length) {
                removeView(textView);
                this.f2848g.remove(i8);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R$layout.material_clockface_textview, (ViewGroup) this, false);
                    this.f2848g.put(i8, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f2856o[i8]);
                textView.setTag(R$id.material_value_index, Integer.valueOf(i8));
                ViewCompat.setAccessibilityDelegate(textView, this.f2849h);
                textView.setTextColor(this.f2858q);
                if (i7 != 0) {
                    textView.setContentDescription(getResources().getString(i7, this.f2856o[i8]));
                }
            }
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void a(float f7, boolean z7) {
        if (Math.abs(this.f2857p - f7) > 0.001f) {
            this.f2857p = f7;
            k();
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void d(int i7) {
        if (i7 != c()) {
            super.d(i7);
            this.f2845d.j(c());
        }
    }

    public void n(String[] strArr, int i7) {
        this.f2856o = strArr;
        o(i7);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, this.f2856o.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
        k();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM = (int) (this.f2855n / m(this.f2853l / displayMetrics.heightPixels, this.f2854m / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM, BasicMeasure.EXACTLY);
        setMeasuredDimension(iM, iM);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f2846e = new Rect();
        this.f2847f = new RectF();
        this.f2848g = new SparseArray();
        this.f2851j = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockFaceView, i7, R$style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListA = c.a(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockNumberTextColor);
        this.f2858q = colorStateListA;
        LayoutInflater.from(context).inflate(R$layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R$id.material_clock_hand);
        this.f2845d = clockHandView;
        this.f2852k = resources.getDimensionPixelSize(R$dimen.material_clock_hand_padding);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f2850i = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = AppCompatResources.getColorStateList(context, R$color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListA2 = c.a(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f2849h = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        n(strArr, 0);
        this.f2853l = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_height);
        this.f2854m = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_width);
        this.f2855n = resources.getDimensionPixelSize(R$dimen.material_clock_size);
    }
}
