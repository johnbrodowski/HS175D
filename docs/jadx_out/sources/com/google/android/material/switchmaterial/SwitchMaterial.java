package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.q;
import o2.a;

/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2609e = R$style.Widget_MaterialComponents_CompoundButton_Switch;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[][] f2610f = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f2612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorStateList f2613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2614d;

    public SwitchMaterial(@NonNull Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.f2612b == null) {
            int iD = l2.a.d(this, R$attr.colorSurface);
            int iD2 = l2.a.d(this, R$attr.colorControlActivated);
            float dimension = getResources().getDimension(R$dimen.mtrl_switch_thumb_elevation);
            if (this.f2611a.e()) {
                dimension += q.g(this);
            }
            int iC = this.f2611a.c(iD, dimension);
            int[][] iArr = f2610f;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = l2.a.h(iD, iD2, 1.0f);
            iArr2[1] = iC;
            iArr2[2] = l2.a.h(iD, iD2, 0.38f);
            iArr2[3] = iC;
            this.f2612b = new ColorStateList(iArr, iArr2);
        }
        return this.f2612b;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f2613c == null) {
            int[][] iArr = f2610f;
            int[] iArr2 = new int[iArr.length];
            int iD = l2.a.d(this, R$attr.colorSurface);
            int iD2 = l2.a.d(this, R$attr.colorControlActivated);
            int iD3 = l2.a.d(this, R$attr.colorOnSurface);
            iArr2[0] = l2.a.h(iD, iD2, 0.54f);
            iArr2[1] = l2.a.h(iD, iD3, 0.32f);
            iArr2[2] = l2.a.h(iD, iD2, 0.12f);
            iArr2[3] = l2.a.h(iD, iD3, 0.12f);
            this.f2613c = new ColorStateList(iArr, iArr2);
        }
        return this.f2613c;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2614d && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f2614d && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z7) {
        this.f2614d = z7;
        if (z7) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = f2609e;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        Context context2 = getContext();
        this.f2611a = new a(context2);
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.SwitchMaterial, i7, i8, new int[0]);
        this.f2614d = typedArrayH.getBoolean(R$styleable.SwitchMaterial_useMaterialThemeColors, false);
        typedArrayH.recycle();
    }
}
