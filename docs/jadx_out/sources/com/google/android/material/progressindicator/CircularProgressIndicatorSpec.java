package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class CircularProgressIndicatorSpec extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2400i;

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.circularProgressIndicatorStyle);
    }

    @Override // com.google.android.material.progressindicator.a
    void e() {
    }

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        this(context, attributeSet, i7, CircularProgressIndicator.f2397p);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.mtrl_progress_circular_inset_medium);
        TypedArray typedArrayH = m.h(context, attributeSet, R$styleable.CircularProgressIndicator, i7, i8, new int[0]);
        this.f2398g = Math.max(s2.c.c(context, typedArrayH, R$styleable.CircularProgressIndicator_indicatorSize, dimensionPixelSize), this.f2405a * 2);
        this.f2399h = s2.c.c(context, typedArrayH, R$styleable.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        this.f2400i = typedArrayH.getInt(R$styleable.CircularProgressIndicator_indicatorDirectionCircular, 0);
        typedArrayH.recycle();
        e();
    }
}
