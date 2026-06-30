package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;

/* JADX INFO: loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f2401p = R$style.Widget_MaterialComponents_LinearProgressIndicator;

    public LinearProgressIndicator(@NonNull Context context) {
        this(context, null);
    }

    private void s() {
        setIndeterminateDrawable(h.r(getContext(), (LinearProgressIndicatorSpec) this.f2379a));
        setProgressDrawable(d.t(getContext(), (LinearProgressIndicatorSpec) this.f2379a));
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.f2379a).f2402g;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.f2379a).f2403h;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void o(int i7, boolean z7) {
        a aVar = this.f2379a;
        if (aVar != null && ((LinearProgressIndicatorSpec) aVar).f2402g == 0 && isIndeterminate()) {
            return;
        }
        super.o(i7, z7);
    }

    @Override // android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
        a aVar = this.f2379a;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) aVar;
        boolean z8 = true;
        if (((LinearProgressIndicatorSpec) aVar).f2403h != 1 && ((ViewCompat.getLayoutDirection(this) != 1 || ((LinearProgressIndicatorSpec) this.f2379a).f2403h != 2) && (ViewCompat.getLayoutDirection(this) != 0 || ((LinearProgressIndicatorSpec) this.f2379a).f2403h != 3))) {
            z8 = false;
        }
        linearProgressIndicatorSpec.f2404i = z8;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        int paddingLeft = i7 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i8 - (getPaddingTop() + getPaddingBottom());
        h indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        d progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public LinearProgressIndicatorSpec i(Context context, AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i7) {
        if (((LinearProgressIndicatorSpec) this.f2379a).f2402g == i7) {
            return;
        }
        if (q() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        a aVar = this.f2379a;
        ((LinearProgressIndicatorSpec) aVar).f2402g = i7;
        ((LinearProgressIndicatorSpec) aVar).e();
        if (i7 == 0) {
            getIndeterminateDrawable().u(new j((LinearProgressIndicatorSpec) this.f2379a));
        } else {
            getIndeterminateDrawable().u(new k(getContext(), (LinearProgressIndicatorSpec) this.f2379a));
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.f2379a).e();
    }

    public void setIndicatorDirection(int i7) {
        a aVar = this.f2379a;
        ((LinearProgressIndicatorSpec) aVar).f2403h = i7;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) aVar;
        boolean z7 = true;
        if (i7 != 1 && ((ViewCompat.getLayoutDirection(this) != 1 || ((LinearProgressIndicatorSpec) this.f2379a).f2403h != 2) && (ViewCompat.getLayoutDirection(this) != 0 || i7 != 3))) {
            z7 = false;
        }
        linearProgressIndicatorSpec.f2404i = z7;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i7) {
        super.setTrackCornerRadius(i7);
        ((LinearProgressIndicatorSpec) this.f2379a).e();
        invalidate();
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7, f2401p);
        s();
    }
}
