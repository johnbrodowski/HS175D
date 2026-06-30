package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class NavigationRailMenuView extends NavigationBarMenuView {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final FrameLayout.LayoutParams f2375v;

    public NavigationRailMenuView(@NonNull Context context) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.f2375v = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
    }

    private int l(int i7, int i8, int i9) {
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i7), i8 / Math.max(1, i9)), 0);
    }

    private int m(View view, int i7, int i8) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        view.measure(i7, i8);
        return view.getMeasuredHeight();
    }

    private int n(int i7, int i8, int i9, View view) {
        l(i7, i8, i9);
        int iL = view == null ? l(i7, i8, i9) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int iM = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != view) {
                iM += m(childAt, i7, iL);
            }
        }
        return iM;
    }

    private int o(int i7, int i8, int i9) {
        int iM;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            iM = m(childAt, i7, l(i7, i8, i9));
            i8 -= iM;
            i9--;
        } else {
            iM = 0;
        }
        return iM + n(i7, i8, i9, childAt);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    protected NavigationBarItemView e(Context context) {
        return new a(context);
    }

    int getMenuGravity() {
        return this.f2375v.gravity;
    }

    boolean k() {
        return (this.f2375v.gravity & 112) == 48;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        int i11 = i9 - i7;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i12;
                childAt.layout(0, i12, i11, measuredHeight);
                i12 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i8);
        int size2 = getMenu().getVisibleItems().size();
        setMeasuredDimension(View.resolveSizeAndState(View.MeasureSpec.getSize(i7), i7, 0), View.resolveSizeAndState((size2 <= 1 || !f(getLabelVisibilityMode(), size2)) ? n(i7, size, size2, null) : o(i7, size, size2), i8, 0));
    }

    void setMenuGravity(int i7) {
        FrameLayout.LayoutParams layoutParams = this.f2375v;
        if (layoutParams.gravity != i7) {
            layoutParams.gravity = i7;
            setLayoutParams(layoutParams);
        }
    }
}
