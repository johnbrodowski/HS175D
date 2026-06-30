package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f1896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f1897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f1898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f1899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v2.m f1901f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i7, v2.m mVar, Rect rect) {
        Preconditions.checkArgumentNonnegative(rect.left);
        Preconditions.checkArgumentNonnegative(rect.top);
        Preconditions.checkArgumentNonnegative(rect.right);
        Preconditions.checkArgumentNonnegative(rect.bottom);
        this.f1896a = rect;
        this.f1897b = colorStateList2;
        this.f1898c = colorStateList;
        this.f1899d = colorStateList3;
        this.f1900e = i7;
        this.f1901f = mVar;
    }

    static a a(Context context, int i7) {
        Preconditions.checkArgument(i7 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, R$styleable.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListA = s2.c.a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListA2 = s2.c.a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListA3 = s2.c.a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCalendarItem_itemStrokeWidth, 0);
        v2.m mVarM = v2.m.b(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new a(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, mVarM, rect);
    }

    int b() {
        return this.f1896a.bottom;
    }

    int c() {
        return this.f1896a.top;
    }

    void d(TextView textView) {
        v2.h hVar = new v2.h();
        v2.h hVar2 = new v2.h();
        hVar.setShapeAppearanceModel(this.f1901f);
        hVar2.setShapeAppearanceModel(this.f1901f);
        hVar.a0(this.f1898c);
        hVar.j0(this.f1900e, this.f1899d);
        textView.setTextColor(this.f1897b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f1897b.withAlpha(30), hVar, hVar2);
        Rect rect = this.f1896a;
        ViewCompat.setBackground(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
