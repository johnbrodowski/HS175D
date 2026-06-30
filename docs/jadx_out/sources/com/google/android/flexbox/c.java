package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.widget.CompoundButtonCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.flexbox.a f944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long[] f947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long[] f948e;

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List f949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f950b;

        b() {
        }

        void a() {
            this.f949a = null;
            this.f950b = 0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.flexbox.c$c, reason: collision with other inner class name */
    private static class C0014c implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f952b;

        private C0014c() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0014c c0014c) {
            int i7 = this.f952b;
            int i8 = c0014c.f952b;
            return i7 != i8 ? i7 - i8 : this.f951a - c0014c.f951a;
        }

        public String toString() {
            return "Order{order=" + this.f952b + ", index=" + this.f951a + '}';
        }
    }

    c(com.google.android.flexbox.a aVar) {
        this.f944a = aVar;
    }

    private int A(int i7, FlexItem flexItem, int i8) {
        com.google.android.flexbox.a aVar = this.f944a;
        int iG = aVar.g(i7, aVar.getPaddingLeft() + this.f944a.getPaddingRight() + flexItem.v() + flexItem.p() + i8, flexItem.a());
        int size = View.MeasureSpec.getSize(iG);
        return size > flexItem.y() ? View.MeasureSpec.makeMeasureSpec(flexItem.y(), View.MeasureSpec.getMode(iG)) : size < flexItem.c() ? View.MeasureSpec.makeMeasureSpec(flexItem.c(), View.MeasureSpec.getMode(iG)) : iG;
    }

    private int B(FlexItem flexItem, boolean z7) {
        return z7 ? flexItem.u() : flexItem.p();
    }

    private int C(FlexItem flexItem, boolean z7) {
        return z7 ? flexItem.p() : flexItem.u();
    }

    private int D(FlexItem flexItem, boolean z7) {
        return z7 ? flexItem.z() : flexItem.v();
    }

    private int E(FlexItem flexItem, boolean z7) {
        return z7 ? flexItem.v() : flexItem.z();
    }

    private int F(FlexItem flexItem, boolean z7) {
        return z7 ? flexItem.getHeight() : flexItem.a();
    }

    private int G(FlexItem flexItem, boolean z7) {
        return z7 ? flexItem.a() : flexItem.getHeight();
    }

    private int H(boolean z7) {
        return z7 ? this.f944a.getPaddingBottom() : this.f944a.getPaddingEnd();
    }

    private int I(boolean z7) {
        return z7 ? this.f944a.getPaddingEnd() : this.f944a.getPaddingBottom();
    }

    private int J(boolean z7) {
        return z7 ? this.f944a.getPaddingTop() : this.f944a.getPaddingStart();
    }

    private int K(boolean z7) {
        return z7 ? this.f944a.getPaddingStart() : this.f944a.getPaddingTop();
    }

    private int L(View view, boolean z7) {
        return z7 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int M(View view, boolean z7) {
        return z7 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private boolean N(int i7, int i8, com.google.android.flexbox.b bVar) {
        return i7 == i8 - 1 && bVar.c() != 0;
    }

    private boolean P(View view, int i7, int i8, int i9, int i10, FlexItem flexItem, int i11, int i12, int i13) {
        if (this.f944a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.r()) {
            return true;
        }
        if (i7 == 0) {
            return false;
        }
        int maxLine = this.f944a.getMaxLine();
        if (maxLine != -1 && maxLine <= i13 + 1) {
            return false;
        }
        int iB = this.f944a.b(view, i11, i12);
        if (iB > 0) {
            i10 += iB;
        }
        return i8 < i9 + i10;
    }

    private void T(int i7, int i8, com.google.android.flexbox.b bVar, int i9, int i10, boolean z7) {
        int i11;
        int i12;
        int iMax;
        int i13 = bVar.f930e;
        float f7 = bVar.f936k;
        float f8 = 0.0f;
        if (f7 <= 0.0f || i9 > i13) {
            return;
        }
        float f9 = (i13 - i9) / f7;
        bVar.f930e = i10 + bVar.f931f;
        if (!z7) {
            bVar.f932g = Integer.MIN_VALUE;
        }
        int i14 = 0;
        boolean z8 = false;
        int i15 = 0;
        float f10 = 0.0f;
        while (i14 < bVar.f933h) {
            int i16 = bVar.f940o + i14;
            View viewF = this.f944a.f(i16);
            if (viewF == null || viewF.getVisibility() == 8) {
                i11 = i13;
                i12 = i14;
            } else {
                FlexItem flexItem = (FlexItem) viewF.getLayoutParams();
                int flexDirection = this.f944a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i11 = i13;
                    int i17 = i14;
                    int measuredWidth = viewF.getMeasuredWidth();
                    long[] jArr = this.f948e;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i16]);
                    }
                    int measuredHeight = viewF.getMeasuredHeight();
                    long[] jArr2 = this.f948e;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i16]);
                    }
                    if (this.f945b[i16] || flexItem.n() <= 0.0f) {
                        i12 = i17;
                    } else {
                        float fN = measuredWidth - (flexItem.n() * f9);
                        i12 = i17;
                        if (i12 == bVar.f933h - 1) {
                            fN += f10;
                            f10 = 0.0f;
                        }
                        int iRound = Math.round(fN);
                        if (iRound < flexItem.c()) {
                            iRound = flexItem.c();
                            this.f945b[i16] = true;
                            bVar.f936k -= flexItem.n();
                            z8 = true;
                        } else {
                            f10 += fN - iRound;
                            double d8 = f10;
                            if (d8 > 1.0d) {
                                iRound++;
                                f10 -= 1.0f;
                            } else if (d8 < -1.0d) {
                                iRound--;
                                f10 += 1.0f;
                            }
                        }
                        int iZ = z(i8, flexItem, bVar.f938m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, BasicMeasure.EXACTLY);
                        viewF.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = viewF.getMeasuredWidth();
                        int measuredHeight2 = viewF.getMeasuredHeight();
                        Z(i16, iMakeMeasureSpec, iZ, viewF);
                        this.f944a.h(i16, viewF);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i15, measuredHeight + flexItem.z() + flexItem.u() + this.f944a.j(viewF));
                    bVar.f930e += measuredWidth + flexItem.v() + flexItem.p();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewF.getMeasuredHeight();
                    long[] jArr3 = this.f948e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i16]);
                    }
                    int measuredWidth3 = viewF.getMeasuredWidth();
                    long[] jArr4 = this.f948e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i16]);
                    }
                    if (this.f945b[i16] || flexItem.n() <= f8) {
                        i11 = i13;
                        i12 = i14;
                    } else {
                        float fN2 = measuredHeight3 - (flexItem.n() * f9);
                        if (i14 == bVar.f933h - 1) {
                            fN2 += f10;
                            f10 = f8;
                        }
                        int iRound2 = Math.round(fN2);
                        if (iRound2 < flexItem.b()) {
                            iRound2 = flexItem.b();
                            this.f945b[i16] = true;
                            bVar.f936k -= flexItem.n();
                            i11 = i13;
                            i12 = i14;
                            z8 = true;
                        } else {
                            f10 += fN2 - iRound2;
                            i11 = i13;
                            i12 = i14;
                            double d9 = f10;
                            if (d9 > 1.0d) {
                                iRound2++;
                                f10 -= 1.0f;
                            } else if (d9 < -1.0d) {
                                iRound2--;
                                f10 += 1.0f;
                            }
                        }
                        int iA = A(i7, flexItem, bVar.f938m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, BasicMeasure.EXACTLY);
                        viewF.measure(iA, iMakeMeasureSpec2);
                        measuredWidth3 = viewF.getMeasuredWidth();
                        int measuredHeight4 = viewF.getMeasuredHeight();
                        Z(i16, iA, iMakeMeasureSpec2, viewF);
                        this.f944a.h(i16, viewF);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i15, measuredWidth3 + flexItem.v() + flexItem.p() + this.f944a.j(viewF));
                    bVar.f930e += measuredHeight3 + flexItem.z() + flexItem.u();
                }
                bVar.f932g = Math.max(bVar.f932g, iMax);
                i15 = iMax;
            }
            i14 = i12 + 1;
            i13 = i11;
            f8 = 0.0f;
        }
        int i18 = i13;
        if (!z8 || i18 == bVar.f930e) {
            return;
        }
        T(i7, i8, bVar, i9, i10, true);
    }

    private int[] U(int i7, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i7];
        Iterator it = list.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            C0014c c0014c = (C0014c) it.next();
            int i9 = c0014c.f951a;
            iArr[i8] = i9;
            sparseIntArray.append(i9, c0014c.f952b);
            i8++;
        }
        return iArr;
    }

    private void V(View view, int i7, int i8) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i7 - flexItem.v()) - flexItem.p()) - this.f944a.j(view), flexItem.c()), flexItem.y());
        long[] jArr = this.f948e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? x(jArr[i8]) : view.getMeasuredHeight(), BasicMeasure.EXACTLY);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, BasicMeasure.EXACTLY);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        Z(i8, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f944a.h(i8, view);
    }

    private void W(View view, int i7, int i8) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i7 - flexItem.z()) - flexItem.u()) - this.f944a.j(view), flexItem.b()), flexItem.s());
        long[] jArr = this.f948e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? y(jArr[i8]) : view.getMeasuredWidth(), BasicMeasure.EXACTLY);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, BasicMeasure.EXACTLY);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        Z(i8, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f944a.h(i8, view);
    }

    private void Z(int i7, int i8, int i9, View view) {
        long[] jArr = this.f947d;
        if (jArr != null) {
            jArr[i7] = S(i8, i9);
        }
        long[] jArr2 = this.f948e;
        if (jArr2 != null) {
            jArr2[i7] = S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void a(List list, com.google.android.flexbox.b bVar, int i7, int i8) {
        bVar.f938m = i8;
        this.f944a.e(bVar);
        bVar.f941p = i7;
        list.add(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.c()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.c()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.y()
            if (r1 <= r3) goto L26
            int r1 = r0.y()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.b()
            if (r2 >= r5) goto L32
            int r2 = r0.b()
            goto L3e
        L32:
            int r5 = r0.s()
            if (r2 <= r5) goto L3d
            int r2 = r0.s()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.Z(r8, r1, r0, r7)
            com.google.android.flexbox.a r0 = r6.f944a
            r0.h(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.c.i(android.view.View, int):void");
    }

    private List k(List list, int i7, int i8) {
        int i9 = (i7 - i8) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
        bVar.f932g = i9;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add((com.google.android.flexbox.b) list.get(i10));
            if (i10 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    private List l(int i7) {
        ArrayList arrayList = new ArrayList(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            FlexItem flexItem = (FlexItem) this.f944a.a(i8).getLayoutParams();
            C0014c c0014c = new C0014c();
            c0014c.f952b = flexItem.getOrder();
            c0014c.f951a = i8;
            arrayList.add(c0014c);
        }
        return arrayList;
    }

    private void r(int i7) {
        boolean[] zArr = this.f945b;
        if (zArr == null) {
            this.f945b = new boolean[Math.max(i7, 10)];
        } else if (zArr.length < i7) {
            this.f945b = new boolean[Math.max(zArr.length * 2, i7)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void v(CompoundButton compoundButton) {
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int iC = flexItem.c();
        int iB = flexItem.b();
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(compoundButton);
        int minimumWidth = buttonDrawable == null ? 0 : buttonDrawable.getMinimumWidth();
        int minimumHeight = buttonDrawable != null ? buttonDrawable.getMinimumHeight() : 0;
        if (iC == -1) {
            iC = minimumWidth;
        }
        flexItem.t(iC);
        if (iB == -1) {
            iB = minimumHeight;
        }
        flexItem.e(iB);
    }

    private void w(int i7, int i8, com.google.android.flexbox.b bVar, int i9, int i10, boolean z7) {
        int i11;
        int i12;
        int iMax;
        double d8;
        int i13;
        double d9;
        float f7 = bVar.f935j;
        float f8 = 0.0f;
        if (f7 <= 0.0f || i9 < (i11 = bVar.f930e)) {
            return;
        }
        float f9 = (i9 - i11) / f7;
        bVar.f930e = i10 + bVar.f931f;
        if (!z7) {
            bVar.f932g = Integer.MIN_VALUE;
        }
        int i14 = 0;
        boolean z8 = false;
        int i15 = 0;
        float f10 = 0.0f;
        while (i14 < bVar.f933h) {
            int i16 = bVar.f940o + i14;
            View viewF = this.f944a.f(i16);
            if (viewF == null || viewF.getVisibility() == 8) {
                i12 = i11;
            } else {
                FlexItem flexItem = (FlexItem) viewF.getLayoutParams();
                int flexDirection = this.f944a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int i17 = i11;
                    int measuredWidth = viewF.getMeasuredWidth();
                    long[] jArr = this.f948e;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i16]);
                    }
                    int measuredHeight = viewF.getMeasuredHeight();
                    long[] jArr2 = this.f948e;
                    i12 = i17;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i16]);
                    }
                    if (!this.f945b[i16] && flexItem.f() > 0.0f) {
                        float f11 = measuredWidth + (flexItem.f() * f9);
                        if (i14 == bVar.f933h - 1) {
                            f11 += f10;
                            f10 = 0.0f;
                        }
                        int iRound = Math.round(f11);
                        if (iRound > flexItem.y()) {
                            iRound = flexItem.y();
                            this.f945b[i16] = true;
                            bVar.f935j -= flexItem.f();
                            z8 = true;
                        } else {
                            f10 += f11 - iRound;
                            double d10 = f10;
                            if (d10 > 1.0d) {
                                iRound++;
                                d8 = d10 - 1.0d;
                            } else if (d10 < -1.0d) {
                                iRound--;
                                d8 = d10 + 1.0d;
                            }
                            f10 = (float) d8;
                        }
                        int iZ = z(i8, flexItem, bVar.f938m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, BasicMeasure.EXACTLY);
                        viewF.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = viewF.getMeasuredWidth();
                        int measuredHeight2 = viewF.getMeasuredHeight();
                        Z(i16, iMakeMeasureSpec, iZ, viewF);
                        this.f944a.h(i16, viewF);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i15, measuredHeight + flexItem.z() + flexItem.u() + this.f944a.j(viewF));
                    bVar.f930e += measuredWidth + flexItem.v() + flexItem.p();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewF.getMeasuredHeight();
                    long[] jArr3 = this.f948e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i16]);
                    }
                    int measuredWidth3 = viewF.getMeasuredWidth();
                    long[] jArr4 = this.f948e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i16]);
                    }
                    if (this.f945b[i16] || flexItem.f() <= f8) {
                        i13 = i11;
                    } else {
                        float f12 = measuredHeight3 + (flexItem.f() * f9);
                        if (i14 == bVar.f933h - 1) {
                            f12 += f10;
                            f10 = f8;
                        }
                        int iRound2 = Math.round(f12);
                        if (iRound2 > flexItem.s()) {
                            iRound2 = flexItem.s();
                            this.f945b[i16] = true;
                            bVar.f935j -= flexItem.f();
                            i13 = i11;
                            z8 = true;
                        } else {
                            f10 += f12 - iRound2;
                            i13 = i11;
                            double d11 = f10;
                            if (d11 > 1.0d) {
                                iRound2++;
                                d9 = d11 - 1.0d;
                            } else if (d11 < -1.0d) {
                                iRound2--;
                                d9 = d11 + 1.0d;
                            }
                            f10 = (float) d9;
                        }
                        int iA = A(i7, flexItem, bVar.f938m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, BasicMeasure.EXACTLY);
                        viewF.measure(iA, iMakeMeasureSpec2);
                        measuredWidth3 = viewF.getMeasuredWidth();
                        int measuredHeight4 = viewF.getMeasuredHeight();
                        Z(i16, iA, iMakeMeasureSpec2, viewF);
                        this.f944a.h(i16, viewF);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i15, measuredWidth3 + flexItem.v() + flexItem.p() + this.f944a.j(viewF));
                    bVar.f930e += measuredHeight3 + flexItem.z() + flexItem.u();
                    i12 = i13;
                }
                bVar.f932g = Math.max(bVar.f932g, iMax);
                i15 = iMax;
            }
            i14++;
            i11 = i12;
            f8 = 0.0f;
        }
        int i18 = i11;
        if (!z8 || i18 == bVar.f930e) {
            return;
        }
        w(i7, i8, bVar, i9, i10, true);
    }

    private int z(int i7, FlexItem flexItem, int i8) {
        com.google.android.flexbox.a aVar = this.f944a;
        int iC = aVar.c(i7, aVar.getPaddingTop() + this.f944a.getPaddingBottom() + flexItem.z() + flexItem.u() + i8, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iC);
        return size > flexItem.s() ? View.MeasureSpec.makeMeasureSpec(flexItem.s(), View.MeasureSpec.getMode(iC)) : size < flexItem.b() ? View.MeasureSpec.makeMeasureSpec(flexItem.b(), View.MeasureSpec.getMode(iC)) : iC;
    }

    boolean O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f944a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i7 = 0; i7 < flexItemCount; i7++) {
            View viewA = this.f944a.a(i7);
            if (viewA != null && ((FlexItem) viewA.getLayoutParams()).getOrder() != sparseIntArray.get(i7)) {
                return true;
            }
        }
        return false;
    }

    void Q(View view, com.google.android.flexbox.b bVar, int i7, int i8, int i9, int i10) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f944a.getAlignItems();
        if (flexItem.m() != -1) {
            alignItems = flexItem.m();
        }
        int i11 = bVar.f932g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f944a.getFlexWrap() == 2) {
                    view.layout(i7, (i8 - i11) + view.getMeasuredHeight() + flexItem.z(), i9, (i10 - i11) + view.getMeasuredHeight() + flexItem.z());
                    return;
                } else {
                    int i12 = i8 + i11;
                    view.layout(i7, (i12 - view.getMeasuredHeight()) - flexItem.u(), i9, i12 - flexItem.u());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i11 - view.getMeasuredHeight()) + flexItem.z()) - flexItem.u()) / 2;
                if (this.f944a.getFlexWrap() != 2) {
                    int i13 = i8 + measuredHeight;
                    view.layout(i7, i13, i9, view.getMeasuredHeight() + i13);
                    return;
                } else {
                    int i14 = i8 - measuredHeight;
                    view.layout(i7, i14, i9, view.getMeasuredHeight() + i14);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f944a.getFlexWrap() != 2) {
                    int iMax = Math.max(bVar.f937l - view.getBaseline(), flexItem.z());
                    view.layout(i7, i8 + iMax, i9, i10 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((bVar.f937l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.u());
                    view.layout(i7, i8 - iMax2, i9, i10 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f944a.getFlexWrap() != 2) {
            view.layout(i7, i8 + flexItem.z(), i9, i10 + flexItem.z());
        } else {
            view.layout(i7, i8 - flexItem.u(), i9, i10 - flexItem.u());
        }
    }

    void R(View view, com.google.android.flexbox.b bVar, boolean z7, int i7, int i8, int i9, int i10) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f944a.getAlignItems();
        if (flexItem.m() != -1) {
            alignItems = flexItem.m();
        }
        int i11 = bVar.f932g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z7) {
                    view.layout((i7 - i11) + view.getMeasuredWidth() + flexItem.v(), i8, (i9 - i11) + view.getMeasuredWidth() + flexItem.v(), i10);
                    return;
                } else {
                    view.layout(((i7 + i11) - view.getMeasuredWidth()) - flexItem.p(), i8, ((i9 + i11) - view.getMeasuredWidth()) - flexItem.p(), i10);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i11 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                if (z7) {
                    view.layout(i7 - measuredWidth, i8, i9 - measuredWidth, i10);
                    return;
                } else {
                    view.layout(i7 + measuredWidth, i8, i9 + measuredWidth, i10);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z7) {
            view.layout(i7 - flexItem.p(), i8, i9 - flexItem.p(), i10);
        } else {
            view.layout(i7 + flexItem.v(), i8, i9 + flexItem.v(), i10);
        }
    }

    long S(int i7, int i8) {
        return (((long) i7) & 4294967295L) | (((long) i8) << 32);
    }

    void X() {
        Y(0);
    }

    void Y(int i7) {
        View viewF;
        if (i7 >= this.f944a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f944a.getFlexDirection();
        if (this.f944a.getAlignItems() != 4) {
            for (com.google.android.flexbox.b bVar : this.f944a.getFlexLinesInternal()) {
                for (Integer num : bVar.f939n) {
                    View viewF2 = this.f944a.f(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        W(viewF2, bVar.f932g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        V(viewF2, bVar.f932g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f946c;
        List flexLinesInternal = this.f944a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i8 = iArr != null ? iArr[i7] : 0; i8 < size; i8++) {
            com.google.android.flexbox.b bVar2 = (com.google.android.flexbox.b) flexLinesInternal.get(i8);
            int i9 = bVar2.f933h;
            for (int i10 = 0; i10 < i9; i10++) {
                int i11 = bVar2.f940o + i10;
                if (i10 < this.f944a.getFlexItemCount() && (viewF = this.f944a.f(i11)) != null && viewF.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewF.getLayoutParams();
                    if (flexItem.m() == -1 || flexItem.m() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            W(viewF, bVar2.f932g, i11);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            V(viewF, bVar2.f932g, i11);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b(b bVar, int i7, int i8, int i9, int i10, int i11, List list) {
        int i12;
        b bVar2;
        int i13;
        int i14;
        int i15;
        List list2;
        int i16;
        View view;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25 = i7;
        int i26 = i8;
        int i27 = i11;
        boolean zI = this.f944a.i();
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        List arrayList = list == null ? new ArrayList() : list;
        bVar.f949a = arrayList;
        int i28 = i27 == -1 ? 1 : 0;
        int iK = K(zI);
        int I = I(zI);
        int iJ = J(zI);
        int iH = H(zI);
        com.google.android.flexbox.b bVar3 = new com.google.android.flexbox.b();
        int i29 = i10;
        bVar3.f940o = i29;
        int i30 = I + iK;
        bVar3.f930e = i30;
        int flexItemCount = this.f944a.getFlexItemCount();
        int i31 = i28;
        int i32 = Integer.MIN_VALUE;
        int i33 = 0;
        int iCombineMeasuredStates = 0;
        int i34 = 0;
        while (true) {
            if (i29 >= flexItemCount) {
                i12 = iCombineMeasuredStates;
                bVar2 = bVar;
                break;
            }
            View viewF = this.f944a.f(i29);
            if (viewF != null) {
                if (viewF.getVisibility() != 8) {
                    if (viewF instanceof CompoundButton) {
                        v((CompoundButton) viewF);
                    }
                    FlexItem flexItem = (FlexItem) viewF.getLayoutParams();
                    int i35 = flexItemCount;
                    if (flexItem.m() == 4) {
                        bVar3.f939n.add(Integer.valueOf(i29));
                    }
                    int iG = G(flexItem, zI);
                    if (flexItem.k() != -1.0f && mode == 1073741824) {
                        iG = Math.round(size * flexItem.k());
                    }
                    if (zI) {
                        int iG2 = this.f944a.g(i25, i30 + E(flexItem, true) + C(flexItem, true), iG);
                        i13 = size;
                        i14 = mode;
                        int iC = this.f944a.c(i26, iJ + iH + D(flexItem, true) + B(flexItem, true) + i33, F(flexItem, true));
                        viewF.measure(iG2, iC);
                        Z(i29, iG2, iC, viewF);
                        i15 = iG2;
                    } else {
                        i13 = size;
                        i14 = mode;
                        int iG3 = this.f944a.g(i26, iJ + iH + D(flexItem, false) + B(flexItem, false) + i33, F(flexItem, false));
                        int iC2 = this.f944a.c(i25, E(flexItem, false) + i30 + C(flexItem, false), iG);
                        viewF.measure(iG3, iC2);
                        Z(i29, iG3, iC2, viewF);
                        i15 = iC2;
                    }
                    this.f944a.h(i29, viewF);
                    i(viewF, i29);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewF.getMeasuredState());
                    int i36 = i33;
                    int i37 = i30;
                    com.google.android.flexbox.b bVar4 = bVar3;
                    int i38 = i29;
                    list2 = arrayList;
                    int i39 = i15;
                    if (P(viewF, i14, i13, bVar3.f930e, C(flexItem, zI) + M(viewF, zI) + E(flexItem, zI), flexItem, i38, i34, arrayList.size())) {
                        i29 = i38;
                        if (bVar4.c() > 0) {
                            a(list2, bVar4, i29 > 0 ? i29 - 1 : 0, i36);
                            i33 = bVar4.f932g + i36;
                        } else {
                            i33 = i36;
                        }
                        if (!zI) {
                            i16 = i8;
                            view = viewF;
                            i17 = -1;
                            if (flexItem.a() == -1) {
                                com.google.android.flexbox.a aVar = this.f944a;
                                view.measure(aVar.g(i16, aVar.getPaddingLeft() + this.f944a.getPaddingRight() + flexItem.v() + flexItem.p() + i33, flexItem.a()), i39);
                                i(view, i29);
                            }
                        } else if (flexItem.getHeight() == -1) {
                            com.google.android.flexbox.a aVar2 = this.f944a;
                            i16 = i8;
                            i17 = -1;
                            view = viewF;
                            view.measure(i39, aVar2.c(i16, aVar2.getPaddingTop() + this.f944a.getPaddingBottom() + flexItem.z() + flexItem.u() + i33, flexItem.getHeight()));
                            i(view, i29);
                        } else {
                            i16 = i8;
                            view = viewF;
                            i17 = -1;
                        }
                        bVar3 = new com.google.android.flexbox.b();
                        i19 = 1;
                        bVar3.f933h = 1;
                        i18 = i37;
                        bVar3.f930e = i18;
                        bVar3.f940o = i29;
                        i21 = Integer.MIN_VALUE;
                        i20 = 0;
                    } else {
                        i16 = i8;
                        i29 = i38;
                        view = viewF;
                        i17 = -1;
                        bVar3 = bVar4;
                        i18 = i37;
                        i19 = 1;
                        bVar3.f933h++;
                        i20 = i34 + 1;
                        i33 = i36;
                        i21 = i32;
                    }
                    bVar3.f942q = (bVar3.f942q ? 1 : 0) | (flexItem.f() != 0.0f ? i19 : 0);
                    bVar3.f943r = (bVar3.f943r ? 1 : 0) | (flexItem.n() != 0.0f ? i19 : 0);
                    int[] iArr = this.f946c;
                    if (iArr != null) {
                        iArr[i29] = list2.size();
                    }
                    bVar3.f930e += M(view, zI) + E(flexItem, zI) + C(flexItem, zI);
                    bVar3.f935j += flexItem.f();
                    bVar3.f936k += flexItem.n();
                    this.f944a.d(view, i29, i20, bVar3);
                    int iMax = Math.max(i21, L(view, zI) + D(flexItem, zI) + B(flexItem, zI) + this.f944a.j(view));
                    bVar3.f932g = Math.max(bVar3.f932g, iMax);
                    if (zI) {
                        if (this.f944a.getFlexWrap() != 2) {
                            bVar3.f937l = Math.max(bVar3.f937l, view.getBaseline() + flexItem.z());
                        } else {
                            bVar3.f937l = Math.max(bVar3.f937l, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.u());
                        }
                    }
                    i22 = i35;
                    if (N(i29, i22, bVar3)) {
                        a(list2, bVar3, i29, i33);
                        i33 += bVar3.f932g;
                    }
                    i23 = i11;
                    if (i23 == i17 || list2.size() <= 0 || ((com.google.android.flexbox.b) list2.get(list2.size() - i19)).f941p < i23 || i29 < i23 || i31 != 0) {
                        i24 = i9;
                    } else {
                        i33 = -bVar3.a();
                        i24 = i9;
                        i31 = i19;
                    }
                    if (i33 > i24 && i31 != 0) {
                        bVar2 = bVar;
                        i12 = iCombineMeasuredStates;
                        break;
                    }
                    i34 = i20;
                    i32 = iMax;
                    i29++;
                    i25 = i7;
                    flexItemCount = i22;
                    i26 = i16;
                    i30 = i18;
                    arrayList = list2;
                    size = i13;
                    mode = i14;
                    i27 = i23;
                } else {
                    bVar3.f934i++;
                    bVar3.f933h++;
                    if (N(i29, flexItemCount, bVar3)) {
                        a(arrayList, bVar3, i29, i33);
                    }
                }
            } else if (N(i29, flexItemCount, bVar3)) {
                a(arrayList, bVar3, i29, i33);
            }
            i13 = size;
            i14 = mode;
            i16 = i26;
            i23 = i27;
            i18 = i30;
            list2 = arrayList;
            i22 = flexItemCount;
            i29++;
            i25 = i7;
            flexItemCount = i22;
            i26 = i16;
            i30 = i18;
            arrayList = list2;
            size = i13;
            mode = i14;
            i27 = i23;
        }
        bVar2.f950b = i12;
    }

    void c(b bVar, int i7, int i8) {
        b(bVar, i7, i8, Integer.MAX_VALUE, 0, -1, null);
    }

    void d(b bVar, int i7, int i8, int i9, int i10, List list) {
        b(bVar, i7, i8, i9, i10, -1, list);
    }

    void e(b bVar, int i7, int i8, int i9, int i10, List list) {
        b(bVar, i7, i8, i9, 0, i10, list);
    }

    void f(b bVar, int i7, int i8) {
        b(bVar, i8, i7, Integer.MAX_VALUE, 0, -1, null);
    }

    void g(b bVar, int i7, int i8, int i9, int i10, List list) {
        b(bVar, i8, i7, i9, i10, -1, list);
    }

    void h(b bVar, int i7, int i8, int i9, int i10, List list) {
        b(bVar, i8, i7, i9, 0, i10, list);
    }

    void j(List list, int i7) {
        int i8 = this.f946c[i7];
        if (i8 == -1) {
            i8 = 0;
        }
        if (list.size() > i8) {
            list.subList(i8, list.size()).clear();
        }
        int[] iArr = this.f946c;
        int length = iArr.length - 1;
        if (i7 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i7, length, -1);
        }
        long[] jArr = this.f947d;
        int length2 = jArr.length - 1;
        if (i7 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i7, length2, 0L);
        }
    }

    int[] m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f944a.getFlexItemCount();
        return U(flexItemCount, l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] n(View view, int i7, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f944a.getFlexItemCount();
        List listL = l(flexItemCount);
        C0014c c0014c = new C0014c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            c0014c.f952b = 1;
        } else {
            c0014c.f952b = ((FlexItem) layoutParams).getOrder();
        }
        if (i7 == -1 || i7 == flexItemCount || i7 >= this.f944a.getFlexItemCount()) {
            c0014c.f951a = flexItemCount;
        } else {
            c0014c.f951a = i7;
            while (i7 < flexItemCount) {
                ((C0014c) listL.get(i7)).f951a++;
                i7++;
            }
        }
        listL.add(c0014c);
        return U(flexItemCount + 1, listL, sparseIntArray);
    }

    void o(int i7, int i8, int i9) {
        int mode;
        int size;
        int flexDirection = this.f944a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i8);
            int size2 = View.MeasureSpec.getSize(i8);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i7);
            size = View.MeasureSpec.getSize(i7);
        }
        List<com.google.android.flexbox.b> flexLinesInternal = this.f944a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f944a.getSumOfCrossSize() + i9;
            int i10 = 0;
            if (flexLinesInternal.size() == 1) {
                ((com.google.android.flexbox.b) flexLinesInternal.get(0)).f932g = size - i9;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f944a.getAlignContent();
                if (alignContent == 1) {
                    int i11 = size - sumOfCrossSize;
                    com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
                    bVar.f932g = i11;
                    flexLinesInternal.add(0, bVar);
                    return;
                }
                if (alignContent == 2) {
                    this.f944a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f7 = 0.0f;
                    while (i10 < size4) {
                        arrayList.add((com.google.android.flexbox.b) flexLinesInternal.get(i10));
                        if (i10 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.b bVar2 = new com.google.android.flexbox.b();
                            if (i10 == flexLinesInternal.size() - 2) {
                                bVar2.f932g = Math.round(f7 + size3);
                                f7 = 0.0f;
                            } else {
                                bVar2.f932g = Math.round(size3);
                            }
                            int i12 = bVar2.f932g;
                            f7 += size3 - i12;
                            if (f7 > 1.0f) {
                                bVar2.f932g = i12 + 1;
                                f7 -= 1.0f;
                            } else if (f7 < -1.0f) {
                                bVar2.f932g = i12 - 1;
                                f7 += 1.0f;
                            }
                            arrayList.add(bVar2);
                        }
                        i10++;
                    }
                    this.f944a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f944a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.b bVar3 = new com.google.android.flexbox.b();
                    bVar3.f932g = size5;
                    for (com.google.android.flexbox.b bVar4 : flexLinesInternal) {
                        arrayList2.add(bVar3);
                        arrayList2.add(bVar4);
                        arrayList2.add(bVar3);
                    }
                    this.f944a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f8 = 0.0f;
                    while (i10 < size7) {
                        com.google.android.flexbox.b bVar5 = (com.google.android.flexbox.b) flexLinesInternal.get(i10);
                        float f9 = bVar5.f932g + size6;
                        if (i10 == flexLinesInternal.size() - 1) {
                            f9 += f8;
                            f8 = 0.0f;
                        }
                        int iRound = Math.round(f9);
                        f8 += f9 - iRound;
                        if (f8 > 1.0f) {
                            iRound++;
                            f8 -= 1.0f;
                        } else if (f8 < -1.0f) {
                            iRound--;
                            f8 += 1.0f;
                        }
                        bVar5.f932g = iRound;
                        i10++;
                    }
                }
            }
        }
    }

    void p(int i7, int i8) {
        q(i7, i8, 0);
    }

    void q(int i7, int i8, int i9) {
        int size;
        int paddingLeft;
        int paddingRight;
        r(this.f944a.getFlexItemCount());
        if (i9 >= this.f944a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f944a.getFlexDirection();
        int flexDirection2 = this.f944a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i7);
            size = View.MeasureSpec.getSize(i7);
            int largestMainSize = this.f944a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f944a.getPaddingLeft();
            paddingRight = this.f944a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i8);
            size = View.MeasureSpec.getSize(i8);
            if (mode2 != 1073741824) {
                size = this.f944a.getLargestMainSize();
            }
            paddingLeft = this.f944a.getPaddingTop();
            paddingRight = this.f944a.getPaddingBottom();
        }
        int i10 = paddingLeft + paddingRight;
        int[] iArr = this.f946c;
        List flexLinesInternal = this.f944a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i11 = iArr != null ? iArr[i9] : 0; i11 < size2; i11++) {
            com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) flexLinesInternal.get(i11);
            int i12 = bVar.f930e;
            if (i12 < size && bVar.f942q) {
                w(i7, i8, bVar, size, i10, false);
            } else if (i12 > size && bVar.f943r) {
                T(i7, i8, bVar, size, i10, false);
            }
        }
    }

    void s(int i7) {
        int[] iArr = this.f946c;
        if (iArr == null) {
            this.f946c = new int[Math.max(i7, 10)];
        } else if (iArr.length < i7) {
            this.f946c = Arrays.copyOf(this.f946c, Math.max(iArr.length * 2, i7));
        }
    }

    void t(int i7) {
        long[] jArr = this.f947d;
        if (jArr == null) {
            this.f947d = new long[Math.max(i7, 10)];
        } else if (jArr.length < i7) {
            this.f947d = Arrays.copyOf(this.f947d, Math.max(jArr.length * 2, i7));
        }
    }

    void u(int i7) {
        long[] jArr = this.f948e;
        if (jArr == null) {
            this.f948e = new long[Math.max(i7, 10)];
        } else if (jArr.length < i7) {
            this.f948e = Arrays.copyOf(this.f948e, Math.max(jArr.length * 2, i7));
        }
    }

    int x(long j7) {
        return (int) (j7 >> 32);
    }

    int y(long j7) {
        return (int) j7;
    }
}
