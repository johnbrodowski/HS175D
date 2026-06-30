package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2407c = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2410f;

    protected a(Context context, AttributeSet attributeSet, int i7, int i8) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.mtrl_progress_track_thickness);
        TypedArray typedArrayH = m.h(context, attributeSet, R$styleable.BaseProgressIndicator, i7, i8, new int[0]);
        this.f2405a = s2.c.c(context, typedArrayH, R$styleable.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        this.f2406b = Math.min(s2.c.c(context, typedArrayH, R$styleable.BaseProgressIndicator_trackCornerRadius, 0), this.f2405a / 2);
        this.f2409e = typedArrayH.getInt(R$styleable.BaseProgressIndicator_showAnimationBehavior, 0);
        this.f2410f = typedArrayH.getInt(R$styleable.BaseProgressIndicator_hideAnimationBehavior, 0);
        c(context, typedArrayH);
        d(context, typedArrayH);
        typedArrayH.recycle();
    }

    private void c(Context context, TypedArray typedArray) {
        int i7 = R$styleable.BaseProgressIndicator_indicatorColor;
        if (!typedArray.hasValue(i7)) {
            this.f2407c = new int[]{l2.a.b(context, R$attr.colorPrimary, -1)};
            return;
        }
        if (typedArray.peekValue(i7).type != 1) {
            this.f2407c = new int[]{typedArray.getColor(i7, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i7, -1));
        this.f2407c = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void d(Context context, TypedArray typedArray) {
        int i7 = R$styleable.BaseProgressIndicator_trackColor;
        if (typedArray.hasValue(i7)) {
            this.f2408d = typedArray.getColor(i7, -1);
            return;
        }
        this.f2408d = this.f2407c[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f7 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f2408d = l2.a.a(this.f2408d, (int) (f7 * 255.0f));
    }

    public boolean a() {
        return this.f2410f != 0;
    }

    public boolean b() {
        return this.f2409e != 0;
    }

    abstract void e();
}
