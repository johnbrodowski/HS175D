package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.util.Preconditions;
import com.google.android.material.R$color;
import java.util.ArrayList;
import v2.h;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
class e extends d {

    static class a extends h {
        a(m mVar) {
            super(mVar);
        }

        @Override // v2.h, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    e(FloatingActionButton floatingActionButton, u2.b bVar) {
        super(floatingActionButton, bVar);
    }

    private Animator i0(float f7, float f8) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f2110y, "elevation", f7).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f2110y, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f8).setDuration(100L));
        animatorSet.setInterpolator(d.F);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    void B() {
        e0();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    void D(int[] iArr) {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    void E(float f7, float f8, float f9) {
        int i7 = Build.VERSION.SDK_INT;
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(d.G, i0(f7, f9));
        stateListAnimator.addState(d.H, i0(f7, f8));
        stateListAnimator.addState(d.I, i0(f7, f8));
        stateListAnimator.addState(d.J, i0(f7, f8));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f2110y, "elevation", f7).setDuration(0L));
        if (i7 <= 24) {
            FloatingActionButton floatingActionButton = this.f2110y;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f2110y, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(d.F);
        stateListAnimator.addState(d.K, animatorSet);
        stateListAnimator.addState(d.L, i0(0.0f, 0.0f));
        this.f2110y.setStateListAnimator(stateListAnimator);
        if (Y()) {
            e0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    boolean J() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    void U(ColorStateList colorStateList) {
        Drawable drawable = this.f2088c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(t2.b.d(colorStateList));
        } else {
            super.U(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    boolean Y() {
        return this.f2111z.a() || !a0();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    void c0() {
    }

    c h0(int i7, ColorStateList colorStateList) {
        Context context = this.f2110y.getContext();
        c cVar = new c((m) Preconditions.checkNotNull(this.f2086a));
        cVar.e(ContextCompat.getColor(context, R$color.design_fab_stroke_top_outer_color), ContextCompat.getColor(context, R$color.design_fab_stroke_top_inner_color), ContextCompat.getColor(context, R$color.design_fab_stroke_end_inner_color), ContextCompat.getColor(context, R$color.design_fab_stroke_end_outer_color));
        cVar.d(i7);
        cVar.c(colorStateList);
        return cVar;
    }

    h j0() {
        return new a((m) Preconditions.checkNotNull(this.f2086a));
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public float m() {
        return this.f2110y.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    void r(Rect rect) {
        if (this.f2111z.a()) {
            super.r(rect);
        } else if (a0()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f2096k - this.f2110y.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    void w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i7) {
        Drawable layerDrawable;
        h hVarJ0 = j0();
        this.f2087b = hVarJ0;
        hVarJ0.setTintList(colorStateList);
        if (mode != null) {
            this.f2087b.setTintMode(mode);
        }
        this.f2087b.P(this.f2110y.getContext());
        if (i7 > 0) {
            this.f2089d = h0(i7, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) Preconditions.checkNotNull(this.f2089d), (Drawable) Preconditions.checkNotNull(this.f2087b)});
        } else {
            this.f2089d = null;
            layerDrawable = this.f2087b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(t2.b.d(colorStateList2), layerDrawable, null);
        this.f2088c = rippleDrawable;
        this.f2090e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    void z() {
    }
}
