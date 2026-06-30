package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import v2.i;
import v2.m;
import v2.p;

/* JADX INFO: loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f1730e = {R.attr.state_checkable};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f1731f = {R.attr.state_checked};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f1732g = {R$attr.state_dragged};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f1733h = R$style.Widget_MaterialComponents_CardView;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.material.card.a f1734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1737d;

    public interface a {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private void f() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f1734a.j();
        }
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f1734a.k().getBounds());
        return rectF;
    }

    public boolean g() {
        com.google.android.material.card.a aVar = this.f1734a;
        return aVar != null && aVar.D();
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f1734a.l();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f1734a.m();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f1734a.n();
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.f1734a.o();
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.f1734a.p();
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f1734a.q();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f1734a.A().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f1734a.A().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f1734a.A().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f1734a.A().top;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.f1734a.u();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f1734a.s();
    }

    public ColorStateList getRippleColor() {
        return this.f1734a.v();
    }

    @NonNull
    public m getShapeAppearanceModel() {
        return this.f1734a.w();
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        return this.f1734a.x();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.f1734a.y();
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f1734a.z();
    }

    public boolean h() {
        return this.f1737d;
    }

    void i(int i7, int i8, int i9, int i10) {
        super.setContentPadding(i7, i8, i9, i10);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f1736c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.f(this, this.f1734a.k());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 3);
        if (g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1730e);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1731f);
        }
        if (h()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1732g);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(g());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        this.f1734a.F(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f1735b) {
            if (!this.f1734a.C()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f1734a.G(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@ColorInt int i7) {
        this.f1734a.H(ColorStateList.valueOf(i7));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f7) {
        super.setCardElevation(f7);
        this.f1734a.Z();
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        this.f1734a.I(colorStateList);
    }

    public void setCheckable(boolean z7) {
        this.f1734a.J(z7);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z7) {
        if (this.f1736c != z7) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.f1734a.K(drawable);
    }

    public void setCheckedIconMargin(@Dimension int i7) {
        this.f1734a.L(i7);
    }

    public void setCheckedIconMarginResource(@DimenRes int i7) {
        if (i7 != -1) {
            this.f1734a.L(getResources().getDimensionPixelSize(i7));
        }
    }

    public void setCheckedIconResource(@DrawableRes int i7) {
        this.f1734a.K(AppCompatResources.getDrawable(getContext(), i7));
    }

    public void setCheckedIconSize(@Dimension int i7) {
        this.f1734a.M(i7);
    }

    public void setCheckedIconSizeResource(@DimenRes int i7) {
        if (i7 != 0) {
            this.f1734a.M(getResources().getDimensionPixelSize(i7));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        this.f1734a.N(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z7) {
        super.setClickable(z7);
        com.google.android.material.card.a aVar = this.f1734a;
        if (aVar != null) {
            aVar.X();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i7, int i8, int i9, int i10) {
        this.f1734a.U(i7, i8, i9, i10);
    }

    public void setDragged(boolean z7) {
        if (this.f1737d != z7) {
            this.f1737d = z7;
            refreshDrawableState();
            f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f7) {
        super.setMaxCardElevation(f7);
        this.f1734a.b0();
    }

    public void setOnCheckedChangeListener(@Nullable a aVar) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z7) {
        super.setPreventCornerOverlap(z7);
        this.f1734a.b0();
        this.f1734a.Y();
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f7) {
        this.f1734a.P(f7);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f7) {
        super.setRadius(f7);
        this.f1734a.O(f7);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        this.f1734a.Q(colorStateList);
    }

    public void setRippleColorResource(@ColorRes int i7) {
        this.f1734a.Q(AppCompatResources.getColorStateList(getContext(), i7));
    }

    @Override // v2.p
    public void setShapeAppearanceModel(@NonNull m mVar) {
        setClipToOutline(mVar.u(getBoundsAsRectF()));
        this.f1734a.R(mVar);
    }

    public void setStrokeColor(@ColorInt int i7) {
        this.f1734a.S(ColorStateList.valueOf(i7));
    }

    public void setStrokeWidth(@Dimension int i7) {
        this.f1734a.T(i7);
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z7) {
        super.setUseCompatPadding(z7);
        this.f1734a.b0();
        this.f1734a.Y();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (g() && isEnabled()) {
            this.f1736c = !this.f1736c;
            refreshDrawableState();
            f();
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialCardViewStyle);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.f1734a.H(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f1734a.S(colorStateList);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i7) {
        int i8 = f1733h;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        this.f1736c = false;
        this.f1737d = false;
        this.f1735b = true;
        TypedArray typedArrayH = com.google.android.material.internal.m.h(getContext(), attributeSet, R$styleable.MaterialCardView, i7, i8, new int[0]);
        com.google.android.material.card.a aVar = new com.google.android.material.card.a(this, attributeSet, i7, i8);
        this.f1734a = aVar;
        aVar.H(super.getCardBackgroundColor());
        aVar.U(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        aVar.E(typedArrayH);
        typedArrayH.recycle();
    }
}
