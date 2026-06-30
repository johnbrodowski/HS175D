package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextInputLayout f2805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f2806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FrameLayout f2808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animator f2809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f2810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f2813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f2815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CharSequence f2816m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f2818o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f2819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f2821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2822s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f2823t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Typeface f2824u;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f2826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f2827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f2828d;

        a(int i7, TextView textView, int i8, TextView textView2) {
            this.f2825a = i7;
            this.f2826b = textView;
            this.f2827c = i8;
            this.f2828d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f2811h = this.f2825a;
            f.this.f2809f = null;
            TextView textView = this.f2826b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f2827c == 1 && f.this.f2815l != null) {
                    f.this.f2815l.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f2828d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f2828d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f2828d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public f(TextInputLayout textInputLayout) {
        this.f2804a = textInputLayout.getContext();
        this.f2805b = textInputLayout;
        this.f2810g = r0.getResources().getDimensionPixelSize(R$dimen.design_textinput_caption_translate_y);
    }

    private void A(int i7, int i8) {
        TextView textViewL;
        TextView textViewL2;
        if (i7 == i8) {
            return;
        }
        if (i8 != 0 && (textViewL2 = l(i8)) != null) {
            textViewL2.setVisibility(0);
            textViewL2.setAlpha(1.0f);
        }
        if (i7 != 0 && (textViewL = l(i7)) != null) {
            textViewL.setVisibility(4);
            if (i7 == 1) {
                textViewL.setText((CharSequence) null);
            }
        }
        this.f2811h = i8;
    }

    private void I(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void K(ViewGroup viewGroup, int i7) {
        if (i7 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean L(TextView textView, CharSequence charSequence) {
        return ViewCompat.isLaidOut(this.f2805b) && this.f2805b.isEnabled() && !(this.f2812i == this.f2811h && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    private void O(int i7, int i8, boolean z7) {
        if (i7 == i8) {
            return;
        }
        if (z7) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f2809f = animatorSet;
            ArrayList arrayList = new ArrayList();
            h(arrayList, this.f2820q, this.f2821r, 2, i7, i8);
            h(arrayList, this.f2814k, this.f2815l, 1, i7, i8);
            j2.b.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i8, l(i7), i7, l(i8)));
            animatorSet.start();
        } else {
            A(i7, i8);
        }
        this.f2805b.s0();
        this.f2805b.v0(z7);
        this.f2805b.F0();
    }

    private boolean f() {
        return (this.f2806c == null || this.f2805b.getEditText() == null) ? false : true;
    }

    private void h(List list, boolean z7, TextView textView, int i7, int i8, int i9) {
        if (textView == null || !z7) {
            return;
        }
        if (i7 == i9 || i7 == i8) {
            list.add(i(textView, i9 == i7));
            if (i9 == i7) {
                list.add(j(textView));
            }
        }
    }

    private ObjectAnimator i(TextView textView, boolean z7) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z7 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(j2.a.f8600a);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator j(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f2810g, 0.0f);
        objectAnimatorOfFloat.setDuration(217L);
        objectAnimatorOfFloat.setInterpolator(j2.a.f8603d);
        return objectAnimatorOfFloat;
    }

    private TextView l(int i7) {
        if (i7 == 1) {
            return this.f2815l;
        }
        if (i7 != 2) {
            return null;
        }
        return this.f2821r;
    }

    private int s(boolean z7, int i7, int i8) {
        return z7 ? this.f2804a.getResources().getDimensionPixelSize(i7) : i8;
    }

    private boolean v(int i7) {
        return (i7 != 1 || this.f2815l == null || TextUtils.isEmpty(this.f2813j)) ? false : true;
    }

    void B(CharSequence charSequence) {
        this.f2816m = charSequence;
        TextView textView = this.f2815l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void C(boolean z7) {
        if (this.f2814k == z7) {
            return;
        }
        g();
        if (z7) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f2804a);
            this.f2815l = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_error);
            this.f2815l.setTextAlignment(5);
            Typeface typeface = this.f2824u;
            if (typeface != null) {
                this.f2815l.setTypeface(typeface);
            }
            D(this.f2817n);
            E(this.f2818o);
            B(this.f2816m);
            this.f2815l.setVisibility(4);
            ViewCompat.setAccessibilityLiveRegion(this.f2815l, 1);
            d(this.f2815l, 0);
        } else {
            t();
            z(this.f2815l, 0);
            this.f2815l = null;
            this.f2805b.s0();
            this.f2805b.F0();
        }
        this.f2814k = z7;
    }

    void D(int i7) {
        this.f2817n = i7;
        TextView textView = this.f2815l;
        if (textView != null) {
            this.f2805b.e0(textView, i7);
        }
    }

    void E(ColorStateList colorStateList) {
        this.f2818o = colorStateList;
        TextView textView = this.f2815l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void F(int i7) {
        this.f2822s = i7;
        TextView textView = this.f2821r;
        if (textView != null) {
            TextViewCompat.setTextAppearance(textView, i7);
        }
    }

    void G(boolean z7) {
        if (this.f2820q == z7) {
            return;
        }
        g();
        if (z7) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f2804a);
            this.f2821r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_helper_text);
            this.f2821r.setTextAlignment(5);
            Typeface typeface = this.f2824u;
            if (typeface != null) {
                this.f2821r.setTypeface(typeface);
            }
            this.f2821r.setVisibility(4);
            ViewCompat.setAccessibilityLiveRegion(this.f2821r, 1);
            F(this.f2822s);
            H(this.f2823t);
            d(this.f2821r, 1);
        } else {
            u();
            z(this.f2821r, 1);
            this.f2821r = null;
            this.f2805b.s0();
            this.f2805b.F0();
        }
        this.f2820q = z7;
    }

    void H(ColorStateList colorStateList) {
        this.f2823t = colorStateList;
        TextView textView = this.f2821r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void J(Typeface typeface) {
        if (typeface != this.f2824u) {
            this.f2824u = typeface;
            I(this.f2815l, typeface);
            I(this.f2821r, typeface);
        }
    }

    void M(CharSequence charSequence) {
        g();
        this.f2813j = charSequence;
        this.f2815l.setText(charSequence);
        int i7 = this.f2811h;
        if (i7 != 1) {
            this.f2812i = 1;
        }
        O(i7, this.f2812i, L(this.f2815l, charSequence));
    }

    void N(CharSequence charSequence) {
        g();
        this.f2819p = charSequence;
        this.f2821r.setText(charSequence);
        int i7 = this.f2811h;
        if (i7 != 2) {
            this.f2812i = 2;
        }
        O(i7, this.f2812i, L(this.f2821r, charSequence));
    }

    void d(TextView textView, int i7) {
        if (this.f2806c == null && this.f2808e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f2804a);
            this.f2806c = linearLayout;
            linearLayout.setOrientation(0);
            this.f2805b.addView(this.f2806c, -1, -2);
            this.f2808e = new FrameLayout(this.f2804a);
            this.f2806c.addView(this.f2808e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f2805b.getEditText() != null) {
                e();
            }
        }
        if (w(i7)) {
            this.f2808e.setVisibility(0);
            this.f2808e.addView(textView);
        } else {
            this.f2806c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f2806c.setVisibility(0);
        this.f2807d++;
    }

    void e() {
        if (f()) {
            EditText editText = this.f2805b.getEditText();
            boolean zG = s2.c.g(this.f2804a);
            LinearLayout linearLayout = this.f2806c;
            int i7 = R$dimen.material_helper_text_font_1_3_padding_horizontal;
            ViewCompat.setPaddingRelative(linearLayout, s(zG, i7, ViewCompat.getPaddingStart(editText)), s(zG, R$dimen.material_helper_text_font_1_3_padding_top, this.f2804a.getResources().getDimensionPixelSize(R$dimen.material_helper_text_default_padding_top)), s(zG, i7, ViewCompat.getPaddingEnd(editText)), 0);
        }
    }

    void g() {
        Animator animator = this.f2809f;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean k() {
        return v(this.f2812i);
    }

    CharSequence m() {
        return this.f2816m;
    }

    CharSequence n() {
        return this.f2813j;
    }

    int o() {
        TextView textView = this.f2815l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList p() {
        TextView textView = this.f2815l;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence q() {
        return this.f2819p;
    }

    int r() {
        TextView textView = this.f2821r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void t() {
        this.f2813j = null;
        g();
        if (this.f2811h == 1) {
            if (!this.f2820q || TextUtils.isEmpty(this.f2819p)) {
                this.f2812i = 0;
            } else {
                this.f2812i = 2;
            }
        }
        O(this.f2811h, this.f2812i, L(this.f2815l, null));
    }

    void u() {
        g();
        int i7 = this.f2811h;
        if (i7 == 2) {
            this.f2812i = 0;
        }
        O(i7, this.f2812i, L(this.f2821r, null));
    }

    boolean w(int i7) {
        return i7 == 0 || i7 == 1;
    }

    boolean x() {
        return this.f2814k;
    }

    boolean y() {
        return this.f2820q;
    }

    void z(TextView textView, int i7) {
        FrameLayout frameLayout;
        if (this.f2806c == null) {
            return;
        }
        if (!w(i7) || (frameLayout = this.f2808e) == null) {
            this.f2806c.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i8 = this.f2807d - 1;
        this.f2807d = i8;
        K(this.f2806c, i8);
    }
}
