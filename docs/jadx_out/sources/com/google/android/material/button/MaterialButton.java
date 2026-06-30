package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.q;
import java.util.Iterator;
import java.util.LinkedHashSet;
import s2.c;
import v2.i;
import v2.m;
import v2.p;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f1672n = {R.attr.state_checkable};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f1673o = {R.attr.state_checked};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f1674p = R$style.Widget_MaterialComponents_Button;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.material.button.a f1675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f1676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f1677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PorterDuff.Mode f1678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f1679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1687m;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1688a;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void d(Parcel parcel) {
            this.f1688a = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f1688a ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            d(parcel);
        }
    }

    public interface a {
        void a(MaterialButton materialButton, boolean z7);
    }

    interface b {
        void a(MaterialButton materialButton, boolean z7);
    }

    public MaterialButton(@NonNull Context context) {
        this(context, null);
    }

    private boolean c() {
        int i7 = this.f1687m;
        return i7 == 3 || i7 == 4;
    }

    private boolean d() {
        int i7 = this.f1687m;
        return i7 == 1 || i7 == 2;
    }

    private boolean e() {
        int i7 = this.f1687m;
        return i7 == 16 || i7 == 32;
    }

    private boolean f() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    private boolean g() {
        com.google.android.material.button.a aVar = this.f1675a;
        return (aVar == null || aVar.o()) ? false : true;
    }

    @NonNull
    private String getA11yClassName() {
        return (b() ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    private void i() {
        if (d()) {
            TextViewCompat.setCompoundDrawablesRelative(this, this.f1680f, null, null, null);
        } else if (c()) {
            TextViewCompat.setCompoundDrawablesRelative(this, null, null, this.f1680f, null);
        } else if (e()) {
            TextViewCompat.setCompoundDrawablesRelative(this, null, this.f1680f, null, null);
        }
    }

    private void j(boolean z7) {
        Drawable drawable = this.f1680f;
        if (drawable != null) {
            Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
            this.f1680f = drawableMutate;
            DrawableCompat.setTintList(drawableMutate, this.f1679e);
            PorterDuff.Mode mode = this.f1678d;
            if (mode != null) {
                DrawableCompat.setTintMode(this.f1680f, mode);
            }
            int intrinsicWidth = this.f1681g;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f1680f.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f1681g;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f1680f.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f1680f;
            int i7 = this.f1682h;
            int i8 = this.f1683i;
            drawable2.setBounds(i7, i8, intrinsicWidth + i7, intrinsicHeight + i8);
        }
        if (z7) {
            i();
            return;
        }
        Drawable[] compoundDrawablesRelative = TextViewCompat.getCompoundDrawablesRelative(this);
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((!d() || drawable3 == this.f1680f) && ((!c() || drawable5 == this.f1680f) && (!e() || drawable4 == this.f1680f))) {
            return;
        }
        i();
    }

    private void k(int i7, int i8) {
        if (this.f1680f == null || getLayout() == null) {
            return;
        }
        if (!d() && !c()) {
            if (e()) {
                this.f1682h = 0;
                if (this.f1687m == 16) {
                    this.f1683i = 0;
                    j(false);
                    return;
                }
                int intrinsicHeight = this.f1681g;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f1680f.getIntrinsicHeight();
                }
                int textHeight = (((((i8 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f1684j) - getPaddingBottom()) / 2;
                if (this.f1683i != textHeight) {
                    this.f1683i = textHeight;
                    j(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f1683i = 0;
        int i9 = this.f1687m;
        if (i9 == 1 || i9 == 3) {
            this.f1682h = 0;
            j(false);
            return;
        }
        int intrinsicWidth = this.f1681g;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f1680f.getIntrinsicWidth();
        }
        int textWidth = (((((i7 - getTextWidth()) - ViewCompat.getPaddingEnd(this)) - intrinsicWidth) - this.f1684j) - ViewCompat.getPaddingStart(this)) / 2;
        if (f() != (this.f1687m == 4)) {
            textWidth = -textWidth;
        }
        if (this.f1682h != textWidth) {
            this.f1682h = textWidth;
            j(false);
        }
    }

    public void a(a aVar) {
        this.f1676b.add(aVar);
    }

    public boolean b() {
        com.google.android.material.button.a aVar = this.f1675a;
        return aVar != null && aVar.p();
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Px
    public int getCornerRadius() {
        if (g()) {
            return this.f1675a.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f1680f;
    }

    public int getIconGravity() {
        return this.f1687m;
    }

    @Px
    public int getIconPadding() {
        return this.f1684j;
    }

    @Px
    public int getIconSize() {
        return this.f1681g;
    }

    public ColorStateList getIconTint() {
        return this.f1679e;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f1678d;
    }

    @Dimension
    public int getInsetBottom() {
        return this.f1675a.c();
    }

    @Dimension
    public int getInsetTop() {
        return this.f1675a.d();
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (g()) {
            return this.f1675a.h();
        }
        return null;
    }

    @NonNull
    public m getShapeAppearanceModel() {
        if (g()) {
            return this.f1675a.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (g()) {
            return this.f1675a.j();
        }
        return null;
    }

    @Px
    public int getStrokeWidth() {
        if (g()) {
            return this.f1675a.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ColorStateList getSupportBackgroundTintList() {
        return g() ? this.f1675a.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return g() ? this.f1675a.m() : super.getSupportBackgroundTintMode();
    }

    public void h(a aVar) {
        this.f1676b.remove(aVar);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f1685k;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            i.f(this, this.f1675a.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        if (b()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1672n);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1673o);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(b());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.f1688a);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1688a = this.f1685k;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        k(i7, i8);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        super.onTextChanged(charSequence, i7, i8, i9);
        k(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i7) {
        if (g()) {
            this.f1675a.r(i7);
        } else {
            super.setBackgroundColor(i7);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!g()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f1675a.s();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@DrawableRes int i7) {
        setBackgroundDrawable(i7 != 0 ? AppCompatResources.getDrawable(getContext(), i7) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z7) {
        if (g()) {
            this.f1675a.t(z7);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z7) {
        if (b() && isEnabled() && this.f1685k != z7) {
            this.f1685k = z7;
            refreshDrawableState();
            if (this.f1686l) {
                return;
            }
            this.f1686l = true;
            Iterator it = this.f1676b.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(this, this.f1685k);
            }
            this.f1686l = false;
        }
    }

    public void setCornerRadius(@Px int i7) {
        if (g()) {
            this.f1675a.u(i7);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i7) {
        if (g()) {
            setCornerRadius(getResources().getDimensionPixelSize(i7));
        }
    }

    @Override // android.view.View
    @RequiresApi(21)
    public void setElevation(float f7) {
        super.setElevation(f7);
        if (g()) {
            this.f1675a.f().Z(f7);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.f1680f != drawable) {
            this.f1680f = drawable;
            j(true);
            k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i7) {
        if (this.f1687m != i7) {
            this.f1687m = i7;
            k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@Px int i7) {
        if (this.f1684j != i7) {
            this.f1684j = i7;
            setCompoundDrawablePadding(i7);
        }
    }

    public void setIconResource(@DrawableRes int i7) {
        setIcon(i7 != 0 ? AppCompatResources.getDrawable(getContext(), i7) : null);
    }

    public void setIconSize(@Px int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f1681g != i7) {
            this.f1681g = i7;
            j(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f1679e != colorStateList) {
            this.f1679e = colorStateList;
            j(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f1678d != mode) {
            this.f1678d = mode;
            j(false);
        }
    }

    public void setIconTintResource(@ColorRes int i7) {
        setIconTint(AppCompatResources.getColorStateList(getContext(), i7));
    }

    public void setInsetBottom(@Dimension int i7) {
        this.f1675a.v(i7);
    }

    public void setInsetTop(@Dimension int i7) {
        this.f1675a.w(i7);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(@Nullable b bVar) {
        this.f1677c = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z7) {
        b bVar = this.f1677c;
        if (bVar != null) {
            bVar.a(this, z7);
        }
        super.setPressed(z7);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (g()) {
            this.f1675a.x(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i7) {
        if (g()) {
            setRippleColor(AppCompatResources.getColorStateList(getContext(), i7));
        }
    }

    @Override // v2.p
    public void setShapeAppearanceModel(@NonNull m mVar) {
        if (!g()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f1675a.y(mVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z7) {
        if (g()) {
            this.f1675a.z(z7);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (g()) {
            this.f1675a.A(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i7) {
        if (g()) {
            setStrokeColor(AppCompatResources.getColorStateList(getContext(), i7));
        }
    }

    public void setStrokeWidth(@Px int i7) {
        if (g()) {
            this.f1675a.B(i7);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i7) {
        if (g()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i7));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (g()) {
            this.f1675a.C(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (g()) {
            this.f1675a.D(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f1685k);
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = f1674p;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        this.f1676b = new LinkedHashSet();
        this.f1685k = false;
        this.f1686l = false;
        Context context2 = getContext();
        TypedArray typedArrayH = com.google.android.material.internal.m.h(context2, attributeSet, R$styleable.MaterialButton, i7, i8, new int[0]);
        this.f1684j = typedArrayH.getDimensionPixelSize(R$styleable.MaterialButton_iconPadding, 0);
        this.f1678d = q.i(typedArrayH.getInt(R$styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f1679e = c.a(getContext(), typedArrayH, R$styleable.MaterialButton_iconTint);
        this.f1680f = c.d(getContext(), typedArrayH, R$styleable.MaterialButton_icon);
        this.f1687m = typedArrayH.getInteger(R$styleable.MaterialButton_iconGravity, 1);
        this.f1681g = typedArrayH.getDimensionPixelSize(R$styleable.MaterialButton_iconSize, 0);
        com.google.android.material.button.a aVar = new com.google.android.material.button.a(this, m.e(context2, attributeSet, i7, i8).m());
        this.f1675a = aVar;
        aVar.q(typedArrayH);
        typedArrayH.recycle();
        setCompoundDrawablePadding(this.f1684j);
        j(this.f1680f != null);
    }
}
