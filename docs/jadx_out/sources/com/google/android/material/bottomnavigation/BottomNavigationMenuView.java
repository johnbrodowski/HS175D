package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$dimen;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class BottomNavigationMenuView extends NavigationBarMenuView {
    private boolean A;
    private int[] B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f1612v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f1613w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f1614x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f1615y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f1616z;

    public BottomNavigationMenuView(@NonNull Context context) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f1612v = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_max_width);
        this.f1613w = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_min_width);
        this.f1614x = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_max_width);
        this.f1615y = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_min_width);
        this.f1616z = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_height);
        this.B = new int[5];
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    protected NavigationBarItemView e(Context context) {
        return new BottomNavigationItemView(context);
    }

    public boolean k() {
        return this.A;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        int i11 = i9 - i7;
        int i12 = i10 - i8;
        int measuredWidth = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                if (ViewCompat.getLayoutDirection(this) == 1) {
                    int i14 = i11 - measuredWidth;
                    childAt.layout(i14 - childAt.getMeasuredWidth(), 0, i14, i12);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i12);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        MenuBuilder menu = getMenu();
        int size = View.MeasureSpec.getSize(i7);
        int size2 = menu.getVisibleItems().size();
        int childCount = getChildCount();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1616z, BasicMeasure.EXACTLY);
        if (f(getLabelVisibilityMode(), size2) && k()) {
            View childAt = getChildAt(getSelectedItemPosition());
            int iMax = this.f1615y;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f1614x, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i9 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.f1613w * i9), Math.min(iMax, this.f1614x));
            int i10 = size - iMin;
            int iMin2 = Math.min(i10 / (i9 == 0 ? 1 : i9), this.f1612v);
            int i11 = i10 - (i9 * iMin2);
            int i12 = 0;
            while (i12 < childCount) {
                if (getChildAt(i12).getVisibility() != 8) {
                    this.B[i12] = i12 == getSelectedItemPosition() ? iMin : iMin2;
                    if (i11 > 0) {
                        int[] iArr = this.B;
                        iArr[i12] = iArr[i12] + 1;
                        i11--;
                    }
                } else {
                    this.B[i12] = 0;
                }
                i12++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), this.f1614x);
            int i13 = size - (size2 * iMin3);
            for (int i14 = 0; i14 < childCount; i14++) {
                if (getChildAt(i14).getVisibility() != 8) {
                    int[] iArr2 = this.B;
                    iArr2[i14] = iMin3;
                    if (i13 > 0) {
                        iArr2[i14] = iMin3 + 1;
                        i13--;
                    }
                } else {
                    this.B[i14] = 0;
                }
            }
        }
        int measuredWidth = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.B[i15], BasicMeasure.EXACTLY), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, BasicMeasure.EXACTLY), 0), View.resolveSizeAndState(this.f1616z, iMakeMeasureSpec, 0));
    }

    public void setItemHorizontalTranslationEnabled(boolean z7) {
        this.A = z7;
    }
}
