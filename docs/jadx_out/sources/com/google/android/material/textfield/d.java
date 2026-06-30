package com.google.android.material.textfield;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
class d extends com.google.android.material.textfield.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final boolean f2772q = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextWatcher f2773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View.OnFocusChangeListener f2774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextInputLayout.e f2775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TextInputLayout.f f2776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout.g f2777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private StateListDrawable f2781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private v2.h f2782m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AccessibilityManager f2783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ValueAnimator f2784o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f2785p;

    class a extends com.google.android.material.internal.l {

        /* JADX INFO: renamed from: com.google.android.material.textfield.d$a$a, reason: collision with other inner class name */
        class RunnableC0030a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f2787a;

            RunnableC0030a(AutoCompleteTextView autoCompleteTextView) {
                this.f2787a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f2787a.isPopupShowing();
                d.this.E(zIsPopupShowing);
                d.this.f2778i = zIsPopupShowing;
            }
        }

        a() {
        }

        @Override // com.google.android.material.internal.l, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView autoCompleteTextViewY = d.y(d.this.f2801a.getEditText());
            if (d.this.f2783n.isTouchExplorationEnabled() && d.D(autoCompleteTextViewY) && !d.this.f2803c.hasFocus()) {
                autoCompleteTextViewY.dismissDropDown();
            }
            autoCompleteTextViewY.post(new RunnableC0030a(autoCompleteTextViewY));
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            d.this.f2803c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class c implements View.OnFocusChangeListener {
        c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z7) {
            d.this.f2801a.setEndIconActivated(z7);
            if (z7) {
                return;
            }
            d.this.E(false);
            d.this.f2778i = false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.d$d, reason: collision with other inner class name */
    class C0031d extends TextInputLayout.e {
        C0031d(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            if (!d.D(d.this.f2801a.getEditText())) {
                accessibilityNodeInfoCompat.setClassName(Spinner.class.getName());
            }
            if (accessibilityNodeInfoCompat.isShowingHintText()) {
                accessibilityNodeInfoCompat.setHintText(null);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            AutoCompleteTextView autoCompleteTextViewY = d.y(d.this.f2801a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && d.this.f2783n.isTouchExplorationEnabled() && !d.D(d.this.f2801a.getEditText())) {
                d.this.H(autoCompleteTextViewY);
            }
        }
    }

    class e implements TextInputLayout.f {
        e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            AutoCompleteTextView autoCompleteTextViewY = d.y(textInputLayout.getEditText());
            d.this.F(autoCompleteTextViewY);
            d.this.v(autoCompleteTextViewY);
            d.this.G(autoCompleteTextViewY);
            autoCompleteTextViewY.setThreshold(0);
            autoCompleteTextViewY.removeTextChangedListener(d.this.f2773d);
            autoCompleteTextViewY.addTextChangedListener(d.this.f2773d);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!d.D(autoCompleteTextViewY)) {
                ViewCompat.setImportantForAccessibility(d.this.f2803c, 2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(d.this.f2775f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    class f implements TextInputLayout.g {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f2794a;

            a(AutoCompleteTextView autoCompleteTextView) {
                this.f2794a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2794a.removeTextChangedListener(d.this.f2773d);
            }
        }

        f() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i7) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i7 != 3) {
                return;
            }
            autoCompleteTextView.post(new a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == d.this.f2774e) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            if (d.f2772q) {
                autoCompleteTextView.setOnDismissListener(null);
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.H((AutoCompleteTextView) d.this.f2801a.getEditText());
        }
    }

    class h implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AutoCompleteTextView f2797a;

        h(AutoCompleteTextView autoCompleteTextView) {
            this.f2797a = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (d.this.C()) {
                    d.this.f2778i = false;
                }
                d.this.H(this.f2797a);
            }
            return false;
        }
    }

    class i implements AutoCompleteTextView.OnDismissListener {
        i() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            d.this.f2778i = true;
            d.this.f2780k = System.currentTimeMillis();
            d.this.E(false);
        }
    }

    class j extends AnimatorListenerAdapter {
        j() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d dVar = d.this;
            dVar.f2803c.setChecked(dVar.f2779j);
            d.this.f2785p.start();
        }
    }

    d(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2773d = new a();
        this.f2774e = new c();
        this.f2775f = new C0031d(this.f2801a);
        this.f2776g = new e();
        this.f2777h = new f();
        this.f2778i = false;
        this.f2779j = false;
        this.f2780k = Long.MAX_VALUE;
    }

    private v2.h A(float f7, float f8, float f9, int i7) {
        v2.m mVarM = v2.m.a().E(f7).I(f7).v(f8).z(f8).m();
        v2.h hVarM = v2.h.m(this.f2802b, f9);
        hVarM.setShapeAppearanceModel(mVarM);
        hVarM.c0(0, i7, 0, i7);
        return hVarM;
    }

    private void B() {
        this.f2785p = z(67, 0.0f, 1.0f);
        ValueAnimator valueAnimatorZ = z(50, 1.0f, 0.0f);
        this.f2784o = valueAnimatorZ;
        valueAnimatorZ.addListener(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f2780k;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean D(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(boolean z7) {
        if (this.f2779j != z7) {
            this.f2779j = z7;
            this.f2785p.cancel();
            this.f2784o.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(AutoCompleteTextView autoCompleteTextView) {
        if (f2772q) {
            int boxBackgroundMode = this.f2801a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.f2782m);
            } else if (boxBackgroundMode == 1) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.f2781l);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new h(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(this.f2774e);
        if (f2772q) {
            autoCompleteTextView.setOnDismissListener(new i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (C()) {
            this.f2778i = false;
        }
        if (this.f2778i) {
            this.f2778i = false;
            return;
        }
        if (f2772q) {
            E(!this.f2779j);
        } else {
            this.f2779j = !this.f2779j;
            this.f2803c.toggle();
        }
        if (!this.f2779j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(AutoCompleteTextView autoCompleteTextView) {
        if (D(autoCompleteTextView)) {
            return;
        }
        int boxBackgroundMode = this.f2801a.getBoxBackgroundMode();
        v2.h boxBackground = this.f2801a.getBoxBackground();
        int iD = l2.a.d(autoCompleteTextView, R$attr.colorControlHighlight);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode == 2) {
            x(autoCompleteTextView, iD, iArr, boxBackground);
        } else if (boxBackgroundMode == 1) {
            w(autoCompleteTextView, iD, iArr, boxBackground);
        }
    }

    private void w(AutoCompleteTextView autoCompleteTextView, int i7, int[][] iArr, v2.h hVar) {
        int boxBackgroundColor = this.f2801a.getBoxBackgroundColor();
        int[] iArr2 = {l2.a.h(i7, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f2772q) {
            ViewCompat.setBackground(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), hVar, hVar));
            return;
        }
        v2.h hVar2 = new v2.h(hVar.D());
        hVar2.a0(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{hVar, hVar2});
        int paddingStart = ViewCompat.getPaddingStart(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int paddingEnd = ViewCompat.getPaddingEnd(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        ViewCompat.setBackground(autoCompleteTextView, layerDrawable);
        ViewCompat.setPaddingRelative(autoCompleteTextView, paddingStart, paddingTop, paddingEnd, paddingBottom);
    }

    private void x(AutoCompleteTextView autoCompleteTextView, int i7, int[][] iArr, v2.h hVar) {
        LayerDrawable layerDrawable;
        int iD = l2.a.d(autoCompleteTextView, R$attr.colorSurface);
        v2.h hVar2 = new v2.h(hVar.D());
        int iH = l2.a.h(i7, iD, 0.1f);
        hVar2.a0(new ColorStateList(iArr, new int[]{iH, 0}));
        if (f2772q) {
            hVar2.setTint(iD);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iH, iD});
            v2.h hVar3 = new v2.h(hVar.D());
            hVar3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, hVar2, hVar3), hVar});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{hVar2, hVar});
        }
        ViewCompat.setBackground(autoCompleteTextView, layerDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AutoCompleteTextView y(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator z(int i7, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(j2.a.f8600a);
        valueAnimatorOfFloat.setDuration(i7);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.textfield.e
    void a() {
        float dimensionPixelOffset = this.f2802b.getResources().getDimensionPixelOffset(R$dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f2802b.getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f2802b.getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        v2.h hVarA = A(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        v2.h hVarA2 = A(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f2782m = hVarA;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f2781l = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, hVarA);
        this.f2781l.addState(new int[0], hVarA2);
        this.f2801a.setEndIconDrawable(AppCompatResources.getDrawable(this.f2802b, f2772q ? R$drawable.mtrl_dropdown_arrow : R$drawable.mtrl_ic_arrow_drop_down));
        TextInputLayout textInputLayout = this.f2801a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R$string.exposed_dropdown_menu_content_description));
        this.f2801a.setEndIconOnClickListener(new g());
        this.f2801a.e(this.f2776g);
        this.f2801a.f(this.f2777h);
        B();
        this.f2783n = (AccessibilityManager) this.f2802b.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.e
    boolean b(int i7) {
        return i7 != 0;
    }

    @Override // com.google.android.material.textfield.e
    boolean d() {
        return true;
    }
}
