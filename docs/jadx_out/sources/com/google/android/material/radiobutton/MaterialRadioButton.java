package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import l2.a;
import s2.c;

/* JADX INFO: loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2483c = R$style.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f2484d = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ColorStateList f2485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2486b;

    public MaterialRadioButton(@NonNull Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2485a == null) {
            int iD = a.d(this, R$attr.colorControlActivated);
            int iD2 = a.d(this, R$attr.colorOnSurface);
            int iD3 = a.d(this, R$attr.colorSurface);
            int[][] iArr = f2484d;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = a.h(iD3, iD, 1.0f);
            iArr2[1] = a.h(iD3, iD2, 0.54f);
            iArr2[2] = a.h(iD3, iD2, 0.38f);
            iArr2[3] = a.h(iD3, iD2, 0.38f);
            this.f2485a = new ColorStateList(iArr, iArr2);
        }
        return this.f2485a;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2486b && CompoundButtonCompat.getButtonTintList(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z7) {
        this.f2486b = z7;
        if (z7) {
            CompoundButtonCompat.setButtonTintList(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.setButtonTintList(this, null);
        }
    }

    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = f2483c;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.MaterialRadioButton, i7, i8, new int[0]);
        int i9 = R$styleable.MaterialRadioButton_buttonTint;
        if (typedArrayH.hasValue(i9)) {
            CompoundButtonCompat.setButtonTintList(this, c.a(context2, typedArrayH, i9));
        }
        this.f2486b = typedArrayH.getBoolean(R$styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayH.recycle();
    }
}
