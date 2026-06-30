package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.q;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    private static final int M0 = R$style.Widget_Design_TextInputLayout;
    private boolean A;
    private int A0;
    private CharSequence B;
    private int B0;
    private boolean C;
    private int C0;
    private v2.h D;
    private int D0;
    private v2.h E;
    private int E0;
    private v2.m F;
    private boolean F0;
    private final int G;
    final com.google.android.material.internal.a G0;
    private int H;
    private boolean H0;
    private int I;
    private boolean I0;
    private int J;
    private ValueAnimator J0;
    private int K;
    private boolean K0;
    private int L;
    private boolean L0;
    private int M;
    private int N;
    private int O;
    private final Rect P;
    private final Rect Q;
    private final RectF R;
    private Typeface S;
    private final CheckableImageButton T;
    private ColorStateList U;
    private boolean V;
    private PorterDuff.Mode W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f2691a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f2692a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinearLayout f2693b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Drawable f2694b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinearLayout f2695c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f2696c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FrameLayout f2697d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private View.OnLongClickListener f2698d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    EditText f2699e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final LinkedHashSet f2700e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f2701f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f2702f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2703g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final SparseArray f2704g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2705h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final CheckableImageButton f2706h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.material.textfield.f f2707i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final LinkedHashSet f2708i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f2709j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ColorStateList f2710j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2711k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f2712k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2713l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private PorterDuff.Mode f2714l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f2715m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f2716m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2717n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Drawable f2718n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2719o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f2720o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f2721p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Drawable f2722p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2723q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private View.OnLongClickListener f2724q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f2725r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private View.OnLongClickListener f2726r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f2727s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final CheckableImageButton f2728s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2729t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private ColorStateList f2730t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ColorStateList f2731u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ColorStateList f2732u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f2733v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ColorStateList f2734v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f2735w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f2736w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final TextView f2737x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f2738x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f2739y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f2740y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final TextView f2741z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ColorStateList f2742z0;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f2743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f2744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f2745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CharSequence f2746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f2747e;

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

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f2743a) + " hint=" + ((Object) this.f2745c) + " helperText=" + ((Object) this.f2746d) + " placeholderText=" + ((Object) this.f2747e) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            TextUtils.writeToParcel(this.f2743a, parcel, i7);
            parcel.writeInt(this.f2744b ? 1 : 0);
            TextUtils.writeToParcel(this.f2745c, parcel, i7);
            TextUtils.writeToParcel(this.f2746d, parcel, i7);
            TextUtils.writeToParcel(this.f2747e, parcel, i7);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.f2743a = (CharSequence) creator.createFromParcel(parcel);
            this.f2744b = parcel.readInt() == 1;
            this.f2745c = (CharSequence) creator.createFromParcel(parcel);
            this.f2746d = (CharSequence) creator.createFromParcel(parcel);
            this.f2747e = (CharSequence) creator.createFromParcel(parcel);
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.v0(!r0.L0);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f2709j) {
                textInputLayout.n0(editable.length());
            }
            if (TextInputLayout.this.f2723q) {
                TextInputLayout.this.z0(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f2706h0.performClick();
            TextInputLayout.this.f2706h0.jumpDrawablesToCurrentState();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f2699e.requestLayout();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.G0.p0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextInputLayout f2752a;

        public e(TextInputLayout textInputLayout) {
            this.f2752a = textInputLayout;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            EditText editText = this.f2752a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f2752a.getHint();
            CharSequence error = this.f2752a.getError();
            CharSequence placeholderText = this.f2752a.getPlaceholderText();
            int counterMaxLength = this.f2752a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f2752a.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean z7 = !zIsEmpty;
            boolean z8 = true;
            boolean z9 = !TextUtils.isEmpty(hint);
            boolean z10 = !this.f2752a.N();
            boolean z11 = !TextUtils.isEmpty(error);
            if (!z11 && TextUtils.isEmpty(counterOverflowDescription)) {
                z8 = false;
            }
            String string = z9 ? hint.toString() : "";
            if (z7) {
                accessibilityNodeInfoCompat.setText(text);
            } else if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfoCompat.setText(string);
                if (z10 && placeholderText != null) {
                    accessibilityNodeInfoCompat.setText(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfoCompat.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    accessibilityNodeInfoCompat.setHintText(string);
                } else {
                    if (z7) {
                        string = ((Object) text) + ", " + string;
                    }
                    accessibilityNodeInfoCompat.setText(string);
                }
                accessibilityNodeInfoCompat.setShowingHintText(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfoCompat.setMaxTextLength(counterMaxLength);
            if (z8) {
                if (!z11) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfoCompat.setError(error);
            }
            if (editText != null) {
                editText.setLabelFor(R$id.textinput_helper_text);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i7);
    }

    public TextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    private boolean A() {
        return this.A && !TextUtils.isEmpty(this.B) && (this.D instanceof com.google.android.material.textfield.c);
    }

    private void A0() {
        if (this.f2699e == null) {
            return;
        }
        ViewCompat.setPaddingRelative(this.f2737x, Q() ? 0 : ViewCompat.getPaddingStart(this.f2699e), this.f2699e.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), this.f2699e.getCompoundPaddingBottom());
    }

    private void B() {
        Iterator it = this.f2700e0.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(this);
        }
    }

    private void B0() {
        this.f2737x.setVisibility((this.f2735w == null || N()) ? 8 : 0);
        r0();
    }

    private void C(int i7) {
        Iterator it = this.f2708i0.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(this, i7);
        }
    }

    private void C0(boolean z7, boolean z8) {
        int defaultColor = this.f2742z0.getDefaultColor();
        int colorForState = this.f2742z0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f2742z0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z7) {
            this.N = colorForState2;
        } else if (z8) {
            this.N = colorForState;
        } else {
            this.N = defaultColor;
        }
    }

    private void D(Canvas canvas) {
        v2.h hVar = this.E;
        if (hVar != null) {
            Rect bounds = hVar.getBounds();
            bounds.top = bounds.bottom - this.K;
            this.E.draw(canvas);
        }
    }

    private void D0() {
        if (this.f2699e == null) {
            return;
        }
        ViewCompat.setPaddingRelative(this.f2741z, getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), this.f2699e.getPaddingTop(), (K() || L()) ? 0 : ViewCompat.getPaddingEnd(this.f2699e), this.f2699e.getPaddingBottom());
    }

    private void E(Canvas canvas) {
        if (this.A) {
            this.G0.m(canvas);
        }
    }

    private void E0() {
        int visibility = this.f2741z.getVisibility();
        boolean z7 = (this.f2739y == null || N()) ? false : true;
        this.f2741z.setVisibility(z7 ? 0 : 8);
        if (visibility != this.f2741z.getVisibility()) {
            getEndIconDelegate().c(z7);
        }
        r0();
    }

    private void F(boolean z7) {
        ValueAnimator valueAnimator = this.J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.J0.cancel();
        }
        if (z7 && this.I0) {
            i(0.0f);
        } else {
            this.G0.p0(0.0f);
        }
        if (A() && ((com.google.android.material.textfield.c) this.D).p0()) {
            y();
        }
        this.F0 = true;
        J();
        B0();
        E0();
    }

    private int G(int i7, boolean z7) {
        int compoundPaddingLeft = i7 + this.f2699e.getCompoundPaddingLeft();
        return (this.f2735w == null || z7) ? compoundPaddingLeft : (compoundPaddingLeft - this.f2737x.getMeasuredWidth()) + this.f2737x.getPaddingLeft();
    }

    private int H(int i7, boolean z7) {
        int compoundPaddingRight = i7 - this.f2699e.getCompoundPaddingRight();
        return (this.f2735w == null || !z7) ? compoundPaddingRight : compoundPaddingRight + (this.f2737x.getMeasuredWidth() - this.f2737x.getPaddingRight());
    }

    private boolean I() {
        return this.f2702f0 != 0;
    }

    private void J() {
        TextView textView = this.f2725r;
        if (textView == null || !this.f2723q) {
            return;
        }
        textView.setText((CharSequence) null);
        this.f2725r.setVisibility(4);
    }

    private boolean L() {
        return this.f2728s0.getVisibility() == 0;
    }

    private boolean P() {
        return this.I == 1 && this.f2699e.getMinLines() <= 1;
    }

    private int[] R(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    private void S() {
        p();
        a0();
        F0();
        k0();
        h();
        if (this.I != 0) {
            u0();
        }
    }

    private void T() {
        if (A()) {
            RectF rectF = this.R;
            this.G0.p(rectF, this.f2699e.getWidth(), this.f2699e.getGravity());
            l(rectF);
            int i7 = this.K;
            this.H = i7;
            rectF.top = 0.0f;
            rectF.bottom = i7;
            rectF.offset(-getPaddingLeft(), 0.0f);
            ((com.google.android.material.textfield.c) this.D).v0(rectF);
        }
    }

    private static void U(ViewGroup viewGroup, boolean z7) {
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            childAt.setEnabled(z7);
            if (childAt instanceof ViewGroup) {
                U((ViewGroup) childAt, z7);
            }
        }
    }

    private void X(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(R(checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
        DrawableCompat.setTintList(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    private void Z() {
        TextView textView = this.f2725r;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void a0() {
        if (h0()) {
            ViewCompat.setBackground(this.f2699e, this.D);
        }
    }

    private static void b0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zHasOnClickListeners = ViewCompat.hasOnClickListeners(checkableImageButton);
        boolean z7 = onLongClickListener != null;
        boolean z8 = zHasOnClickListeners || z7;
        checkableImageButton.setFocusable(z8);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z7);
        ViewCompat.setImportantForAccessibility(checkableImageButton, z8 ? 1 : 2);
    }

    private static void c0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        b0(checkableImageButton, onLongClickListener);
    }

    private static void d0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        b0(checkableImageButton, onLongClickListener);
    }

    private boolean f0() {
        return (this.f2728s0.getVisibility() == 0 || ((I() && K()) || this.f2739y != null)) && this.f2695c.getMeasuredWidth() > 0;
    }

    private void g() {
        TextView textView = this.f2725r;
        if (textView != null) {
            this.f2691a.addView(textView);
            this.f2725r.setVisibility(0);
        }
    }

    private boolean g0() {
        return !(getStartIconDrawable() == null && this.f2735w == null) && this.f2693b.getMeasuredWidth() > 0;
    }

    private com.google.android.material.textfield.e getEndIconDelegate() {
        com.google.android.material.textfield.e eVar = (com.google.android.material.textfield.e) this.f2704g0.get(this.f2702f0);
        return eVar != null ? eVar : (com.google.android.material.textfield.e) this.f2704g0.get(0);
    }

    @Nullable
    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f2728s0.getVisibility() == 0) {
            return this.f2728s0;
        }
        if (I() && K()) {
            return this.f2706h0;
        }
        return null;
    }

    private void h() {
        if (this.f2699e == null || this.I != 1) {
            return;
        }
        if (s2.c.h(getContext())) {
            EditText editText = this.f2699e;
            ViewCompat.setPaddingRelative(editText, ViewCompat.getPaddingStart(editText), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), ViewCompat.getPaddingEnd(this.f2699e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (s2.c.g(getContext())) {
            EditText editText2 = this.f2699e;
            ViewCompat.setPaddingRelative(editText2, ViewCompat.getPaddingStart(editText2), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), ViewCompat.getPaddingEnd(this.f2699e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    private boolean h0() {
        EditText editText = this.f2699e;
        return (editText == null || this.D == null || editText.getBackground() != null || this.I == 0) ? false : true;
    }

    private void i0() {
        TextView textView = this.f2725r;
        if (textView == null || !this.f2723q) {
            return;
        }
        textView.setText(this.f2721p);
        this.f2725r.setVisibility(0);
        this.f2725r.bringToFront();
    }

    private void j() {
        v2.h hVar = this.D;
        if (hVar == null) {
            return;
        }
        hVar.setShapeAppearanceModel(this.F);
        if (w()) {
            this.D.i0(this.K, this.N);
        }
        int iQ = q();
        this.O = iQ;
        this.D.a0(ColorStateList.valueOf(iQ));
        if (this.f2702f0 == 3) {
            this.f2699e.getBackground().invalidateSelf();
        }
        k();
        invalidate();
    }

    private void j0(boolean z7) {
        if (!z7 || getEndIconDrawable() == null) {
            m();
            return;
        }
        Drawable drawableMutate = DrawableCompat.wrap(getEndIconDrawable()).mutate();
        DrawableCompat.setTint(drawableMutate, this.f2707i.o());
        this.f2706h0.setImageDrawable(drawableMutate);
    }

    private void k() {
        if (this.E == null) {
            return;
        }
        if (x()) {
            this.E.a0(ColorStateList.valueOf(this.N));
        }
        invalidate();
    }

    private void k0() {
        if (this.I == 1) {
            if (s2.c.h(getContext())) {
                this.J = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (s2.c.g(getContext())) {
                this.J = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    private void l(RectF rectF) {
        float f7 = rectF.left;
        int i7 = this.G;
        rectF.left = f7 - i7;
        rectF.right += i7;
    }

    private void l0(Rect rect) {
        v2.h hVar = this.E;
        if (hVar != null) {
            int i7 = rect.bottom;
            hVar.setBounds(rect.left, i7 - this.M, rect.right, i7);
        }
    }

    private void m() {
        n(this.f2706h0, this.f2712k0, this.f2710j0, this.f2716m0, this.f2714l0);
    }

    private void m0() {
        if (this.f2715m != null) {
            EditText editText = this.f2699e;
            n0(editText == null ? 0 : editText.getText().length());
        }
    }

    private void n(CheckableImageButton checkableImageButton, boolean z7, ColorStateList colorStateList, boolean z8, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z7 || z8)) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            if (z7) {
                DrawableCompat.setTintList(drawable, colorStateList);
            }
            if (z8) {
                DrawableCompat.setTintMode(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private void o() {
        n(this.T, this.V, this.U, this.f2692a0, this.W);
    }

    private static void o0(Context context, TextView textView, int i7, int i8, boolean z7) {
        textView.setContentDescription(context.getString(z7 ? R$string.character_counter_overflowed_content_description : R$string.character_counter_content_description, Integer.valueOf(i7), Integer.valueOf(i8)));
    }

    private void p() {
        int i7 = this.I;
        if (i7 == 0) {
            this.D = null;
            this.E = null;
            return;
        }
        if (i7 == 1) {
            this.D = new v2.h(this.F);
            this.E = new v2.h();
        } else {
            if (i7 != 2) {
                throw new IllegalArgumentException(this.I + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.A || (this.D instanceof com.google.android.material.textfield.c)) {
                this.D = new v2.h(this.F);
            } else {
                this.D = new com.google.android.material.textfield.c(this.F);
            }
            this.E = null;
        }
    }

    private void p0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f2715m;
        if (textView != null) {
            e0(textView, this.f2713l ? this.f2717n : this.f2719o);
            if (!this.f2713l && (colorStateList2 = this.f2731u) != null) {
                this.f2715m.setTextColor(colorStateList2);
            }
            if (!this.f2713l || (colorStateList = this.f2733v) == null) {
                return;
            }
            this.f2715m.setTextColor(colorStateList);
        }
    }

    private int q() {
        return this.I == 1 ? l2.a.g(l2.a.e(this, R$attr.colorSurface, 0), this.O) : this.O;
    }

    private void q0() {
        if (!A() || this.F0 || this.H == this.K) {
            return;
        }
        y();
        T();
    }

    private Rect r(Rect rect) {
        if (this.f2699e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.Q;
        boolean z7 = ViewCompat.getLayoutDirection(this) == 1;
        rect2.bottom = rect.bottom;
        int i7 = this.I;
        if (i7 == 1) {
            rect2.left = G(rect.left, z7);
            rect2.top = rect.top + this.J;
            rect2.right = H(rect.right, z7);
            return rect2;
        }
        if (i7 != 2) {
            rect2.left = G(rect.left, z7);
            rect2.top = getPaddingTop();
            rect2.right = H(rect.right, z7);
            return rect2;
        }
        rect2.left = rect.left + this.f2699e.getPaddingLeft();
        rect2.top = rect.top - v();
        rect2.right = rect.right - this.f2699e.getPaddingRight();
        return rect2;
    }

    private boolean r0() {
        boolean z7;
        if (this.f2699e == null) {
            return false;
        }
        boolean z8 = true;
        if (g0()) {
            int measuredWidth = this.f2693b.getMeasuredWidth() - this.f2699e.getPaddingLeft();
            if (this.f2694b0 == null || this.f2696c0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f2694b0 = colorDrawable;
                this.f2696c0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = TextViewCompat.getCompoundDrawablesRelative(this.f2699e);
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.f2694b0;
            if (drawable != drawable2) {
                TextViewCompat.setCompoundDrawablesRelative(this.f2699e, drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z7 = true;
            }
            z7 = false;
        } else {
            if (this.f2694b0 != null) {
                Drawable[] compoundDrawablesRelative2 = TextViewCompat.getCompoundDrawablesRelative(this.f2699e);
                TextViewCompat.setCompoundDrawablesRelative(this.f2699e, null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f2694b0 = null;
                z7 = true;
            }
            z7 = false;
        }
        if (f0()) {
            int measuredWidth2 = this.f2741z.getMeasuredWidth() - this.f2699e.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] compoundDrawablesRelative3 = TextViewCompat.getCompoundDrawablesRelative(this.f2699e);
            Drawable drawable3 = this.f2718n0;
            if (drawable3 == null || this.f2720o0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f2718n0 = colorDrawable2;
                    this.f2720o0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = compoundDrawablesRelative3[2];
                Drawable drawable5 = this.f2718n0;
                if (drawable4 != drawable5) {
                    this.f2722p0 = drawable4;
                    TextViewCompat.setCompoundDrawablesRelative(this.f2699e, compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                } else {
                    z8 = z7;
                }
            } else {
                this.f2720o0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                TextViewCompat.setCompoundDrawablesRelative(this.f2699e, compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f2718n0, compoundDrawablesRelative3[3]);
            }
        } else {
            if (this.f2718n0 == null) {
                return z7;
            }
            Drawable[] compoundDrawablesRelative4 = TextViewCompat.getCompoundDrawablesRelative(this.f2699e);
            if (compoundDrawablesRelative4[2] == this.f2718n0) {
                TextViewCompat.setCompoundDrawablesRelative(this.f2699e, compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f2722p0, compoundDrawablesRelative4[3]);
            } else {
                z8 = z7;
            }
            this.f2718n0 = null;
        }
        return z8;
    }

    private int s(Rect rect, Rect rect2, float f7) {
        return P() ? (int) (rect2.top + f7) : rect.bottom - this.f2699e.getCompoundPaddingBottom();
    }

    private void setEditText(EditText editText) {
        if (this.f2699e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f2702f0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f2699e = editText;
        setMinWidth(this.f2703g);
        setMaxWidth(this.f2705h);
        S();
        setTextInputAccessibilityDelegate(new e(this));
        this.G0.C0(this.f2699e.getTypeface());
        this.G0.m0(this.f2699e.getTextSize());
        int gravity = this.f2699e.getGravity();
        this.G0.c0((gravity & (-113)) | 48);
        this.G0.l0(gravity);
        this.f2699e.addTextChangedListener(new a());
        if (this.f2732u0 == null) {
            this.f2732u0 = this.f2699e.getHintTextColors();
        }
        if (this.A) {
            if (TextUtils.isEmpty(this.B)) {
                CharSequence hint = this.f2699e.getHint();
                this.f2701f = hint;
                setHint(hint);
                this.f2699e.setHint((CharSequence) null);
            }
            this.C = true;
        }
        if (this.f2715m != null) {
            n0(this.f2699e.getText().length());
        }
        s0();
        this.f2707i.e();
        this.f2693b.bringToFront();
        this.f2695c.bringToFront();
        this.f2697d.bringToFront();
        this.f2728s0.bringToFront();
        B();
        A0();
        D0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        w0(false, true);
    }

    private void setErrorIconVisible(boolean z7) {
        this.f2728s0.setVisibility(z7 ? 0 : 8);
        this.f2697d.setVisibility(z7 ? 8 : 0);
        D0();
        if (I()) {
            return;
        }
        r0();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.B)) {
            return;
        }
        this.B = charSequence;
        this.G0.A0(charSequence);
        if (this.F0) {
            return;
        }
        T();
    }

    private void setPlaceholderTextEnabled(boolean z7) {
        if (this.f2723q == z7) {
            return;
        }
        if (z7) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f2725r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            ViewCompat.setAccessibilityLiveRegion(this.f2725r, 1);
            setPlaceholderTextAppearance(this.f2729t);
            setPlaceholderTextColor(this.f2727s);
            g();
        } else {
            Z();
            this.f2725r = null;
        }
        this.f2723q = z7;
    }

    private int t(Rect rect, float f7) {
        return P() ? (int) (rect.centerY() - (f7 / 2.0f)) : rect.top + this.f2699e.getCompoundPaddingTop();
    }

    private boolean t0() {
        int iMax;
        if (this.f2699e == null || this.f2699e.getMeasuredHeight() >= (iMax = Math.max(this.f2695c.getMeasuredHeight(), this.f2693b.getMeasuredHeight()))) {
            return false;
        }
        this.f2699e.setMinimumHeight(iMax);
        return true;
    }

    private Rect u(Rect rect) {
        if (this.f2699e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.Q;
        float fB = this.G0.B();
        rect2.left = rect.left + this.f2699e.getCompoundPaddingLeft();
        rect2.top = t(rect, fB);
        rect2.right = rect.right - this.f2699e.getCompoundPaddingRight();
        rect2.bottom = s(rect, rect2, fB);
        return rect2;
    }

    private void u0() {
        if (this.I != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2691a.getLayoutParams();
            int iV = v();
            if (iV != layoutParams.topMargin) {
                layoutParams.topMargin = iV;
                this.f2691a.requestLayout();
            }
        }
    }

    private int v() {
        float fS;
        if (!this.A) {
            return 0;
        }
        int i7 = this.I;
        if (i7 == 0 || i7 == 1) {
            fS = this.G0.s();
        } else {
            if (i7 != 2) {
                return 0;
            }
            fS = this.G0.s() / 2.0f;
        }
        return (int) fS;
    }

    private boolean w() {
        return this.I == 2 && x();
    }

    private void w0(boolean z7, boolean z8) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f2699e;
        boolean z9 = false;
        boolean z10 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f2699e;
        if (editText2 != null && editText2.hasFocus()) {
            z9 = true;
        }
        boolean zK = this.f2707i.k();
        ColorStateList colorStateList2 = this.f2732u0;
        if (colorStateList2 != null) {
            this.G0.b0(colorStateList2);
            this.G0.k0(this.f2732u0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f2732u0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.E0) : this.E0;
            this.G0.b0(ColorStateList.valueOf(colorForState));
            this.G0.k0(ColorStateList.valueOf(colorForState));
        } else if (zK) {
            this.G0.b0(this.f2707i.p());
        } else if (this.f2713l && (textView = this.f2715m) != null) {
            this.G0.b0(textView.getTextColors());
        } else if (z9 && (colorStateList = this.f2734v0) != null) {
            this.G0.b0(colorStateList);
        }
        if (z10 || !this.H0 || (isEnabled() && z9)) {
            if (z8 || this.F0) {
                z(z7);
                return;
            }
            return;
        }
        if (z8 || !this.F0) {
            F(z7);
        }
    }

    private boolean x() {
        return this.K > -1 && this.N != 0;
    }

    private void x0() {
        EditText editText;
        if (this.f2725r == null || (editText = this.f2699e) == null) {
            return;
        }
        this.f2725r.setGravity(editText.getGravity());
        this.f2725r.setPadding(this.f2699e.getCompoundPaddingLeft(), this.f2699e.getCompoundPaddingTop(), this.f2699e.getCompoundPaddingRight(), this.f2699e.getCompoundPaddingBottom());
    }

    private void y() {
        if (A()) {
            ((com.google.android.material.textfield.c) this.D).s0();
        }
    }

    private void y0() {
        EditText editText = this.f2699e;
        z0(editText == null ? 0 : editText.getText().length());
    }

    private void z(boolean z7) {
        ValueAnimator valueAnimator = this.J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.J0.cancel();
        }
        if (z7 && this.I0) {
            i(1.0f);
        } else {
            this.G0.p0(1.0f);
        }
        this.F0 = false;
        if (A()) {
            T();
        }
        y0();
        B0();
        E0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(int i7) {
        if (i7 != 0 || this.F0) {
            J();
        } else {
            i0();
        }
    }

    void F0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.D == null || this.I == 0) {
            return;
        }
        boolean z7 = false;
        boolean z8 = isFocused() || ((editText2 = this.f2699e) != null && editText2.hasFocus());
        boolean z9 = isHovered() || ((editText = this.f2699e) != null && editText.isHovered());
        if (!isEnabled()) {
            this.N = this.E0;
        } else if (this.f2707i.k()) {
            if (this.f2742z0 != null) {
                C0(z8, z9);
            } else {
                this.N = this.f2707i.o();
            }
        } else if (!this.f2713l || (textView = this.f2715m) == null) {
            if (z8) {
                this.N = this.f2740y0;
            } else if (z9) {
                this.N = this.f2738x0;
            } else {
                this.N = this.f2736w0;
            }
        } else if (this.f2742z0 != null) {
            C0(z8, z9);
        } else {
            this.N = textView.getCurrentTextColor();
        }
        if (getErrorIconDrawable() != null && this.f2707i.x() && this.f2707i.k()) {
            z7 = true;
        }
        setErrorIconVisible(z7);
        W();
        Y();
        V();
        if (getEndIconDelegate().d()) {
            j0(this.f2707i.k());
        }
        if (z8 && isEnabled()) {
            this.K = this.M;
        } else {
            this.K = this.L;
        }
        if (this.I == 2) {
            q0();
        }
        if (this.I == 1) {
            if (!isEnabled()) {
                this.O = this.B0;
            } else if (z9 && !z8) {
                this.O = this.D0;
            } else if (z8) {
                this.O = this.C0;
            } else {
                this.O = this.A0;
            }
        }
        j();
    }

    public boolean K() {
        return this.f2697d.getVisibility() == 0 && this.f2706h0.getVisibility() == 0;
    }

    public boolean M() {
        return this.f2707i.y();
    }

    final boolean N() {
        return this.F0;
    }

    public boolean O() {
        return this.C;
    }

    public boolean Q() {
        return this.T.getVisibility() == 0;
    }

    public void V() {
        X(this.f2706h0, this.f2710j0);
    }

    public void W() {
        X(this.f2728s0, this.f2730t0);
    }

    public void Y() {
        X(this.T, this.U);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i7, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f2691a.addView(view, layoutParams2);
        this.f2691a.setLayoutParams(layoutParams);
        u0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i7) {
        EditText editText = this.f2699e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i7);
            return;
        }
        if (this.f2701f != null) {
            boolean z7 = this.C;
            this.C = false;
            CharSequence hint = editText.getHint();
            this.f2699e.setHint(this.f2701f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i7);
                return;
            } finally {
                this.f2699e.setHint(hint);
                this.C = z7;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i7);
        onProvideAutofillVirtualStructure(viewStructure, i7);
        viewStructure.setChildCount(this.f2691a.getChildCount());
        for (int i8 = 0; i8 < this.f2691a.getChildCount(); i8++) {
            View childAt = this.f2691a.getChildAt(i8);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i8);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i7);
            if (childAt == this.f2699e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.L0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.L0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.K0) {
            return;
        }
        this.K0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.G0;
        boolean zZ0 = aVar != null ? aVar.z0(drawableState) : false;
        if (this.f2699e != null) {
            v0(ViewCompat.isLaidOut(this) && isEnabled());
        }
        s0();
        F0();
        if (zZ0) {
            invalidate();
        }
        this.K0 = false;
    }

    public void e(f fVar) {
        this.f2700e0.add(fVar);
        if (this.f2699e != null) {
            fVar.a(this);
        }
    }

    void e0(TextView textView, int i7) {
        try {
            TextViewCompat.setTextAppearance(textView, i7);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        TextViewCompat.setTextAppearance(textView, R$style.TextAppearance_AppCompat_Caption);
        textView.setTextColor(ContextCompat.getColor(getContext(), R$color.design_error));
    }

    public void f(g gVar) {
        this.f2708i0.add(gVar);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f2699e;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    @NonNull
    v2.h getBoxBackground() {
        int i7 = this.I;
        if (i7 == 1 || i7 == 2) {
            return this.D;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.O;
    }

    public int getBoxBackgroundMode() {
        return this.I;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.D.s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.D.t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.D.J();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.D.I();
    }

    public int getBoxStrokeColor() {
        return this.f2740y0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.f2742z0;
    }

    public int getBoxStrokeWidth() {
        return this.L;
    }

    public int getBoxStrokeWidthFocused() {
        return this.M;
    }

    public int getCounterMaxLength() {
        return this.f2711k;
    }

    @Nullable
    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f2709j && this.f2713l && (textView = this.f2715m) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.f2731u;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.f2731u;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f2732u0;
    }

    @Nullable
    public EditText getEditText() {
        return this.f2699e;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.f2706h0.getContentDescription();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.f2706h0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f2702f0;
    }

    @NonNull
    CheckableImageButton getEndIconView() {
        return this.f2706h0;
    }

    @Nullable
    public CharSequence getError() {
        if (this.f2707i.x()) {
            return this.f2707i.n();
        }
        return null;
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.f2707i.m();
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.f2707i.o();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.f2728s0.getDrawable();
    }

    @VisibleForTesting
    final int getErrorTextCurrentColor() {
        return this.f2707i.o();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.f2707i.y()) {
            return this.f2707i.q();
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.f2707i.r();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.A) {
            return this.B;
        }
        return null;
    }

    @VisibleForTesting
    final float getHintCollapsedTextHeight() {
        return this.G0.s();
    }

    @VisibleForTesting
    final int getHintCurrentCollapsedTextColor() {
        return this.G0.w();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.f2734v0;
    }

    @Px
    public int getMaxWidth() {
        return this.f2705h;
    }

    @Px
    public int getMinWidth() {
        return this.f2703g;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f2706h0.getContentDescription();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f2706h0.getDrawable();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.f2723q) {
            return this.f2721p;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.f2729t;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.f2727s;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.f2735w;
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.f2737x.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f2737x;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.T.getContentDescription();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.T.getDrawable();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.f2739y;
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.f2741z.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f2741z;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.S;
    }

    void i(float f7) {
        if (this.G0.D() == f7) {
            return;
        }
        if (this.J0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.J0 = valueAnimator;
            valueAnimator.setInterpolator(j2.a.f8601b);
            this.J0.setDuration(167L);
            this.J0.addUpdateListener(new d());
        }
        this.J0.setFloatValues(this.G0.D(), f7);
        this.J0.start();
    }

    void n0(int i7) {
        boolean z7 = this.f2713l;
        int i8 = this.f2711k;
        if (i8 == -1) {
            this.f2715m.setText(String.valueOf(i7));
            this.f2715m.setContentDescription(null);
            this.f2713l = false;
        } else {
            this.f2713l = i7 > i8;
            o0(getContext(), this.f2715m, i7, this.f2711k, this.f2713l);
            if (z7 != this.f2713l) {
                p0();
            }
            this.f2715m.setText(BidiFormatter.getInstance().unicodeWrap(getContext().getString(R$string.character_counter_pattern, Integer.valueOf(i7), Integer.valueOf(this.f2711k))));
        }
        if (this.f2699e == null || z7 == this.f2713l) {
            return;
        }
        v0(false);
        F0();
        s0();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
        EditText editText = this.f2699e;
        if (editText != null) {
            Rect rect = this.P;
            com.google.android.material.internal.c.a(this, editText, rect);
            l0(rect);
            if (this.A) {
                this.G0.m0(this.f2699e.getTextSize());
                int gravity = this.f2699e.getGravity();
                this.G0.c0((gravity & (-113)) | 48);
                this.G0.l0(gravity);
                this.G0.Y(r(rect));
                this.G0.h0(u(rect));
                this.G0.U();
                if (!A() || this.F0) {
                    return;
                }
                T();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        boolean zT0 = t0();
        boolean zR0 = r0();
        if (zT0 || zR0) {
            this.f2699e.post(new c());
        }
        x0();
        A0();
        D0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.f2743a);
        if (savedState.f2744b) {
            this.f2706h0.post(new b());
        }
        setHint(savedState.f2745c);
        setHelperText(savedState.f2746d);
        setPlaceholderText(savedState.f2747e);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f2707i.k()) {
            savedState.f2743a = getError();
        }
        savedState.f2744b = I() && this.f2706h0.isChecked();
        savedState.f2745c = getHint();
        savedState.f2746d = getHelperText();
        savedState.f2747e = getPlaceholderText();
        return savedState;
    }

    void s0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f2699e;
        if (editText == null || this.I != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (DrawableUtils.canSafelyMutateDrawable(background)) {
            background = background.mutate();
        }
        if (this.f2707i.k()) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(this.f2707i.o(), PorterDuff.Mode.SRC_IN));
        } else if (this.f2713l && (textView = this.f2715m) != null) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            DrawableCompat.clearColorFilter(background);
            this.f2699e.refreshDrawableState();
        }
    }

    public void setBoxBackgroundColor(@ColorInt int i7) {
        if (this.O != i7) {
            this.O = i7;
            this.A0 = i7;
            this.C0 = i7;
            this.D0 = i7;
            j();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i7) {
        setBoxBackgroundColor(ContextCompat.getColor(getContext(), i7));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.A0 = defaultColor;
        this.O = defaultColor;
        this.B0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.C0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.D0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        j();
    }

    public void setBoxBackgroundMode(int i7) {
        if (i7 == this.I) {
            return;
        }
        this.I = i7;
        if (this.f2699e != null) {
            S();
        }
    }

    public void setBoxStrokeColor(@ColorInt int i7) {
        if (this.f2740y0 != i7) {
            this.f2740y0 = i7;
            F0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f2736w0 = colorStateList.getDefaultColor();
            this.E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f2738x0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f2740y0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f2740y0 != colorStateList.getDefaultColor()) {
            this.f2740y0 = colorStateList.getDefaultColor();
        }
        F0();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f2742z0 != colorStateList) {
            this.f2742z0 = colorStateList;
            F0();
        }
    }

    public void setBoxStrokeWidth(int i7) {
        this.L = i7;
        F0();
    }

    public void setBoxStrokeWidthFocused(int i7) {
        this.M = i7;
        F0();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i7) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i7));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i7) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i7));
    }

    public void setCounterEnabled(boolean z7) {
        if (this.f2709j != z7) {
            if (z7) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f2715m = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.S;
                if (typeface != null) {
                    this.f2715m.setTypeface(typeface);
                }
                this.f2715m.setMaxLines(1);
                this.f2707i.d(this.f2715m, 2);
                MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams) this.f2715m.getLayoutParams(), getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                p0();
                m0();
            } else {
                this.f2707i.z(this.f2715m, 2);
                this.f2715m = null;
            }
            this.f2709j = z7;
        }
    }

    public void setCounterMaxLength(int i7) {
        if (this.f2711k != i7) {
            if (i7 > 0) {
                this.f2711k = i7;
            } else {
                this.f2711k = -1;
            }
            if (this.f2709j) {
                m0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i7) {
        if (this.f2717n != i7) {
            this.f2717n = i7;
            p0();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f2733v != colorStateList) {
            this.f2733v = colorStateList;
            p0();
        }
    }

    public void setCounterTextAppearance(int i7) {
        if (this.f2719o != i7) {
            this.f2719o = i7;
            p0();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f2731u != colorStateList) {
            this.f2731u = colorStateList;
            p0();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f2732u0 = colorStateList;
        this.f2734v0 = colorStateList;
        if (this.f2699e != null) {
            v0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z7) {
        U(this, z7);
        super.setEnabled(z7);
    }

    public void setEndIconActivated(boolean z7) {
        this.f2706h0.setActivated(z7);
    }

    public void setEndIconCheckable(boolean z7) {
        this.f2706h0.setCheckable(z7);
    }

    public void setEndIconContentDescription(@StringRes int i7) {
        setEndIconContentDescription(i7 != 0 ? getResources().getText(i7) : null);
    }

    public void setEndIconDrawable(@DrawableRes int i7) {
        setEndIconDrawable(i7 != 0 ? AppCompatResources.getDrawable(getContext(), i7) : null);
    }

    public void setEndIconMode(int i7) {
        int i8 = this.f2702f0;
        this.f2702f0 = i7;
        C(i8);
        setEndIconVisible(i7 != 0);
        if (getEndIconDelegate().b(this.I)) {
            getEndIconDelegate().a();
            m();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.I + " is not supported by the end icon mode " + i7);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        c0(this.f2706h0, onClickListener, this.f2724q0);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f2724q0 = onLongClickListener;
        d0(this.f2706h0, onLongClickListener);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f2710j0 != colorStateList) {
            this.f2710j0 = colorStateList;
            this.f2712k0 = true;
            m();
        }
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f2714l0 != mode) {
            this.f2714l0 = mode;
            this.f2716m0 = true;
            m();
        }
    }

    public void setEndIconVisible(boolean z7) {
        if (K() != z7) {
            this.f2706h0.setVisibility(z7 ? 0 : 8);
            D0();
            r0();
        }
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.f2707i.x()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f2707i.t();
        } else {
            this.f2707i.M(charSequence);
        }
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        this.f2707i.B(charSequence);
    }

    public void setErrorEnabled(boolean z7) {
        this.f2707i.C(z7);
    }

    public void setErrorIconDrawable(@DrawableRes int i7) {
        setErrorIconDrawable(i7 != 0 ? AppCompatResources.getDrawable(getContext(), i7) : null);
        W();
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        c0(this.f2728s0, onClickListener, this.f2726r0);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f2726r0 = onLongClickListener;
        d0(this.f2728s0, onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.f2730t0 = colorStateList;
        Drawable drawable = this.f2728s0.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            DrawableCompat.setTintList(drawable, colorStateList);
        }
        if (this.f2728s0.getDrawable() != drawable) {
            this.f2728s0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        Drawable drawable = this.f2728s0.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            DrawableCompat.setTintMode(drawable, mode);
        }
        if (this.f2728s0.getDrawable() != drawable) {
            this.f2728s0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i7) {
        this.f2707i.D(i7);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.f2707i.E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z7) {
        if (this.H0 != z7) {
            this.H0 = z7;
            v0(false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (M()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!M()) {
                setHelperTextEnabled(true);
            }
            this.f2707i.N(charSequence);
        }
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.f2707i.H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z7) {
        this.f2707i.G(z7);
    }

    public void setHelperTextTextAppearance(@StyleRes int i7) {
        this.f2707i.F(i7);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.A) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z7) {
        this.I0 = z7;
    }

    public void setHintEnabled(boolean z7) {
        if (z7 != this.A) {
            this.A = z7;
            if (z7) {
                CharSequence hint = this.f2699e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.B)) {
                        setHint(hint);
                    }
                    this.f2699e.setHint((CharSequence) null);
                }
                this.C = true;
            } else {
                this.C = false;
                if (!TextUtils.isEmpty(this.B) && TextUtils.isEmpty(this.f2699e.getHint())) {
                    this.f2699e.setHint(this.B);
                }
                setHintInternal(null);
            }
            if (this.f2699e != null) {
                u0();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i7) {
        this.G0.Z(i7);
        this.f2734v0 = this.G0.q();
        if (this.f2699e != null) {
            v0(false);
            u0();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f2734v0 != colorStateList) {
            if (this.f2732u0 == null) {
                this.G0.b0(colorStateList);
            }
            this.f2734v0 = colorStateList;
            if (this.f2699e != null) {
                v0(false);
            }
        }
    }

    public void setMaxWidth(@Px int i7) {
        this.f2705h = i7;
        EditText editText = this.f2699e;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMaxWidth(i7);
    }

    public void setMaxWidthResource(@DimenRes int i7) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i7));
    }

    public void setMinWidth(@Px int i7) {
        this.f2703g = i7;
        EditText editText = this.f2699e;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMinWidth(i7);
    }

    public void setMinWidthResource(@DimenRes int i7) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i7));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i7) {
        setPasswordVisibilityToggleContentDescription(i7 != 0 ? getResources().getText(i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i7) {
        setPasswordVisibilityToggleDrawable(i7 != 0 ? AppCompatResources.getDrawable(getContext(), i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z7) {
        if (z7 && this.f2702f0 != 1) {
            setEndIconMode(1);
        } else {
            if (z7) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.f2710j0 = colorStateList;
        this.f2712k0 = true;
        m();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.f2714l0 = mode;
        this.f2716m0 = true;
        m();
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.f2723q && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f2723q) {
                setPlaceholderTextEnabled(true);
            }
            this.f2721p = charSequence;
        }
        y0();
    }

    public void setPlaceholderTextAppearance(@StyleRes int i7) {
        this.f2729t = i7;
        TextView textView = this.f2725r;
        if (textView != null) {
            TextViewCompat.setTextAppearance(textView, i7);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f2727s != colorStateList) {
            this.f2727s = colorStateList;
            TextView textView = this.f2725r;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.f2735w = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f2737x.setText(charSequence);
        B0();
    }

    public void setPrefixTextAppearance(@StyleRes int i7) {
        TextViewCompat.setTextAppearance(this.f2737x, i7);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f2737x.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z7) {
        this.T.setCheckable(z7);
    }

    public void setStartIconContentDescription(@StringRes int i7) {
        setStartIconContentDescription(i7 != 0 ? getResources().getText(i7) : null);
    }

    public void setStartIconDrawable(@DrawableRes int i7) {
        setStartIconDrawable(i7 != 0 ? AppCompatResources.getDrawable(getContext(), i7) : null);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        c0(this.T, onClickListener, this.f2698d0);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f2698d0 = onLongClickListener;
        d0(this.T, onLongClickListener);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            this.V = true;
            o();
        }
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.W != mode) {
            this.W = mode;
            this.f2692a0 = true;
            o();
        }
    }

    public void setStartIconVisible(boolean z7) {
        if (Q() != z7) {
            this.T.setVisibility(z7 ? 0 : 8);
            A0();
            r0();
        }
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.f2739y = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f2741z.setText(charSequence);
        E0();
    }

    public void setSuffixTextAppearance(@StyleRes int i7) {
        TextViewCompat.setTextAppearance(this.f2741z, i7);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f2741z.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable e eVar) {
        EditText editText = this.f2699e;
        if (editText != null) {
            ViewCompat.setAccessibilityDelegate(editText, eVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.S) {
            this.S = typeface;
            this.G0.C0(typeface);
            this.f2707i.J(typeface);
            TextView textView = this.f2715m;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void v0(boolean z7) {
        w0(z7, false);
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f2706h0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.f2706h0.setImageDrawable(drawable);
        V();
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.T.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.T.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            Y();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v90 */
    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8;
        ?? r22;
        int i9 = M0;
        super(w2.a.c(context, attributeSet, i7, i9), attributeSet, i7);
        this.f2703g = -1;
        this.f2705h = -1;
        this.f2707i = new com.google.android.material.textfield.f(this);
        this.P = new Rect();
        this.Q = new Rect();
        this.R = new RectF();
        this.f2700e0 = new LinkedHashSet();
        this.f2702f0 = 0;
        SparseArray sparseArray = new SparseArray();
        this.f2704g0 = sparseArray;
        this.f2708i0 = new LinkedHashSet();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.G0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f2691a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f2693b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, GravityCompat.START));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f2695c = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, GravityCompat.END));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f2697d = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = j2.a.f8600a;
        aVar.B0(timeInterpolator);
        aVar.x0(timeInterpolator);
        aVar.c0(8388659);
        int[] iArr = R$styleable.TextInputLayout;
        int i10 = R$styleable.TextInputLayout_counterTextAppearance;
        int i11 = R$styleable.TextInputLayout_counterOverflowTextAppearance;
        int i12 = R$styleable.TextInputLayout_errorTextAppearance;
        int i13 = R$styleable.TextInputLayout_helperTextTextAppearance;
        int i14 = R$styleable.TextInputLayout_hintTextAppearance;
        TintTypedArray tintTypedArrayI = com.google.android.material.internal.m.i(context2, attributeSet, iArr, i7, i9, i10, i11, i12, i13, i14);
        this.A = tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_hintEnabled, true);
        setHint(tintTypedArrayI.getText(R$styleable.TextInputLayout_android_hint));
        this.I0 = tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_hintAnimationEnabled, true);
        this.H0 = tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_expandedHintEnabled, true);
        int i15 = R$styleable.TextInputLayout_android_minWidth;
        if (tintTypedArrayI.hasValue(i15)) {
            i8 = -1;
            setMinWidth(tintTypedArrayI.getDimensionPixelSize(i15, -1));
        } else {
            i8 = -1;
        }
        int i16 = R$styleable.TextInputLayout_android_maxWidth;
        if (tintTypedArrayI.hasValue(i16)) {
            setMaxWidth(tintTypedArrayI.getDimensionPixelSize(i16, i8));
        }
        this.F = v2.m.e(context2, attributeSet, i7, i9).m();
        this.G = context2.getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_box_label_cutout_padding);
        this.J = tintTypedArrayI.getDimensionPixelOffset(R$styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.L = tintTypedArrayI.getDimensionPixelSize(R$styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_default));
        this.M = tintTypedArrayI.getDimensionPixelSize(R$styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_focused));
        this.K = this.L;
        float dimension = tintTypedArrayI.getDimension(R$styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float dimension2 = tintTypedArrayI.getDimension(R$styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float dimension3 = tintTypedArrayI.getDimension(R$styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float dimension4 = tintTypedArrayI.getDimension(R$styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        m.b bVarV = this.F.v();
        if (dimension >= 0.0f) {
            bVarV.E(dimension);
        }
        if (dimension2 >= 0.0f) {
            bVarV.I(dimension2);
        }
        if (dimension3 >= 0.0f) {
            bVarV.z(dimension3);
        }
        if (dimension4 >= 0.0f) {
            bVarV.v(dimension4);
        }
        this.F = bVarV.m();
        ColorStateList colorStateListB = s2.c.b(context2, tintTypedArrayI, R$styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.A0 = defaultColor;
            this.O = defaultColor;
            if (colorStateListB.isStateful()) {
                this.B0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.C0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.D0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.C0 = this.A0;
                ColorStateList colorStateList = AppCompatResources.getColorStateList(context2, R$color.mtrl_filled_background_color);
                this.B0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.D0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.O = 0;
            this.A0 = 0;
            this.B0 = 0;
            this.C0 = 0;
            this.D0 = 0;
        }
        int i17 = R$styleable.TextInputLayout_android_textColorHint;
        if (tintTypedArrayI.hasValue(i17)) {
            ColorStateList colorStateList2 = tintTypedArrayI.getColorStateList(i17);
            this.f2734v0 = colorStateList2;
            this.f2732u0 = colorStateList2;
        }
        int i18 = R$styleable.TextInputLayout_boxStrokeColor;
        ColorStateList colorStateListB2 = s2.c.b(context2, tintTypedArrayI, i18);
        this.f2740y0 = tintTypedArrayI.getColor(i18, 0);
        this.f2736w0 = ContextCompat.getColor(context2, R$color.mtrl_textinput_default_box_stroke_color);
        this.E0 = ContextCompat.getColor(context2, R$color.mtrl_textinput_disabled_color);
        this.f2738x0 = ContextCompat.getColor(context2, R$color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        int i19 = R$styleable.TextInputLayout_boxStrokeErrorColor;
        if (tintTypedArrayI.hasValue(i19)) {
            setBoxStrokeErrorColor(s2.c.b(context2, tintTypedArrayI, i19));
        }
        if (tintTypedArrayI.getResourceId(i14, -1) != -1) {
            r22 = 0;
            setHintTextAppearance(tintTypedArrayI.getResourceId(i14, 0));
        } else {
            r22 = 0;
        }
        int resourceId = tintTypedArrayI.getResourceId(i12, r22);
        CharSequence text = tintTypedArrayI.getText(R$styleable.TextInputLayout_errorContentDescription);
        boolean z7 = tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_errorEnabled, r22);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i20 = R$layout.design_text_input_end_icon;
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(i20, linearLayout2, (boolean) r22);
        this.f2728s0 = checkableImageButton;
        checkableImageButton.setId(R$id.text_input_error_icon);
        checkableImageButton.setVisibility(8);
        if (s2.c.g(context2)) {
            MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), r22);
        }
        int i21 = R$styleable.TextInputLayout_errorIconDrawable;
        if (tintTypedArrayI.hasValue(i21)) {
            setErrorIconDrawable(tintTypedArrayI.getDrawable(i21));
        }
        int i22 = R$styleable.TextInputLayout_errorIconTint;
        if (tintTypedArrayI.hasValue(i22)) {
            setErrorIconTintList(s2.c.b(context2, tintTypedArrayI, i22));
        }
        int i23 = R$styleable.TextInputLayout_errorIconTintMode;
        if (tintTypedArrayI.hasValue(i23)) {
            setErrorIconTintMode(q.i(tintTypedArrayI.getInt(i23, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        ViewCompat.setImportantForAccessibility(checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int resourceId2 = tintTypedArrayI.getResourceId(i13, 0);
        boolean z8 = tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence text2 = tintTypedArrayI.getText(R$styleable.TextInputLayout_helperText);
        int resourceId3 = tintTypedArrayI.getResourceId(R$styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence text3 = tintTypedArrayI.getText(R$styleable.TextInputLayout_placeholderText);
        int resourceId4 = tintTypedArrayI.getResourceId(R$styleable.TextInputLayout_prefixTextAppearance, 0);
        CharSequence text4 = tintTypedArrayI.getText(R$styleable.TextInputLayout_prefixText);
        int resourceId5 = tintTypedArrayI.getResourceId(R$styleable.TextInputLayout_suffixTextAppearance, 0);
        CharSequence text5 = tintTypedArrayI.getText(R$styleable.TextInputLayout_suffixText);
        boolean z9 = tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(tintTypedArrayI.getInt(R$styleable.TextInputLayout_counterMaxLength, -1));
        this.f2719o = tintTypedArrayI.getResourceId(i10, 0);
        this.f2717n = tintTypedArrayI.getResourceId(i11, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_start_icon, (ViewGroup) linearLayout, false);
        this.T = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (s2.c.g(context2)) {
            MarginLayoutParamsCompat.setMarginEnd((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        int i24 = R$styleable.TextInputLayout_startIconDrawable;
        if (tintTypedArrayI.hasValue(i24)) {
            setStartIconDrawable(tintTypedArrayI.getDrawable(i24));
            int i25 = R$styleable.TextInputLayout_startIconContentDescription;
            if (tintTypedArrayI.hasValue(i25)) {
                setStartIconContentDescription(tintTypedArrayI.getText(i25));
            }
            setStartIconCheckable(tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_startIconCheckable, true));
        }
        int i26 = R$styleable.TextInputLayout_startIconTint;
        if (tintTypedArrayI.hasValue(i26)) {
            setStartIconTintList(s2.c.b(context2, tintTypedArrayI, i26));
        }
        int i27 = R$styleable.TextInputLayout_startIconTintMode;
        if (tintTypedArrayI.hasValue(i27)) {
            setStartIconTintMode(q.i(tintTypedArrayI.getInt(i27, -1), null));
        }
        setBoxBackgroundMode(tintTypedArrayI.getInt(R$styleable.TextInputLayout_boxBackgroundMode, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i20, (ViewGroup) frameLayout2, false);
        this.f2706h0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (s2.c.g(context2)) {
            MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams(), 0);
        }
        sparseArray.append(-1, new com.google.android.material.textfield.b(this));
        sparseArray.append(0, new com.google.android.material.textfield.g(this));
        sparseArray.append(1, new h(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new com.google.android.material.textfield.d(this));
        int i28 = R$styleable.TextInputLayout_endIconMode;
        if (tintTypedArrayI.hasValue(i28)) {
            setEndIconMode(tintTypedArrayI.getInt(i28, 0));
            int i29 = R$styleable.TextInputLayout_endIconDrawable;
            if (tintTypedArrayI.hasValue(i29)) {
                setEndIconDrawable(tintTypedArrayI.getDrawable(i29));
            }
            int i30 = R$styleable.TextInputLayout_endIconContentDescription;
            if (tintTypedArrayI.hasValue(i30)) {
                setEndIconContentDescription(tintTypedArrayI.getText(i30));
            }
            setEndIconCheckable(tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_endIconCheckable, true));
        } else {
            int i31 = R$styleable.TextInputLayout_passwordToggleEnabled;
            if (tintTypedArrayI.hasValue(i31)) {
                setEndIconMode(tintTypedArrayI.getBoolean(i31, false) ? 1 : 0);
                setEndIconDrawable(tintTypedArrayI.getDrawable(R$styleable.TextInputLayout_passwordToggleDrawable));
                setEndIconContentDescription(tintTypedArrayI.getText(R$styleable.TextInputLayout_passwordToggleContentDescription));
                int i32 = R$styleable.TextInputLayout_passwordToggleTint;
                if (tintTypedArrayI.hasValue(i32)) {
                    setEndIconTintList(s2.c.b(context2, tintTypedArrayI, i32));
                }
                int i33 = R$styleable.TextInputLayout_passwordToggleTintMode;
                if (tintTypedArrayI.hasValue(i33)) {
                    setEndIconTintMode(q.i(tintTypedArrayI.getInt(i33, -1), null));
                }
            }
        }
        if (!tintTypedArrayI.hasValue(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            int i34 = R$styleable.TextInputLayout_endIconTint;
            if (tintTypedArrayI.hasValue(i34)) {
                setEndIconTintList(s2.c.b(context2, tintTypedArrayI, i34));
            }
            int i35 = R$styleable.TextInputLayout_endIconTintMode;
            if (tintTypedArrayI.hasValue(i35)) {
                setEndIconTintMode(q.i(tintTypedArrayI.getInt(i35, -1), null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.f2737x = appCompatTextView;
        appCompatTextView.setId(R$id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        ViewCompat.setAccessibilityLiveRegion(appCompatTextView, 1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.f2741z = appCompatTextView2;
        appCompatTextView2.setId(R$id.textinput_suffix_text);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        ViewCompat.setAccessibilityLiveRegion(appCompatTextView2, 1);
        linearLayout2.addView(appCompatTextView2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(z8);
        setHelperText(text2);
        setHelperTextTextAppearance(resourceId2);
        setErrorEnabled(z7);
        setErrorTextAppearance(resourceId);
        setErrorContentDescription(text);
        setCounterTextAppearance(this.f2719o);
        setCounterOverflowTextAppearance(this.f2717n);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        setPrefixText(text4);
        setPrefixTextAppearance(resourceId4);
        setSuffixText(text5);
        setSuffixTextAppearance(resourceId5);
        int i36 = R$styleable.TextInputLayout_errorTextColor;
        if (tintTypedArrayI.hasValue(i36)) {
            setErrorTextColor(tintTypedArrayI.getColorStateList(i36));
        }
        int i37 = R$styleable.TextInputLayout_helperTextTextColor;
        if (tintTypedArrayI.hasValue(i37)) {
            setHelperTextColor(tintTypedArrayI.getColorStateList(i37));
        }
        int i38 = R$styleable.TextInputLayout_hintTextColor;
        if (tintTypedArrayI.hasValue(i38)) {
            setHintTextColor(tintTypedArrayI.getColorStateList(i38));
        }
        int i39 = R$styleable.TextInputLayout_counterTextColor;
        if (tintTypedArrayI.hasValue(i39)) {
            setCounterTextColor(tintTypedArrayI.getColorStateList(i39));
        }
        int i40 = R$styleable.TextInputLayout_counterOverflowTextColor;
        if (tintTypedArrayI.hasValue(i40)) {
            setCounterOverflowTextColor(tintTypedArrayI.getColorStateList(i40));
        }
        int i41 = R$styleable.TextInputLayout_placeholderTextColor;
        if (tintTypedArrayI.hasValue(i41)) {
            setPlaceholderTextColor(tintTypedArrayI.getColorStateList(i41));
        }
        int i42 = R$styleable.TextInputLayout_prefixTextColor;
        if (tintTypedArrayI.hasValue(i42)) {
            setPrefixTextColor(tintTypedArrayI.getColorStateList(i42));
        }
        int i43 = R$styleable.TextInputLayout_suffixTextColor;
        if (tintTypedArrayI.hasValue(i43)) {
            setSuffixTextColor(tintTypedArrayI.getColorStateList(i43));
        }
        setCounterEnabled(z9);
        setEnabled(tintTypedArrayI.getBoolean(R$styleable.TextInputLayout_android_enabled, true));
        tintTypedArrayI.recycle();
        ViewCompat.setImportantForAccessibility(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            ViewCompat.setImportantForAutofill(this, 1);
        }
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.f2728s0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f2707i.x());
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.f2706h0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.f2706h0.setImageDrawable(drawable);
    }

    public void setHint(@StringRes int i7) {
        setHint(i7 != 0 ? getResources().getText(i7) : null);
    }
}
