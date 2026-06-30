package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.n;
import v2.h;
import v2.i;

/* JADX INFO: loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f1479d = R$style.Widget_MaterialComponents_Toolbar;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f1480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1482c;

    public MaterialToolbar(@NonNull Context context) {
        this(context, null);
    }

    private Pair a(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i7 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i7 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i7 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void b(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            h hVar = new h();
            hVar.a0(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            hVar.P(context);
            hVar.Z(ViewCompat.getElevation(this));
            ViewCompat.setBackground(this, hVar);
        }
    }

    private void c(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i7 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i8 = measuredWidth2 + i7;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i7, 0), Math.max(i8 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i7 += iMax;
            i8 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i8 - i7, BasicMeasure.EXACTLY), view.getMeasuredHeightAndState());
        }
        view.layout(i7, view.getTop(), i8, view.getBottom());
    }

    private void d() {
        if (this.f1481b || this.f1482c) {
            TextView textViewC = n.c(this);
            TextView textViewA = n.a(this);
            if (textViewC == null && textViewA == null) {
                return;
            }
            Pair pairA = a(textViewC, textViewA);
            if (this.f1481b && textViewC != null) {
                c(textViewC, pairA);
            }
            if (!this.f1482c || textViewA == null) {
                return;
            }
            c(textViewA, pairA);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable == null || this.f1480a == null) {
            return drawable;
        }
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(drawableWrap, this.f1480a.intValue());
        return drawableWrap;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
        d();
    }

    @Override // android.view.View
    @RequiresApi(21)
    public void setElevation(float f7) {
        super.setElevation(f7);
        i.d(this, f7);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(e(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i7) {
        this.f1480a = Integer.valueOf(i7);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z7) {
        if (this.f1482c != z7) {
            this.f1482c = z7;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z7) {
        if (this.f1481b != z7) {
            this.f1481b = z7;
            requestLayout();
        }
    }

    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = f1479d;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.MaterialToolbar, i7, i8, new int[0]);
        int i9 = R$styleable.MaterialToolbar_navigationIconTint;
        if (typedArrayH.hasValue(i9)) {
            setNavigationIconTint(typedArrayH.getColor(i9, -1));
        }
        this.f1481b = typedArrayH.getBoolean(R$styleable.MaterialToolbar_titleCentered, false);
        this.f1482c = typedArrayH.getBoolean(R$styleable.MaterialToolbar_subtitleCentered, false);
        typedArrayH.recycle();
        b(context2);
    }
}
