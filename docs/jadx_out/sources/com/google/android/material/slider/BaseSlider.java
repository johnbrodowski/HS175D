package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.p;
import com.google.android.material.internal.q;
import com.google.android.material.slider.BaseSlider;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import v2.h;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L, T> extends View {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f2487b0 = "BaseSlider";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    static final int f2488c0 = R$style.Widget_MaterialComponents_Slider;
    private int A;
    private float B;
    private MotionEvent C;
    private boolean D;
    private float E;
    private float F;
    private ArrayList G;
    private int H;
    private int I;
    private float J;
    private float[] K;
    private boolean L;
    private int M;
    private boolean N;
    private boolean O;
    private boolean P;
    private ColorStateList Q;
    private ColorStateList R;
    private ColorStateList S;
    private ColorStateList T;
    private ColorStateList U;
    private final h V;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f2489a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f2490a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f2491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f2492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f2493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f2494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f2495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f2496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f2497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f2498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f2499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f2500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f2501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f2502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ValueAnimator f2504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f2505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f2506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2508s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2510u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2511v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2512w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f2513x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f2514y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f2515z;

    static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f2516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f2517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ArrayList f2518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f2519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f2520e;

        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i7) {
                return new SliderState[i7];
            }
        }

        /* synthetic */ SliderState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeFloat(this.f2516a);
            parcel.writeFloat(this.f2517b);
            parcel.writeList(this.f2518c);
            parcel.writeFloat(this.f2519d);
            parcel.writeBooleanArray(new boolean[]{this.f2520e});
        }

        SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        private SliderState(Parcel parcel) {
            super(parcel);
            this.f2516a = parcel.readFloat();
            this.f2517b = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.f2518c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f2519d = parcel.readFloat();
            this.f2520e = parcel.createBooleanArray()[0];
        }
    }

    class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AttributeSet f2521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2522b;

        a(AttributeSet attributeSet, int i7) {
            this.f2521a = attributeSet;
            this.f2522b = i7;
        }

        @Override // com.google.android.material.slider.BaseSlider.f
        public x2.a a() {
            TypedArray typedArrayH = m.h(BaseSlider.this.getContext(), this.f2521a, R$styleable.Slider, this.f2522b, BaseSlider.f2488c0, new int[0]);
            x2.a aVarU = BaseSlider.U(BaseSlider.this.getContext(), typedArrayH);
            typedArrayH.recycle();
            return aVarU;
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Iterator it = BaseSlider.this.f2500k.iterator();
            while (it.hasNext()) {
                ((x2.a) it.next()).A0(fFloatValue);
            }
            ViewCompat.postInvalidateOnAnimation(BaseSlider.this);
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            Iterator it = BaseSlider.this.f2500k.iterator();
            while (it.hasNext()) {
                q.e(BaseSlider.this).remove((x2.a) it.next());
            }
        }
    }

    private static class e extends ExploreByTouchHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BaseSlider f2528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Rect f2529b;

        e(BaseSlider baseSlider) {
            super(baseSlider);
            this.f2529b = new Rect();
            this.f2528a = baseSlider;
        }

        private String a(int i7) {
            return i7 == this.f2528a.getValues().size() + (-1) ? this.f2528a.getContext().getString(R$string.material_slider_range_end) : i7 == 0 ? this.f2528a.getContext().getString(R$string.material_slider_range_start) : "";
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected int getVirtualViewAt(float f7, float f8) {
            for (int i7 = 0; i7 < this.f2528a.getValues().size(); i7++) {
                this.f2528a.g0(i7, this.f2529b);
                if (this.f2529b.contains((int) f7, (int) f8)) {
                    return i7;
                }
            }
            return -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void getVisibleVirtualViews(List list) {
            for (int i7 = 0; i7 < this.f2528a.getValues().size(); i7++) {
                list.add(Integer.valueOf(i7));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected boolean onPerformActionForVirtualView(int i7, int i8, Bundle bundle) {
            if (!this.f2528a.isEnabled()) {
                return false;
            }
            if (i8 != 4096 && i8 != 8192) {
                if (i8 == 16908349 && bundle != null && bundle.containsKey(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_PROGRESS_VALUE)) {
                    if (this.f2528a.e0(i7, bundle.getFloat(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_PROGRESS_VALUE))) {
                        this.f2528a.h0();
                        this.f2528a.postInvalidate();
                        invalidateVirtualView(i7);
                        return true;
                    }
                }
                return false;
            }
            float fK = this.f2528a.k(20);
            if (i8 == 8192) {
                fK = -fK;
            }
            if (this.f2528a.I()) {
                fK = -fK;
            }
            if (!this.f2528a.e0(i7, MathUtils.clamp(this.f2528a.getValues().get(i7).floatValue() + fK, this.f2528a.getValueFrom(), this.f2528a.getValueTo()))) {
                return false;
            }
            this.f2528a.h0();
            this.f2528a.postInvalidate();
            invalidateVirtualView(i7);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void onPopulateNodeForVirtualView(int i7, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
            List<Float> values = this.f2528a.getValues();
            float fFloatValue = values.get(i7).floatValue();
            float valueFrom = this.f2528a.getValueFrom();
            float valueTo = this.f2528a.getValueTo();
            if (this.f2528a.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
                if (fFloatValue < valueTo) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
            }
            accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, valueFrom, valueTo, fFloatValue));
            accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f2528a.getContentDescription() != null) {
                sb.append(this.f2528a.getContentDescription());
                sb.append(",");
            }
            if (values.size() > 1) {
                sb.append(a(i7));
                sb.append(this.f2528a.y(fFloatValue));
            }
            accessibilityNodeInfoCompat.setContentDescription(sb.toString());
            this.f2528a.g0(i7, this.f2529b);
            accessibilityNodeInfoCompat.setBoundsInParent(this.f2529b);
        }
    }

    private interface f {
        x2.a a();
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.sliderStyle);
    }

    private static float A(ValueAnimator valueAnimator, float f7) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f7;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    private float B(int i7, float f7) {
        float minSeparation = this.J == 0.0f ? getMinSeparation() : 0.0f;
        if (this.f2490a0 == 0) {
            minSeparation = p(minSeparation);
        }
        if (I()) {
            minSeparation = -minSeparation;
        }
        int i8 = i7 + 1;
        int i9 = i7 - 1;
        return MathUtils.clamp(f7, i9 < 0 ? this.E : ((Float) this.G.get(i9)).floatValue() + minSeparation, i8 >= this.G.size() ? this.F : ((Float) this.G.get(i8)).floatValue() - minSeparation);
    }

    private int C(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    private float D() {
        double dD0 = d0(this.W);
        if (I()) {
            dD0 = 1.0d - dD0;
        }
        float f7 = this.F;
        float f8 = this.E;
        return (float) ((dD0 * ((double) (f7 - f8))) + ((double) f8));
    }

    private float E() {
        float f7 = this.W;
        if (I()) {
            f7 = 1.0f - f7;
        }
        float f8 = this.F;
        float f9 = this.E;
        return (f7 * (f8 - f9)) + f9;
    }

    private void G() {
        this.f2489a.setStrokeWidth(this.f2511v);
        this.f2491b.setStrokeWidth(this.f2511v);
        this.f2494e.setStrokeWidth(this.f2511v / 2.0f);
        this.f2495f.setStrokeWidth(this.f2511v / 2.0f);
    }

    private boolean H() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void J(Resources resources) {
        this.f2509t = resources.getDimensionPixelSize(R$dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_slider_track_side_padding);
        this.f2507r = dimensionPixelOffset;
        this.f2512w = dimensionPixelOffset;
        this.f2508s = resources.getDimensionPixelSize(R$dimen.mtrl_slider_thumb_radius);
        this.f2513x = resources.getDimensionPixelOffset(R$dimen.mtrl_slider_track_top);
        this.A = resources.getDimensionPixelSize(R$dimen.mtrl_slider_label_padding);
    }

    private void K() {
        if (this.J <= 0.0f) {
            return;
        }
        j0();
        int iMin = Math.min((int) (((this.F - this.E) / this.J) + 1.0f), (this.M / (this.f2511v * 2)) + 1);
        float[] fArr = this.K;
        if (fArr == null || fArr.length != iMin * 2) {
            this.K = new float[iMin * 2];
        }
        float f7 = this.M / (iMin - 1);
        for (int i7 = 0; i7 < iMin * 2; i7 += 2) {
            float[] fArr2 = this.K;
            fArr2[i7] = this.f2512w + ((i7 / 2) * f7);
            fArr2[i7 + 1] = l();
        }
    }

    private void L(Canvas canvas, int i7, int i8) {
        if (b0()) {
            int iQ = (int) (this.f2512w + (Q(((Float) this.G.get(this.I)).floatValue()) * i7));
            if (Build.VERSION.SDK_INT < 28) {
                int i9 = this.f2515z;
                canvas.clipRect(iQ - i9, i8 - i9, iQ + i9, i9 + i8, Region.Op.UNION);
            }
            canvas.drawCircle(iQ, i8, this.f2515z, this.f2493d);
        }
    }

    private void M(Canvas canvas) {
        if (!this.L || this.J <= 0.0f) {
            return;
        }
        float[] fArrZ = z();
        int iW = W(this.K, fArrZ[0]);
        int iW2 = W(this.K, fArrZ[1]);
        int i7 = iW * 2;
        canvas.drawPoints(this.K, 0, i7, this.f2494e);
        int i8 = iW2 * 2;
        canvas.drawPoints(this.K, i7, i8 - i7, this.f2495f);
        float[] fArr = this.K;
        canvas.drawPoints(fArr, i8, fArr.length - i8, this.f2494e);
    }

    private void N() {
        this.f2512w = this.f2507r + Math.max(this.f2514y - this.f2508s, 0);
        if (ViewCompat.isLaidOut(this)) {
            i0(getWidth());
        }
    }

    private boolean O(int i7) {
        int i8 = this.I;
        int iClamp = (int) MathUtils.clamp(((long) i8) + ((long) i7), 0L, this.G.size() - 1);
        this.I = iClamp;
        if (iClamp == i8) {
            return false;
        }
        if (this.H != -1) {
            this.H = iClamp;
        }
        h0();
        postInvalidate();
        return true;
    }

    private boolean P(int i7) {
        if (I()) {
            i7 = i7 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i7;
        }
        return O(i7);
    }

    private float Q(float f7) {
        float f8 = this.E;
        float f9 = (f7 - f8) / (this.F - f8);
        return I() ? 1.0f - f9 : f9;
    }

    private Boolean R(int i7, KeyEvent keyEvent) {
        if (i7 == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(O(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(O(-1)) : Boolean.FALSE;
        }
        if (i7 != 66) {
            if (i7 != 81) {
                if (i7 == 69) {
                    O(-1);
                    return Boolean.TRUE;
                }
                if (i7 != 70) {
                    switch (i7) {
                        case 21:
                            P(-1);
                            break;
                        case 22:
                            P(1);
                            break;
                    }
                    return Boolean.TRUE;
                }
            }
            O(1);
            return Boolean.TRUE;
        }
        this.H = this.I;
        postInvalidate();
        return Boolean.TRUE;
    }

    private void S() {
        Iterator it = this.f2502m.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    private void T() {
        Iterator it = this.f2502m.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x2.a U(Context context, TypedArray typedArray) {
        return x2.a.t0(context, null, 0, typedArray.getResourceId(R$styleable.Slider_labelStyle, R$style.Widget_MaterialComponents_Tooltip));
    }

    private static int W(float[] fArr, float f7) {
        return Math.round(f7 * ((fArr.length / 2) - 1));
    }

    private void X(Context context, AttributeSet attributeSet, int i7) {
        TypedArray typedArrayH = m.h(context, attributeSet, R$styleable.Slider, i7, f2488c0, new int[0]);
        this.E = typedArrayH.getFloat(R$styleable.Slider_android_valueFrom, 0.0f);
        this.F = typedArrayH.getFloat(R$styleable.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.E));
        this.J = typedArrayH.getFloat(R$styleable.Slider_android_stepSize, 0.0f);
        int i8 = R$styleable.Slider_trackColor;
        boolean zHasValue = typedArrayH.hasValue(i8);
        int i9 = zHasValue ? i8 : R$styleable.Slider_trackColorInactive;
        if (!zHasValue) {
            i8 = R$styleable.Slider_trackColorActive;
        }
        ColorStateList colorStateListA = s2.c.a(context, typedArrayH, i9);
        if (colorStateListA == null) {
            colorStateListA = AppCompatResources.getColorStateList(context, R$color.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(colorStateListA);
        ColorStateList colorStateListA2 = s2.c.a(context, typedArrayH, i8);
        if (colorStateListA2 == null) {
            colorStateListA2 = AppCompatResources.getColorStateList(context, R$color.material_slider_active_track_color);
        }
        setTrackActiveTintList(colorStateListA2);
        this.V.a0(s2.c.a(context, typedArrayH, R$styleable.Slider_thumbColor));
        int i10 = R$styleable.Slider_thumbStrokeColor;
        if (typedArrayH.hasValue(i10)) {
            setThumbStrokeColor(s2.c.a(context, typedArrayH, i10));
        }
        setThumbStrokeWidth(typedArrayH.getDimension(R$styleable.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList colorStateListA3 = s2.c.a(context, typedArrayH, R$styleable.Slider_haloColor);
        if (colorStateListA3 == null) {
            colorStateListA3 = AppCompatResources.getColorStateList(context, R$color.material_slider_halo_color);
        }
        setHaloTintList(colorStateListA3);
        this.L = typedArrayH.getBoolean(R$styleable.Slider_tickVisible, true);
        int i11 = R$styleable.Slider_tickColor;
        boolean zHasValue2 = typedArrayH.hasValue(i11);
        int i12 = zHasValue2 ? i11 : R$styleable.Slider_tickColorInactive;
        if (!zHasValue2) {
            i11 = R$styleable.Slider_tickColorActive;
        }
        ColorStateList colorStateListA4 = s2.c.a(context, typedArrayH, i12);
        if (colorStateListA4 == null) {
            colorStateListA4 = AppCompatResources.getColorStateList(context, R$color.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(colorStateListA4);
        ColorStateList colorStateListA5 = s2.c.a(context, typedArrayH, i11);
        if (colorStateListA5 == null) {
            colorStateListA5 = AppCompatResources.getColorStateList(context, R$color.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(colorStateListA5);
        setThumbRadius(typedArrayH.getDimensionPixelSize(R$styleable.Slider_thumbRadius, 0));
        setHaloRadius(typedArrayH.getDimensionPixelSize(R$styleable.Slider_haloRadius, 0));
        setThumbElevation(typedArrayH.getDimension(R$styleable.Slider_thumbElevation, 0.0f));
        setTrackHeight(typedArrayH.getDimensionPixelSize(R$styleable.Slider_trackHeight, 0));
        this.f2510u = typedArrayH.getInt(R$styleable.Slider_labelBehavior, 0);
        if (!typedArrayH.getBoolean(R$styleable.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        typedArrayH.recycle();
    }

    private void Y(int i7) {
        d dVar = this.f2498i;
        if (dVar == null) {
            this.f2498i = new d(this, null);
        } else {
            removeCallbacks(dVar);
        }
        this.f2498i.a(i7);
        postDelayed(this.f2498i, 200L);
    }

    private void Z(x2.a aVar, float f7) {
        aVar.B0(y(f7));
        int iQ = (this.f2512w + ((int) (Q(f7) * this.M))) - (aVar.getIntrinsicWidth() / 2);
        int iL = l() - (this.A + this.f2514y);
        aVar.setBounds(iQ, iL - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + iQ, iL);
        Rect rect = new Rect(aVar.getBounds());
        com.google.android.material.internal.c.c(q.d(this), this, rect);
        aVar.setBounds(rect);
        q.e(this).add(aVar);
    }

    private void a0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.G.size() == arrayList.size() && this.G.equals(arrayList)) {
            return;
        }
        this.G = arrayList;
        this.P = true;
        this.I = 0;
        h0();
        n();
        r();
        postInvalidate();
    }

    private boolean b0() {
        return this.N || !(getBackground() instanceof RippleDrawable);
    }

    private boolean c0(float f7) {
        return e0(this.H, f7);
    }

    private double d0(float f7) {
        float f8 = this.J;
        if (f8 <= 0.0f) {
            return f7;
        }
        int i7 = (int) ((this.F - this.E) / f8);
        return ((double) Math.round(f7 * i7)) / ((double) i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e0(int i7, float f7) {
        if (Math.abs(f7 - ((Float) this.G.get(i7)).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.G.set(i7, Float.valueOf(B(i7, f7)));
        this.I = i7;
        q(i7);
        return true;
    }

    private boolean f0() {
        return c0(D());
    }

    private void h(x2.a aVar) {
        aVar.z0(q.d(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        if (b0() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iQ = (int) ((Q(((Float) this.G.get(this.I)).floatValue()) * this.M) + this.f2512w);
            int iL = l();
            int i7 = this.f2515z;
            DrawableCompat.setHotspotBounds(background, iQ - i7, iL - i7, iQ + i7, iL + i7);
        }
    }

    private Float i(int i7) {
        float fK = this.O ? k(20) : j();
        if (i7 == 21) {
            if (!I()) {
                fK = -fK;
            }
            return Float.valueOf(fK);
        }
        if (i7 == 22) {
            if (I()) {
                fK = -fK;
            }
            return Float.valueOf(fK);
        }
        if (i7 == 69) {
            return Float.valueOf(-fK);
        }
        if (i7 == 70 || i7 == 81) {
            return Float.valueOf(fK);
        }
        return null;
    }

    private void i0(int i7) {
        this.M = Math.max(i7 - (this.f2512w * 2), 0);
        K();
    }

    private float j() {
        float f7 = this.J;
        if (f7 == 0.0f) {
            return 1.0f;
        }
        return f7;
    }

    private void j0() {
        if (this.P) {
            l0();
            m0();
            k0();
            n0();
            q0();
            this.P = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float k(int i7) {
        float fJ = j();
        return (this.F - this.E) / fJ <= i7 ? fJ : Math.round(r1 / r4) * fJ;
    }

    private void k0() {
        if (this.J > 0.0f && !o0(this.F)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(this.J), Float.toString(this.E), Float.toString(this.F)));
        }
    }

    private int l() {
        return this.f2513x + (this.f2510u == 1 ? ((x2.a) this.f2500k.get(0)).getIntrinsicHeight() : 0);
    }

    private void l0() {
        if (this.E >= this.F) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.toString(this.E), Float.toString(this.F)));
        }
    }

    private ValueAnimator m(boolean z7) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(A(z7 ? this.f2505p : this.f2504o, z7 ? 0.0f : 1.0f), z7 ? 1.0f : 0.0f);
        valueAnimatorOfFloat.setDuration(z7 ? 83L : 117L);
        valueAnimatorOfFloat.setInterpolator(z7 ? j2.a.f8604e : j2.a.f8602c);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    private void m0() {
        if (this.F <= this.E) {
            throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.toString(this.F), Float.toString(this.E)));
        }
    }

    private void n() {
        if (this.f2500k.size() > this.G.size()) {
            List<x2.a> listSubList = this.f2500k.subList(this.G.size(), this.f2500k.size());
            for (x2.a aVar : listSubList) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    o(aVar);
                }
            }
            listSubList.clear();
        }
        while (this.f2500k.size() < this.G.size()) {
            x2.a aVarA = this.f2499j.a();
            this.f2500k.add(aVarA);
            if (ViewCompat.isAttachedToWindow(this)) {
                h(aVarA);
            }
        }
        int i7 = this.f2500k.size() == 1 ? 0 : 1;
        Iterator it = this.f2500k.iterator();
        while (it.hasNext()) {
            ((x2.a) it.next()).l0(i7);
        }
    }

    private void n0() {
        for (Float f7 : this.G) {
            if (f7.floatValue() < this.E || f7.floatValue() > this.F) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", Float.toString(f7.floatValue()), Float.toString(this.E), Float.toString(this.F)));
            }
            if (this.J > 0.0f && !o0(f7.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", Float.toString(f7.floatValue()), Float.toString(this.E), Float.toString(this.J), Float.toString(this.J)));
            }
        }
    }

    private void o(x2.a aVar) {
        p pVarE = q.e(this);
        if (pVarE != null) {
            pVarE.remove(aVar);
            aVar.v0(q.d(this));
        }
    }

    private boolean o0(float f7) {
        double dDoubleValue = new BigDecimal(Float.toString(f7)).subtract(new BigDecimal(Float.toString(this.E))).divide(new BigDecimal(Float.toString(this.J)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    private float p(float f7) {
        if (f7 == 0.0f) {
            return 0.0f;
        }
        float f8 = (f7 - this.f2512w) / this.M;
        float f9 = this.E;
        return (f8 * (f9 - this.F)) + f9;
    }

    private float p0(float f7) {
        return (Q(f7) * this.M) + this.f2512w;
    }

    private void q(int i7) {
        Iterator it = this.f2501l.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            ((Float) this.G.get(i7)).floatValue();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.f2497h;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        Y(i7);
    }

    private void q0() {
        float f7 = this.J;
        if (f7 == 0.0f) {
            return;
        }
        if (((int) f7) != f7) {
            Log.w(f2487b0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "stepSize", Float.valueOf(f7)));
        }
        float f8 = this.E;
        if (((int) f8) != f8) {
            Log.w(f2487b0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueFrom", Float.valueOf(f8)));
        }
        float f9 = this.F;
        if (((int) f9) != f9) {
            Log.w(f2487b0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueTo", Float.valueOf(f9)));
        }
    }

    private void r() {
        Iterator it = this.f2501l.iterator();
        while (it.hasNext()) {
            h.c.a(it.next());
            Iterator it2 = this.G.iterator();
            if (it2.hasNext()) {
                ((Float) it2.next()).floatValue();
                throw null;
            }
        }
    }

    private void s(Canvas canvas, int i7, int i8) {
        float[] fArrZ = z();
        int i9 = this.f2512w;
        float f7 = i7;
        float f8 = i8;
        canvas.drawLine(i9 + (fArrZ[0] * f7), f8, i9 + (fArrZ[1] * f7), f8, this.f2491b);
    }

    private void t(Canvas canvas, int i7, int i8) {
        float[] fArrZ = z();
        float f7 = i7;
        float f8 = this.f2512w + (fArrZ[1] * f7);
        if (f8 < r1 + i7) {
            float f9 = i8;
            canvas.drawLine(f8, f9, r1 + i7, f9, this.f2489a);
        }
        int i9 = this.f2512w;
        float f10 = i9 + (fArrZ[0] * f7);
        if (f10 > i9) {
            float f11 = i8;
            canvas.drawLine(i9, f11, f10, f11, this.f2489a);
        }
    }

    private void u(Canvas canvas, int i7, int i8) {
        if (!isEnabled()) {
            Iterator it = this.G.iterator();
            while (it.hasNext()) {
                canvas.drawCircle(this.f2512w + (Q(((Float) it.next()).floatValue()) * i7), i8, this.f2514y, this.f2492c);
            }
        }
        for (Float f7 : this.G) {
            canvas.save();
            int iQ = this.f2512w + ((int) (Q(f7.floatValue()) * i7));
            int i9 = this.f2514y;
            canvas.translate(iQ - i9, i8 - i9);
            this.V.draw(canvas);
            canvas.restore();
        }
    }

    private void v() {
        if (this.f2510u == 2) {
            return;
        }
        if (!this.f2503n) {
            this.f2503n = true;
            ValueAnimator valueAnimatorM = m(true);
            this.f2504o = valueAnimatorM;
            this.f2505p = null;
            valueAnimatorM.start();
        }
        Iterator it = this.f2500k.iterator();
        for (int i7 = 0; i7 < this.G.size() && it.hasNext(); i7++) {
            if (i7 != this.I) {
                Z((x2.a) it.next(), ((Float) this.G.get(i7)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f2500k.size()), Integer.valueOf(this.G.size())));
        }
        Z((x2.a) it.next(), ((Float) this.G.get(this.I)).floatValue());
    }

    private void w() {
        if (this.f2503n) {
            this.f2503n = false;
            ValueAnimator valueAnimatorM = m(false);
            this.f2505p = valueAnimatorM;
            this.f2504o = null;
            valueAnimatorM.addListener(new c());
            this.f2505p.start();
        }
    }

    private void x(int i7) {
        if (i7 == 1) {
            O(Integer.MAX_VALUE);
            return;
        }
        if (i7 == 2) {
            O(Integer.MIN_VALUE);
        } else if (i7 == 17) {
            P(Integer.MAX_VALUE);
        } else {
            if (i7 != 66) {
                return;
            }
            P(Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String y(float f7) {
        if (F()) {
            throw null;
        }
        return String.format(((float) ((int) f7)) == f7 ? "%.0f" : "%.2f", Float.valueOf(f7));
    }

    private float[] z() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.G.size() == 1) {
            fFloatValue2 = this.E;
        }
        float fQ = Q(fFloatValue2);
        float fQ2 = Q(fFloatValue);
        return I() ? new float[]{fQ2, fQ} : new float[]{fQ, fQ2};
    }

    public boolean F() {
        return false;
    }

    final boolean I() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    protected boolean V() {
        if (this.H != -1) {
            return true;
        }
        float fE = E();
        float fP0 = p0(fE);
        this.H = 0;
        float fAbs = Math.abs(((Float) this.G.get(0)).floatValue() - fE);
        for (int i7 = 1; i7 < this.G.size(); i7++) {
            float fAbs2 = Math.abs(((Float) this.G.get(i7)).floatValue() - fE);
            float fP02 = p0(((Float) this.G.get(i7)).floatValue());
            if (Float.compare(fAbs2, fAbs) > 1) {
                break;
            }
            boolean z7 = !I() ? fP02 - fP0 >= 0.0f : fP02 - fP0 <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.H = i7;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fP02 - fP0) < this.f2506q) {
                        this.H = -1;
                        return false;
                    }
                    if (z7) {
                        this.H = i7;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.H != -1;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f2496g.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f2489a.setColor(C(this.U));
        this.f2491b.setColor(C(this.T));
        this.f2494e.setColor(C(this.S));
        this.f2495f.setColor(C(this.R));
        for (x2.a aVar : this.f2500k) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        if (this.V.isStateful()) {
            this.V.setState(getDrawableState());
        }
        this.f2493d.setColor(C(this.Q));
        this.f2493d.setAlpha(63);
    }

    void g0(int i7, Rect rect) {
        int iQ = this.f2512w + ((int) (Q(getValues().get(i7).floatValue()) * this.M));
        int iL = l();
        int i8 = this.f2514y;
        rect.set(iQ - i8, iL - i8, iQ + i8, iL + i8);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @VisibleForTesting
    final int getAccessibilityFocusedVirtualViewId() {
        return this.f2496g.getAccessibilityFocusedVirtualViewId();
    }

    public int getActiveThumbIndex() {
        return this.H;
    }

    public int getFocusedThumbIndex() {
        return this.I;
    }

    public int getHaloRadius() {
        return this.f2515z;
    }

    public ColorStateList getHaloTintList() {
        return this.Q;
    }

    public int getLabelBehavior() {
        return this.f2510u;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.J;
    }

    public float getThumbElevation() {
        return this.V.w();
    }

    public int getThumbRadius() {
        return this.f2514y;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.V.E();
    }

    public float getThumbStrokeWidth() {
        return this.V.G();
    }

    public ColorStateList getThumbTintList() {
        return this.V.x();
    }

    public ColorStateList getTickActiveTintList() {
        return this.R;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.S;
    }

    public ColorStateList getTickTintList() {
        if (this.S.equals(this.R)) {
            return this.R;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.T;
    }

    public int getTrackHeight() {
        return this.f2511v;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.U;
    }

    public int getTrackSidePadding() {
        return this.f2512w;
    }

    public ColorStateList getTrackTintList() {
        if (this.U.equals(this.T)) {
            return this.T;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.M;
    }

    public float getValueFrom() {
        return this.E;
    }

    public float getValueTo() {
        return this.F;
    }

    @NonNull
    List<Float> getValues() {
        return new ArrayList(this.G);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator it = this.f2500k.iterator();
        while (it.hasNext()) {
            h((x2.a) it.next());
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        d dVar = this.f2498i;
        if (dVar != null) {
            removeCallbacks(dVar);
        }
        this.f2503n = false;
        Iterator it = this.f2500k.iterator();
        while (it.hasNext()) {
            o((x2.a) it.next());
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.P) {
            j0();
            K();
        }
        super.onDraw(canvas);
        int iL = l();
        t(canvas, this.M, iL);
        if (((Float) Collections.max(getValues())).floatValue() > this.E) {
            s(canvas, this.M, iL);
        }
        M(canvas);
        if ((this.D || isFocused()) && isEnabled()) {
            L(canvas, this.M, iL);
            if (this.H != -1) {
                v();
            }
        }
        u(canvas, this.M, iL);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z7, int i7, Rect rect) {
        super.onFocusChanged(z7, i7, rect);
        if (z7) {
            x(i7);
            this.f2496g.requestKeyboardFocusForVirtualView(this.I);
        } else {
            this.H = -1;
            w();
            this.f2496g.clearKeyboardFocusForVirtualView(this.I);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i7, keyEvent);
        }
        if (this.G.size() == 1) {
            this.H = 0;
        }
        if (this.H == -1) {
            Boolean boolR = R(i7, keyEvent);
            return boolR != null ? boolR.booleanValue() : super.onKeyDown(i7, keyEvent);
        }
        this.O |= keyEvent.isLongPress();
        Float fI = i(i7);
        if (fI != null) {
            if (c0(((Float) this.G.get(this.H)).floatValue() + fI.floatValue())) {
                h0();
                postInvalidate();
            }
            return true;
        }
        if (i7 != 23) {
            if (i7 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return O(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return O(-1);
                }
                return false;
            }
            if (i7 != 66) {
                return super.onKeyDown(i7, keyEvent);
            }
        }
        this.H = -1;
        w();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i7, KeyEvent keyEvent) {
        this.O = false;
        return super.onKeyUp(i7, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(this.f2509t + (this.f2510u == 1 ? ((x2.a) this.f2500k.get(0)).getIntrinsicHeight() : 0), BasicMeasure.EXACTLY));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.E = sliderState.f2516a;
        this.F = sliderState.f2517b;
        a0(sliderState.f2518c);
        this.J = sliderState.f2519d;
        if (sliderState.f2520e) {
            requestFocus();
        }
        r();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f2516a = this.E;
        sliderState.f2517b = this.F;
        sliderState.f2518c = new ArrayList(this.G);
        sliderState.f2519d = this.J;
        sliderState.f2520e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        i0(i7);
        h0();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x7 = motionEvent.getX();
        float f7 = (x7 - this.f2512w) / this.M;
        this.W = f7;
        float fMax = Math.max(0.0f, f7);
        this.W = fMax;
        this.W = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = x7;
            if (!H()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (V()) {
                    requestFocus();
                    this.D = true;
                    f0();
                    h0();
                    invalidate();
                    S();
                }
            }
        } else if (actionMasked == 1) {
            this.D = false;
            MotionEvent motionEvent2 = this.C;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.C.getX() - motionEvent.getX()) <= this.f2506q && Math.abs(this.C.getY() - motionEvent.getY()) <= this.f2506q && V()) {
                S();
            }
            if (this.H != -1) {
                f0();
                this.H = -1;
                T();
            }
            w();
            invalidate();
        } else if (actionMasked == 2) {
            if (!this.D) {
                if (H() && Math.abs(x7 - this.B) < this.f2506q) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                S();
            }
            if (V()) {
                this.D = true;
                f0();
                h0();
                invalidate();
            }
        }
        setPressed(this.D);
        this.C = MotionEvent.obtain(motionEvent);
        return true;
    }

    protected void setActiveThumbIndex(int i7) {
        this.H = i7;
    }

    @Override // android.view.View
    public void setEnabled(boolean z7) {
        super.setEnabled(z7);
        setLayerType(z7 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i7) {
        if (i7 < 0 || i7 >= this.G.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.I = i7;
        this.f2496g.requestKeyboardFocusForVirtualView(i7);
        postInvalidate();
    }

    public void setHaloRadius(int i7) {
        if (i7 == this.f2515z) {
            return;
        }
        this.f2515z = i7;
        Drawable background = getBackground();
        if (b0() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            n2.a.a((RippleDrawable) background, this.f2515z);
        }
    }

    public void setHaloRadiusResource(int i7) {
        setHaloRadius(getResources().getDimensionPixelSize(i7));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.Q)) {
            return;
        }
        this.Q = colorStateList;
        Drawable background = getBackground();
        if (!b0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.f2493d.setColor(C(colorStateList));
        this.f2493d.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i7) {
        if (this.f2510u != i7) {
            this.f2510u = i7;
            requestLayout();
        }
    }

    public void setLabelFormatter(com.google.android.material.slider.a aVar) {
    }

    protected void setSeparationUnit(int i7) {
        this.f2490a0 = i7;
    }

    public void setStepSize(float f7) {
        if (f7 < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(f7), Float.toString(this.E), Float.toString(this.F)));
        }
        if (this.J != f7) {
            this.J = f7;
            this.P = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f7) {
        this.V.Z(f7);
    }

    public void setThumbElevationResource(int i7) {
        setThumbElevation(getResources().getDimension(i7));
    }

    public void setThumbRadius(int i7) {
        if (i7 == this.f2514y) {
            return;
        }
        this.f2514y = i7;
        N();
        this.V.setShapeAppearanceModel(v2.m.a().q(0, this.f2514y).m());
        h hVar = this.V;
        int i8 = this.f2514y;
        hVar.setBounds(0, 0, i8 * 2, i8 * 2);
        postInvalidate();
    }

    public void setThumbRadiusResource(int i7) {
        setThumbRadius(getResources().getDimensionPixelSize(i7));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.V.k0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i7) {
        if (i7 != 0) {
            setThumbStrokeColor(AppCompatResources.getColorStateList(getContext(), i7));
        }
    }

    public void setThumbStrokeWidth(float f7) {
        this.V.l0(f7);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i7) {
        if (i7 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i7));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.V.x())) {
            return;
        }
        this.V.a0(colorStateList);
        invalidate();
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.R)) {
            return;
        }
        this.R = colorStateList;
        this.f2495f.setColor(C(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.S)) {
            return;
        }
        this.S = colorStateList;
        this.f2494e.setColor(C(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z7) {
        if (this.L != z7) {
            this.L = z7;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.T)) {
            return;
        }
        this.T = colorStateList;
        this.f2491b.setColor(C(colorStateList));
        invalidate();
    }

    public void setTrackHeight(int i7) {
        if (this.f2511v != i7) {
            this.f2511v = i7;
            G();
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.U)) {
            return;
        }
        this.U = colorStateList;
        this.f2489a.setColor(C(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f7) {
        this.E = f7;
        this.P = true;
        postInvalidate();
    }

    public void setValueTo(float f7) {
        this.F = f7;
        this.P = true;
        postInvalidate();
    }

    void setValues(@NonNull Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        a0(arrayList);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2526a;

        private d() {
            this.f2526a = -1;
        }

        void a(int i7) {
            this.f2526a = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.f2496g.sendEventForVirtualView(this.f2526a, 4);
        }

        /* synthetic */ d(BaseSlider baseSlider, a aVar) {
            this();
        }
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(w2.a.c(context, attributeSet, i7, f2488c0), attributeSet, i7);
        this.f2500k = new ArrayList();
        this.f2501l = new ArrayList();
        this.f2502m = new ArrayList();
        this.f2503n = false;
        this.D = false;
        this.G = new ArrayList();
        this.H = -1;
        this.I = -1;
        this.J = 0.0f;
        this.L = true;
        this.O = false;
        h hVar = new h();
        this.V = hVar;
        this.f2490a0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f2489a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.f2491b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.f2492c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f2493d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.f2494e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f2495f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        J(context2.getResources());
        this.f2499j = new a(attributeSet, i7);
        X(context2, attributeSet, i7);
        setFocusable(true);
        setClickable(true);
        hVar.h0(2);
        this.f2506q = ViewConfiguration.get(context2).getScaledTouchSlop();
        e eVar = new e(this);
        this.f2496g = eVar;
        ViewCompat.setAccessibilityDelegate(this, eVar);
        this.f2497h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    void setValues(@NonNull List<Float> list) {
        a0(new ArrayList(list));
    }
}
