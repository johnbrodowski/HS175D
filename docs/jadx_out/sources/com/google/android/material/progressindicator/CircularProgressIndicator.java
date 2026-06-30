package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;

/* JADX INFO: loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f2397p = R$style.Widget_MaterialComponents_CircularProgressIndicator;

    public CircularProgressIndicator(@NonNull Context context) {
        this(context, null);
    }

    private void s() {
        setIndeterminateDrawable(h.q(getContext(), (CircularProgressIndicatorSpec) this.f2379a));
        setProgressDrawable(d.s(getContext(), (CircularProgressIndicatorSpec) this.f2379a));
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.f2379a).f2400i;
    }

    @Px
    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.f2379a).f2399h;
    }

    @Px
    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.f2379a).f2398g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicatorSpec i(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndicatorDirection(int i7) {
        ((CircularProgressIndicatorSpec) this.f2379a).f2400i = i7;
        invalidate();
    }

    public void setIndicatorInset(@Px int i7) {
        a aVar = this.f2379a;
        if (((CircularProgressIndicatorSpec) aVar).f2399h != i7) {
            ((CircularProgressIndicatorSpec) aVar).f2399h = i7;
            invalidate();
        }
    }

    public void setIndicatorSize(@Px int i7) {
        int iMax = Math.max(i7, getTrackThickness() * 2);
        a aVar = this.f2379a;
        if (((CircularProgressIndicatorSpec) aVar).f2398g != iMax) {
            ((CircularProgressIndicatorSpec) aVar).f2398g = iMax;
            ((CircularProgressIndicatorSpec) aVar).e();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i7) {
        super.setTrackThickness(i7);
        ((CircularProgressIndicatorSpec) this.f2379a).e();
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7, f2397p);
        s();
    }
}
