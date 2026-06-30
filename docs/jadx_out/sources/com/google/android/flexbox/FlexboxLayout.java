package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private SparseIntArray f857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c.b f860q;

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    private void A() {
        if (this.f850g == null && this.f851h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private boolean k(int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            if (((b) this.f859p.get(i8)).c() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean l(int i7, int i8) {
        for (int i9 = 1; i9 <= i8; i9++) {
            View viewR = r(i7 - i9);
            if (viewR != null && viewR.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void m(Canvas canvas, boolean z7, boolean z8) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f859p.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = (b) this.f859p.get(i7);
            for (int i8 = 0; i8 < bVar.f933h; i8++) {
                int i9 = bVar.f940o + i8;
                View viewR = r(i9);
                if (viewR != null && viewR.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewR.getLayoutParams();
                    if (s(i9, i8)) {
                        p(canvas, z7 ? viewR.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f855l, bVar.f927b, bVar.f932g);
                    }
                    if (i8 == bVar.f933h - 1 && (this.f853j & 4) > 0) {
                        p(canvas, z7 ? (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f855l : viewR.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, bVar.f927b, bVar.f932g);
                    }
                }
            }
            if (t(i7)) {
                o(canvas, paddingLeft, z8 ? bVar.f929d : bVar.f927b - this.f854k, iMax);
            }
            if (u(i7) && (this.f852i & 4) > 0) {
                o(canvas, paddingLeft, z8 ? bVar.f927b - this.f854k : bVar.f929d, iMax);
            }
        }
    }

    private void n(Canvas canvas, boolean z7, boolean z8) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f859p.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = (b) this.f859p.get(i7);
            for (int i8 = 0; i8 < bVar.f933h; i8++) {
                int i9 = bVar.f940o + i8;
                View viewR = r(i9);
                if (viewR != null && viewR.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewR.getLayoutParams();
                    if (s(i9, i8)) {
                        o(canvas, bVar.f926a, z8 ? viewR.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewR.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f854k, bVar.f932g);
                    }
                    if (i8 == bVar.f933h - 1 && (this.f852i & 4) > 0) {
                        o(canvas, bVar.f926a, z8 ? (viewR.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f854k : viewR.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, bVar.f932g);
                    }
                }
            }
            if (t(i7)) {
                p(canvas, z7 ? bVar.f928c : bVar.f926a - this.f855l, paddingTop, iMax);
            }
            if (u(i7) && (this.f853j & 4) > 0) {
                p(canvas, z7 ? bVar.f926a - this.f855l : bVar.f928c, paddingTop, iMax);
            }
        }
    }

    private void o(Canvas canvas, int i7, int i8, int i9) {
        Drawable drawable = this.f850g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i7, i8, i9 + i7, this.f854k + i8);
        this.f850g.draw(canvas);
    }

    private void p(Canvas canvas, int i7, int i8, int i9) {
        Drawable drawable = this.f851h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i7, i8, this.f855l + i7, i9 + i8);
        this.f851h.draw(canvas);
    }

    private boolean s(int i7, int i8) {
        return l(i7, i8) ? i() ? (this.f853j & 1) != 0 : (this.f852i & 1) != 0 : i() ? (this.f853j & 2) != 0 : (this.f852i & 2) != 0;
    }

    private boolean t(int i7) {
        if (i7 < 0 || i7 >= this.f859p.size()) {
            return false;
        }
        return k(i7) ? i() ? (this.f852i & 1) != 0 : (this.f853j & 1) != 0 : i() ? (this.f852i & 2) != 0 : (this.f853j & 2) != 0;
    }

    private boolean u(int i7) {
        if (i7 < 0 || i7 >= this.f859p.size()) {
            return false;
        }
        for (int i8 = i7 + 1; i8 < this.f859p.size(); i8++) {
            if (((b) this.f859p.get(i8)).c() > 0) {
                return false;
            }
        }
        return i() ? (this.f852i & 4) != 0 : (this.f853j & 4) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void v(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.v(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void w(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.w(boolean, boolean, int, int, int, int):void");
    }

    private void x(int i7, int i8) {
        this.f859p.clear();
        this.f860q.a();
        this.f858o.c(this.f860q, i7, i8);
        this.f859p = this.f860q.f949a;
        this.f858o.p(i7, i8);
        if (this.f847d == 3) {
            for (b bVar : this.f859p) {
                int iMax = Integer.MIN_VALUE;
                for (int i9 = 0; i9 < bVar.f933h; i9++) {
                    View viewR = r(bVar.f940o + i9);
                    if (viewR != null && viewR.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewR.getLayoutParams();
                        iMax = this.f845b != 2 ? Math.max(iMax, viewR.getMeasuredHeight() + Math.max(bVar.f937l - viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewR.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((bVar.f937l - viewR.getMeasuredHeight()) + viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                bVar.f932g = iMax;
            }
        }
        this.f858o.o(i7, i8, getPaddingTop() + getPaddingBottom());
        this.f858o.X();
        z(this.f844a, i7, i8, this.f860q.f950b);
    }

    private void y(int i7, int i8) {
        this.f859p.clear();
        this.f860q.a();
        this.f858o.f(this.f860q, i7, i8);
        this.f859p = this.f860q.f949a;
        this.f858o.p(i7, i8);
        this.f858o.o(i7, i8, getPaddingLeft() + getPaddingRight());
        this.f858o.X();
        z(this.f844a, i7, i8, this.f860q.f950b);
    }

    private void z(int i7, int i8, int i9, int i10) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        if (i7 == 0 || i7 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i7 != 2 && i7 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i7);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i10 = View.combineMeasuredStates(i10, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i8, i10);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i8, i10);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i10 = View.combineMeasuredStates(i10, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i8, i10);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i10 = View.combineMeasuredStates(i10, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i9, i10);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i9, i10);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i10 = View.combineMeasuredStates(i10, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i9, i10);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.google.android.flexbox.a
    public View a(int i7) {
        return getChildAt(i7);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (this.f857n == null) {
            this.f857n = new SparseIntArray(getChildCount());
        }
        this.f856m = this.f858o.n(view, i7, layoutParams, this.f857n);
        super.addView(view, i7, layoutParams);
    }

    @Override // com.google.android.flexbox.a
    public int b(View view, int i7, int i8) {
        int i9;
        int i10;
        if (i()) {
            i9 = s(i7, i8) ? this.f855l : 0;
            if ((this.f853j & 4) <= 0) {
                return i9;
            }
            i10 = this.f855l;
        } else {
            i9 = s(i7, i8) ? this.f854k : 0;
            if ((this.f852i & 4) <= 0) {
                return i9;
            }
            i10 = this.f854k;
        }
        return i9 + i10;
    }

    @Override // com.google.android.flexbox.a
    public int c(int i7, int i8, int i9) {
        return ViewGroup.getChildMeasureSpec(i7, i8, i9);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.a
    public void d(View view, int i7, int i8, b bVar) {
        if (s(i7, i8)) {
            if (i()) {
                int i9 = bVar.f930e;
                int i10 = this.f855l;
                bVar.f930e = i9 + i10;
                bVar.f931f += i10;
                return;
            }
            int i11 = bVar.f930e;
            int i12 = this.f854k;
            bVar.f930e = i11 + i12;
            bVar.f931f += i12;
        }
    }

    @Override // com.google.android.flexbox.a
    public void e(b bVar) {
        if (i()) {
            if ((this.f853j & 4) > 0) {
                int i7 = bVar.f930e;
                int i8 = this.f855l;
                bVar.f930e = i7 + i8;
                bVar.f931f += i8;
                return;
            }
            return;
        }
        if ((this.f852i & 4) > 0) {
            int i9 = bVar.f930e;
            int i10 = this.f854k;
            bVar.f930e = i9 + i10;
            bVar.f931f += i10;
        }
    }

    @Override // com.google.android.flexbox.a
    public View f(int i7) {
        return r(i7);
    }

    @Override // com.google.android.flexbox.a
    public int g(int i7, int i8, int i9) {
        return ViewGroup.getChildMeasureSpec(i7, i8, i9);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return this.f848e;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f847d;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f850g;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f851h;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f844a;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f859p.size());
        for (b bVar : this.f859p) {
            if (bVar.c() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.a
    public List<b> getFlexLinesInternal() {
        return this.f859p;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f845b;
    }

    public int getJustifyContent() {
        return this.f846c;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        Iterator it = this.f859p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((b) it.next()).f930e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f849f;
    }

    public int getShowDividerHorizontal() {
        return this.f852i;
    }

    public int getShowDividerVertical() {
        return this.f853j;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f859p.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            b bVar = (b) this.f859p.get(i8);
            if (t(i8)) {
                i7 += i() ? this.f854k : this.f855l;
            }
            if (u(i8)) {
                i7 += i() ? this.f854k : this.f855l;
            }
            i7 += bVar.f932g;
        }
        return i7;
    }

    @Override // com.google.android.flexbox.a
    public void h(int i7, View view) {
    }

    @Override // com.google.android.flexbox.a
    public boolean i() {
        int i7 = this.f844a;
        return i7 == 0 || i7 == 1;
    }

    @Override // com.google.android.flexbox.a
    public int j(View view) {
        return 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f851h == null && this.f850g == null) {
            return;
        }
        if (this.f852i == 0 && this.f853j == 0) {
            return;
        }
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i7 = this.f844a;
        if (i7 == 0) {
            m(canvas, layoutDirection == 1, this.f845b == 2);
            return;
        }
        if (i7 == 1) {
            m(canvas, layoutDirection != 1, this.f845b == 2);
            return;
        }
        if (i7 == 2) {
            boolean z7 = layoutDirection == 1;
            if (this.f845b == 2) {
                z7 = !z7;
            }
            n(canvas, z7, false);
            return;
        }
        if (i7 != 3) {
            return;
        }
        boolean z8 = layoutDirection == 1;
        if (this.f845b == 2) {
            z8 = !z8;
        }
        n(canvas, z8, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        boolean z8;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i11 = this.f844a;
        if (i11 == 0) {
            v(layoutDirection == 1, i7, i8, i9, i10);
            return;
        }
        if (i11 == 1) {
            v(layoutDirection != 1, i7, i8, i9, i10);
            return;
        }
        if (i11 == 2) {
            z8 = layoutDirection == 1;
            w(this.f845b == 2 ? !z8 : z8, false, i7, i8, i9, i10);
        } else if (i11 == 3) {
            z8 = layoutDirection == 1;
            w(this.f845b == 2 ? !z8 : z8, true, i7, i8, i9, i10);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f844a);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        if (this.f857n == null) {
            this.f857n = new SparseIntArray(getChildCount());
        }
        if (this.f858o.O(this.f857n)) {
            this.f856m = this.f858o.m(this.f857n);
        }
        int i9 = this.f844a;
        if (i9 == 0 || i9 == 1) {
            x(i7, i8);
            return;
        }
        if (i9 == 2 || i9 == 3) {
            y(i7, i8);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f844a);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public View r(int i7) {
        if (i7 < 0) {
            return null;
        }
        int[] iArr = this.f856m;
        if (i7 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i7]);
    }

    public void setAlignContent(int i7) {
        if (this.f848e != i7) {
            this.f848e = i7;
            requestLayout();
        }
    }

    public void setAlignItems(int i7) {
        if (this.f847d != i7) {
            this.f847d = i7;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.f850g) {
            return;
        }
        this.f850g = drawable;
        if (drawable != null) {
            this.f854k = drawable.getIntrinsicHeight();
        } else {
            this.f854k = 0;
        }
        A();
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.f851h) {
            return;
        }
        this.f851h = drawable;
        if (drawable != null) {
            this.f855l = drawable.getIntrinsicWidth();
        } else {
            this.f855l = 0;
        }
        A();
        requestLayout();
    }

    public void setFlexDirection(int i7) {
        if (this.f844a != i7) {
            this.f844a = i7;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<b> list) {
        this.f859p = list;
    }

    public void setFlexWrap(int i7) {
        if (this.f845b != i7) {
            this.f845b = i7;
            requestLayout();
        }
    }

    public void setJustifyContent(int i7) {
        if (this.f846c != i7) {
            this.f846c = i7;
            requestLayout();
        }
    }

    public void setMaxLine(int i7) {
        if (this.f849f != i7) {
            this.f849f = i7;
            requestLayout();
        }
    }

    public void setShowDivider(int i7) {
        setShowDividerVertical(i7);
        setShowDividerHorizontal(i7);
    }

    public void setShowDividerHorizontal(int i7) {
        if (i7 != this.f852i) {
            this.f852i = i7;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i7) {
        if (i7 != this.f853j) {
            this.f853j = i7;
            requestLayout();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f849f = -1;
        this.f858o = new c(this);
        this.f859p = new ArrayList();
        this.f860q = new c.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout, i7, 0);
        this.f844a = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexDirection, 0);
        this.f845b = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexWrap, 0);
        this.f846c = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_justifyContent, 0);
        this.f847d = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignItems, 0);
        this.f848e = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignContent, 0);
        this.f849f = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i8 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDivider, 0);
        if (i8 != 0) {
            this.f853j = i8;
            this.f852i = i8;
        }
        int i9 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerVertical, 0);
        if (i9 != 0) {
            this.f853j = i9;
        }
        int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i10 != 0) {
            this.f852i = i10;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f865e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f866f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f867g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f868h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f869i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f870j;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i7) {
                return new LayoutParams[i7];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f861a = 1;
            this.f862b = 0.0f;
            this.f863c = 1.0f;
            this.f864d = -1;
            this.f865e = -1.0f;
            this.f866f = -1;
            this.f867g = -1;
            this.f868h = ViewCompat.MEASURED_SIZE_MASK;
            this.f869i = ViewCompat.MEASURED_SIZE_MASK;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout_Layout);
            this.f861a = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_order, 1);
            this.f862b = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f863c = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f864d = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f865e = typedArrayObtainStyledAttributes.getFraction(R$styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f866f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.f867g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.f868h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxWidth, ViewCompat.MEASURED_SIZE_MASK);
            this.f869i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxHeight, ViewCompat.MEASURED_SIZE_MASK);
            this.f870j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.FlexItem
        public int a() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int b() {
            return this.f867g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int c() {
            return this.f866f;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void e(int i7) {
            this.f867g = i7;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float f() {
            return this.f862b;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.f861a;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float k() {
            return this.f865e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int m() {
            return this.f864d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float n() {
            return this.f863c;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int p() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean r() {
            return this.f870j;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int s() {
            return this.f869i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void t(int i7) {
            this.f866f = i7;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int u() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int v() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeInt(this.f861a);
            parcel.writeFloat(this.f862b);
            parcel.writeFloat(this.f863c);
            parcel.writeInt(this.f864d);
            parcel.writeFloat(this.f865e);
            parcel.writeInt(this.f866f);
            parcel.writeInt(this.f867g);
            parcel.writeInt(this.f868h);
            parcel.writeInt(this.f869i);
            parcel.writeByte(this.f870j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        public int y() {
            return this.f868h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int z() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f861a = 1;
            this.f862b = 0.0f;
            this.f863c = 1.0f;
            this.f864d = -1;
            this.f865e = -1.0f;
            this.f866f = -1;
            this.f867g = -1;
            this.f868h = ViewCompat.MEASURED_SIZE_MASK;
            this.f869i = ViewCompat.MEASURED_SIZE_MASK;
            this.f861a = layoutParams.f861a;
            this.f862b = layoutParams.f862b;
            this.f863c = layoutParams.f863c;
            this.f864d = layoutParams.f864d;
            this.f865e = layoutParams.f865e;
            this.f866f = layoutParams.f866f;
            this.f867g = layoutParams.f867g;
            this.f868h = layoutParams.f868h;
            this.f869i = layoutParams.f869i;
            this.f870j = layoutParams.f870j;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f861a = 1;
            this.f862b = 0.0f;
            this.f863c = 1.0f;
            this.f864d = -1;
            this.f865e = -1.0f;
            this.f866f = -1;
            this.f867g = -1;
            this.f868h = ViewCompat.MEASURED_SIZE_MASK;
            this.f869i = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f861a = 1;
            this.f862b = 0.0f;
            this.f863c = 1.0f;
            this.f864d = -1;
            this.f865e = -1.0f;
            this.f866f = -1;
            this.f867g = -1;
            this.f868h = ViewCompat.MEASURED_SIZE_MASK;
            this.f869i = ViewCompat.MEASURED_SIZE_MASK;
        }

        protected LayoutParams(Parcel parcel) {
            super(0, 0);
            this.f861a = 1;
            this.f862b = 0.0f;
            this.f863c = 1.0f;
            this.f864d = -1;
            this.f865e = -1.0f;
            this.f866f = -1;
            this.f867g = -1;
            this.f868h = ViewCompat.MEASURED_SIZE_MASK;
            this.f869i = ViewCompat.MEASURED_SIZE_MASK;
            this.f861a = parcel.readInt();
            this.f862b = parcel.readFloat();
            this.f863c = parcel.readFloat();
            this.f864d = parcel.readInt();
            this.f865e = parcel.readFloat();
            this.f866f = parcel.readInt();
            this.f867g = parcel.readInt();
            this.f868h = parcel.readInt();
            this.f869i = parcel.readInt();
            this.f870j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
