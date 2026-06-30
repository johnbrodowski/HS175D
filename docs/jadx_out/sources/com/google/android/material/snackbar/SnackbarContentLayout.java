package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SnackbarContentLayout extends LinearLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f2595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f2596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2598d;

    public SnackbarContentLayout(@NonNull Context context) {
        this(context, null);
    }

    private static void d(View view, int i7, int i8) {
        if (ViewCompat.isPaddingRelative(view)) {
            ViewCompat.setPaddingRelative(view, ViewCompat.getPaddingStart(view), i7, ViewCompat.getPaddingEnd(view), i8);
        } else {
            view.setPadding(view.getPaddingLeft(), i7, view.getPaddingRight(), i8);
        }
    }

    private boolean e(int i7, int i8, int i9) {
        boolean z7;
        if (i7 != getOrientation()) {
            setOrientation(i7);
            z7 = true;
        } else {
            z7 = false;
        }
        if (this.f2595a.getPaddingTop() == i8 && this.f2595a.getPaddingBottom() == i9) {
            return z7;
        }
        d(this.f2595a, i8, i9);
        return true;
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int i7, int i8) {
        this.f2595a.setAlpha(0.0f);
        long j7 = i8;
        long j8 = i7;
        this.f2595a.animate().alpha(1.0f).setDuration(j7).setStartDelay(j8).start();
        if (this.f2596b.getVisibility() == 0) {
            this.f2596b.setAlpha(0.0f);
            this.f2596b.animate().alpha(1.0f).setDuration(j7).setStartDelay(j8).start();
        }
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int i7, int i8) {
        this.f2595a.setAlpha(1.0f);
        long j7 = i8;
        long j8 = i7;
        this.f2595a.animate().alpha(0.0f).setDuration(j7).setStartDelay(j8).start();
        if (this.f2596b.getVisibility() == 0) {
            this.f2596b.setAlpha(1.0f);
            this.f2596b.animate().alpha(0.0f).setDuration(j7).setStartDelay(j8).start();
        }
    }

    void c(float f7) {
        if (f7 != 1.0f) {
            this.f2596b.setTextColor(l2.a.h(l2.a.d(this, R$attr.colorSurface), this.f2596b.getCurrentTextColor(), f7));
        }
    }

    public Button getActionView() {
        return this.f2596b;
    }

    public TextView getMessageView() {
        return this.f2595a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f2595a = (TextView) findViewById(R$id.snackbar_text);
        this.f2596b = (Button) findViewById(R$id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        if (this.f2597c > 0) {
            int measuredWidth = getMeasuredWidth();
            int i9 = this.f2597c;
            if (measuredWidth > i9) {
                i7 = View.MeasureSpec.makeMeasureSpec(i9, BasicMeasure.EXACTLY);
                super.onMeasure(i7, i8);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical);
        boolean z7 = this.f2595a.getLayout().getLineCount() > 1;
        if (!z7 || this.f2598d <= 0 || this.f2596b.getMeasuredWidth() <= this.f2598d) {
            if (!z7) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!e(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!e(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i7, i8);
    }

    public void setMaxInlineActionWidth(int i7) {
        this.f2598d = i7;
    }

    public SnackbarContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SnackbarLayout);
        this.f2597c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_android_maxWidth, -1);
        this.f2598d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_maxActionInlineWidth, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
