package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class LinearProgressIndicatorSpec extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f2404i;

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.linearProgressIndicatorStyle);
    }

    @Override // com.google.android.material.progressindicator.a
    void e() {
        if (this.f2402g == 0) {
            if (this.f2406b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f2407c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        this(context, attributeSet, i7, LinearProgressIndicator.f2401p);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        TypedArray typedArrayH = m.h(context, attributeSet, R$styleable.LinearProgressIndicator, R$attr.linearProgressIndicatorStyle, LinearProgressIndicator.f2401p, new int[0]);
        this.f2402g = typedArrayH.getInt(R$styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.f2403h = typedArrayH.getInt(R$styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
        typedArrayH.recycle();
        e();
        this.f2404i = this.f2403h == 1;
    }
}
