package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements com.google.android.flexbox.a, RecyclerView.SmoothScroller.ScrollVectorProvider {
    private static final Rect A = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.flexbox.c f879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RecyclerView.Recycler f880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RecyclerView.State f881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private OrientationHelper f884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private OrientationHelper f885o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SavedState f886p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f887q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f888r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f889s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f890t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f891u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SparseArray f892v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Context f893w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f894x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f895y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private c.b f896z;

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f910c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f911d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f912e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f913f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f914g;

        private b() {
            this.f911d = 0;
        }

        static /* synthetic */ int l(b bVar, int i7) {
            int i8 = bVar.f911d + i7;
            bVar.f911d = i8;
            return i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r() {
            if (FlexboxLayoutManager.this.i() || !FlexboxLayoutManager.this.f876f) {
                this.f910c = this.f912e ? FlexboxLayoutManager.this.f884n.getEndAfterPadding() : FlexboxLayoutManager.this.f884n.getStartAfterPadding();
            } else {
                this.f910c = this.f912e ? FlexboxLayoutManager.this.f884n.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f884n.getStartAfterPadding();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            OrientationHelper orientationHelper = FlexboxLayoutManager.this.f872b == 0 ? FlexboxLayoutManager.this.f885o : FlexboxLayoutManager.this.f884n;
            if (FlexboxLayoutManager.this.i() || !FlexboxLayoutManager.this.f876f) {
                if (this.f912e) {
                    this.f910c = orientationHelper.getDecoratedEnd(view) + orientationHelper.getTotalSpaceChange();
                } else {
                    this.f910c = orientationHelper.getDecoratedStart(view);
                }
            } else if (this.f912e) {
                this.f910c = orientationHelper.getDecoratedStart(view) + orientationHelper.getTotalSpaceChange();
            } else {
                this.f910c = orientationHelper.getDecoratedEnd(view);
            }
            this.f908a = FlexboxLayoutManager.this.getPosition(view);
            this.f914g = false;
            int[] iArr = FlexboxLayoutManager.this.f879i.f946c;
            int i7 = this.f908a;
            if (i7 == -1) {
                i7 = 0;
            }
            int i8 = iArr[i7];
            this.f909b = i8 != -1 ? i8 : 0;
            if (FlexboxLayoutManager.this.f878h.size() > this.f909b) {
                this.f908a = ((com.google.android.flexbox.b) FlexboxLayoutManager.this.f878h.get(this.f909b)).f940o;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            this.f908a = -1;
            this.f909b = -1;
            this.f910c = Integer.MIN_VALUE;
            this.f913f = false;
            this.f914g = false;
            if (FlexboxLayoutManager.this.i()) {
                if (FlexboxLayoutManager.this.f872b == 0) {
                    this.f912e = FlexboxLayoutManager.this.f871a == 1;
                    return;
                } else {
                    this.f912e = FlexboxLayoutManager.this.f872b == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f872b == 0) {
                this.f912e = FlexboxLayoutManager.this.f871a == 3;
            } else {
                this.f912e = FlexboxLayoutManager.this.f872b == 2;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f908a + ", mFlexLinePosition=" + this.f909b + ", mCoordinate=" + this.f910c + ", mPerpendicularCoordinate=" + this.f911d + ", mLayoutFromEnd=" + this.f912e + ", mValid=" + this.f913f + ", mAssignedFromSavedState=" + this.f914g + '}';
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f919d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f920e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f921f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f922g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f923h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f924i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f925j;

        private c() {
            this.f923h = 1;
            this.f924i = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean D(RecyclerView.State state, List list) {
            int i7;
            int i8 = this.f919d;
            return i8 >= 0 && i8 < state.getItemCount() && (i7 = this.f918c) >= 0 && i7 < list.size();
        }

        static /* synthetic */ int c(c cVar, int i7) {
            int i8 = cVar.f920e + i7;
            cVar.f920e = i8;
            return i8;
        }

        static /* synthetic */ int d(c cVar, int i7) {
            int i8 = cVar.f920e - i7;
            cVar.f920e = i8;
            return i8;
        }

        static /* synthetic */ int i(c cVar, int i7) {
            int i8 = cVar.f916a - i7;
            cVar.f916a = i8;
            return i8;
        }

        static /* synthetic */ int l(c cVar) {
            int i7 = cVar.f918c;
            cVar.f918c = i7 + 1;
            return i7;
        }

        static /* synthetic */ int m(c cVar) {
            int i7 = cVar.f918c;
            cVar.f918c = i7 - 1;
            return i7;
        }

        static /* synthetic */ int n(c cVar, int i7) {
            int i8 = cVar.f918c + i7;
            cVar.f918c = i8;
            return i8;
        }

        static /* synthetic */ int q(c cVar, int i7) {
            int i8 = cVar.f921f + i7;
            cVar.f921f = i8;
            return i8;
        }

        static /* synthetic */ int u(c cVar, int i7) {
            int i8 = cVar.f919d + i7;
            cVar.f919d = i8;
            return i8;
        }

        static /* synthetic */ int v(c cVar, int i7) {
            int i8 = cVar.f919d - i7;
            cVar.f919d = i8;
            return i8;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f916a + ", mFlexLinePosition=" + this.f918c + ", mPosition=" + this.f919d + ", mOffset=" + this.f920e + ", mScrollingOffset=" + this.f921f + ", mLastScrollDelta=" + this.f922g + ", mItemDirection=" + this.f923h + ", mLayoutDirection=" + this.f924i + '}';
        }
    }

    public FlexboxLayoutManager(Context context, int i7) {
        this(context, i7, 1);
    }

    private View A(int i7, int i8, boolean z7) {
        int i9 = i8 > i7 ? 1 : -1;
        while (i7 != i8) {
            View childAt = getChildAt(i7);
            if (L(childAt, z7)) {
                return childAt;
            }
            i7 += i9;
        }
        return null;
    }

    private View B(int i7, int i8, int i9) {
        int position;
        u();
        ensureLayoutState();
        int startAfterPadding = this.f884n.getStartAfterPadding();
        int endAfterPadding = this.f884n.getEndAfterPadding();
        int i10 = i8 > i7 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i7 != i8) {
            View childAt = getChildAt(i7);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i9) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f884n.getDecoratedStart(childAt) >= startAfterPadding && this.f884n.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i7 += i10;
        }
        return view != null ? view : view2;
    }

    private int C(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    private int D(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    private int E(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    private int F(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    private int I(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i7 == 0) {
            return 0;
        }
        u();
        int i8 = 1;
        this.f882l.f925j = true;
        boolean z7 = !i() && this.f876f;
        if (!z7 ? i7 <= 0 : i7 >= 0) {
            i8 = -1;
        }
        int iAbs = Math.abs(i7);
        c0(i8, iAbs);
        int iV = this.f882l.f921f + v(recycler, state, this.f882l);
        if (iV < 0) {
            return 0;
        }
        if (z7) {
            if (iAbs > iV) {
                i7 = (-i8) * iV;
            }
        } else if (iAbs > iV) {
            i7 = i8 * iV;
        }
        this.f884n.offsetChildren(-i7);
        this.f882l.f922g = i7;
        return i7;
    }

    private int J(int i7) {
        int iMin;
        if (getChildCount() == 0 || i7 == 0) {
            return 0;
        }
        u();
        boolean zI = i();
        View view = this.f894x;
        int width = zI ? view.getWidth() : view.getHeight();
        int width2 = zI ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i7);
            if (i7 < 0) {
                iMin = Math.min((width2 + this.f883m.f911d) - width, iAbs);
            } else {
                if (this.f883m.f911d + i7 <= 0) {
                    return i7;
                }
                iMin = this.f883m.f911d;
            }
        } else {
            if (i7 > 0) {
                return Math.min((width2 - this.f883m.f911d) - width, i7);
            }
            if (this.f883m.f911d + i7 >= 0) {
                return i7;
            }
            iMin = this.f883m.f911d;
        }
        return -iMin;
    }

    private boolean L(View view, boolean z7) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iD = D(view);
        int iF = F(view);
        int iE = E(view);
        int iC = C(view);
        return z7 ? (paddingLeft <= iD && width >= iE) && (paddingTop <= iF && height >= iC) : (iD >= width || iE >= paddingLeft) && (iF >= height || iC >= paddingTop);
    }

    private int M(com.google.android.flexbox.b bVar, c cVar) {
        return i() ? N(bVar, cVar) : O(bVar, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int N(com.google.android.flexbox.b r22, com.google.android.flexbox.FlexboxLayoutManager.c r23) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.N(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int O(com.google.android.flexbox.b r26, com.google.android.flexbox.FlexboxLayoutManager.c r27) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.O(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    private void P(RecyclerView.Recycler recycler, c cVar) {
        if (cVar.f925j) {
            if (cVar.f924i == -1) {
                Q(recycler, cVar);
            } else {
                R(recycler, cVar);
            }
        }
    }

    private void Q(RecyclerView.Recycler recycler, c cVar) {
        int childCount;
        int i7;
        View childAt;
        int i8;
        if (cVar.f921f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(childCount - 1)) == null || (i8 = this.f879i.f946c[getPosition(childAt)]) == -1) {
            return;
        }
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) this.f878h.get(i8);
        int i9 = i7;
        while (true) {
            if (i9 < 0) {
                break;
            }
            View childAt2 = getChildAt(i9);
            if (childAt2 != null) {
                if (!r(childAt2, cVar.f921f)) {
                    break;
                }
                if (bVar.f940o != getPosition(childAt2)) {
                    continue;
                } else if (i8 <= 0) {
                    childCount = i9;
                    break;
                } else {
                    i8 += cVar.f924i;
                    bVar = (com.google.android.flexbox.b) this.f878h.get(i8);
                    childCount = i9;
                }
            }
            i9--;
        }
        recycleChildren(recycler, childCount, i7);
    }

    private void R(RecyclerView.Recycler recycler, c cVar) {
        int childCount;
        View childAt;
        if (cVar.f921f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        int i7 = this.f879i.f946c[getPosition(childAt)];
        int i8 = -1;
        if (i7 == -1) {
            return;
        }
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) this.f878h.get(i7);
        int i9 = 0;
        while (true) {
            if (i9 >= childCount) {
                break;
            }
            View childAt2 = getChildAt(i9);
            if (childAt2 != null) {
                if (!s(childAt2, cVar.f921f)) {
                    break;
                }
                if (bVar.f941p != getPosition(childAt2)) {
                    continue;
                } else if (i7 >= this.f878h.size() - 1) {
                    i8 = i9;
                    break;
                } else {
                    i7 += cVar.f924i;
                    bVar = (com.google.android.flexbox.b) this.f878h.get(i7);
                    i8 = i9;
                }
            }
            i9++;
        }
        recycleChildren(recycler, 0, i8);
    }

    private void S() {
        int heightMode = i() ? getHeightMode() : getWidthMode();
        this.f882l.f917b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    private void T() {
        int layoutDirection = getLayoutDirection();
        int i7 = this.f871a;
        if (i7 == 0) {
            this.f876f = layoutDirection == 1;
            this.f877g = this.f872b == 2;
            return;
        }
        if (i7 == 1) {
            this.f876f = layoutDirection != 1;
            this.f877g = this.f872b == 2;
            return;
        }
        if (i7 == 2) {
            boolean z7 = layoutDirection == 1;
            this.f876f = z7;
            if (this.f872b == 2) {
                this.f876f = !z7;
            }
            this.f877g = false;
            return;
        }
        if (i7 != 3) {
            this.f876f = false;
            this.f877g = false;
            return;
        }
        boolean z8 = layoutDirection == 1;
        this.f876f = z8;
        if (this.f872b == 2) {
            this.f876f = !z8;
        }
        this.f877g = true;
    }

    private boolean X(RecyclerView.State state, b bVar) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewY = bVar.f912e ? y(state.getItemCount()) : w(state.getItemCount());
        if (viewY == null) {
            return false;
        }
        bVar.s(viewY);
        if (state.isPreLayout() || !supportsPredictiveItemAnimations()) {
            return true;
        }
        if (this.f884n.getDecoratedStart(viewY) < this.f884n.getEndAfterPadding() && this.f884n.getDecoratedEnd(viewY) >= this.f884n.getStartAfterPadding()) {
            return true;
        }
        bVar.f910c = bVar.f912e ? this.f884n.getEndAfterPadding() : this.f884n.getStartAfterPadding();
        return true;
    }

    private boolean Y(RecyclerView.State state, b bVar, SavedState savedState) {
        int i7;
        View childAt;
        if (!state.isPreLayout() && (i7 = this.f887q) != -1) {
            if (i7 >= 0 && i7 < state.getItemCount()) {
                bVar.f908a = this.f887q;
                bVar.f909b = this.f879i.f946c[bVar.f908a];
                SavedState savedState2 = this.f886p;
                if (savedState2 != null && savedState2.F(state.getItemCount())) {
                    bVar.f910c = this.f884n.getStartAfterPadding() + savedState.f907b;
                    bVar.f914g = true;
                    bVar.f909b = -1;
                    return true;
                }
                if (this.f888r != Integer.MIN_VALUE) {
                    if (i() || !this.f876f) {
                        bVar.f910c = this.f884n.getStartAfterPadding() + this.f888r;
                    } else {
                        bVar.f910c = this.f888r - this.f884n.getEndPadding();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.f887q);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                        bVar.f912e = this.f887q < getPosition(childAt);
                    }
                    bVar.r();
                } else {
                    if (this.f884n.getDecoratedMeasurement(viewFindViewByPosition) > this.f884n.getTotalSpace()) {
                        bVar.r();
                        return true;
                    }
                    if (this.f884n.getDecoratedStart(viewFindViewByPosition) - this.f884n.getStartAfterPadding() < 0) {
                        bVar.f910c = this.f884n.getStartAfterPadding();
                        bVar.f912e = false;
                        return true;
                    }
                    if (this.f884n.getEndAfterPadding() - this.f884n.getDecoratedEnd(viewFindViewByPosition) < 0) {
                        bVar.f910c = this.f884n.getEndAfterPadding();
                        bVar.f912e = true;
                        return true;
                    }
                    bVar.f910c = bVar.f912e ? this.f884n.getDecoratedEnd(viewFindViewByPosition) + this.f884n.getTotalSpaceChange() : this.f884n.getDecoratedStart(viewFindViewByPosition);
                }
                return true;
            }
            this.f887q = -1;
            this.f888r = Integer.MIN_VALUE;
        }
        return false;
    }

    private void Z(RecyclerView.State state, b bVar) {
        if (Y(state, bVar, this.f886p) || X(state, bVar)) {
            return;
        }
        bVar.r();
        bVar.f908a = 0;
        bVar.f909b = 0;
    }

    private void a0(int i7) {
        if (i7 >= findLastVisibleItemPosition()) {
            return;
        }
        int childCount = getChildCount();
        this.f879i.t(childCount);
        this.f879i.u(childCount);
        this.f879i.s(childCount);
        if (i7 >= this.f879i.f946c.length) {
            return;
        }
        this.f895y = i7;
        View childClosestToStart = getChildClosestToStart();
        if (childClosestToStart == null) {
            return;
        }
        this.f887q = getPosition(childClosestToStart);
        if (i() || !this.f876f) {
            this.f888r = this.f884n.getDecoratedStart(childClosestToStart) - this.f884n.getStartAfterPadding();
        } else {
            this.f888r = this.f884n.getDecoratedEnd(childClosestToStart) + this.f884n.getEndPadding();
        }
    }

    private void b0(int i7) {
        int i8;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z7 = false;
        if (i()) {
            int i9 = this.f889s;
            if (i9 != Integer.MIN_VALUE && i9 != width) {
                z7 = true;
            }
            i8 = this.f882l.f917b ? this.f893w.getResources().getDisplayMetrics().heightPixels : this.f882l.f916a;
        } else {
            int i10 = this.f890t;
            if (i10 != Integer.MIN_VALUE && i10 != height) {
                z7 = true;
            }
            i8 = this.f882l.f917b ? this.f893w.getResources().getDisplayMetrics().widthPixels : this.f882l.f916a;
        }
        int i11 = i8;
        this.f889s = width;
        this.f890t = height;
        int i12 = this.f895y;
        if (i12 == -1 && (this.f887q != -1 || z7)) {
            if (this.f883m.f912e) {
                return;
            }
            this.f878h.clear();
            this.f896z.a();
            if (i()) {
                this.f879i.e(this.f896z, iMakeMeasureSpec, iMakeMeasureSpec2, i11, this.f883m.f908a, this.f878h);
            } else {
                this.f879i.h(this.f896z, iMakeMeasureSpec, iMakeMeasureSpec2, i11, this.f883m.f908a, this.f878h);
            }
            this.f878h = this.f896z.f949a;
            this.f879i.p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f879i.X();
            b bVar = this.f883m;
            bVar.f909b = this.f879i.f946c[bVar.f908a];
            this.f882l.f918c = this.f883m.f909b;
            return;
        }
        int iMin = i12 != -1 ? Math.min(i12, this.f883m.f908a) : this.f883m.f908a;
        this.f896z.a();
        if (i()) {
            if (this.f878h.size() > 0) {
                this.f879i.j(this.f878h, iMin);
                this.f879i.b(this.f896z, iMakeMeasureSpec, iMakeMeasureSpec2, i11, iMin, this.f883m.f908a, this.f878h);
            } else {
                this.f879i.s(i7);
                this.f879i.d(this.f896z, iMakeMeasureSpec, iMakeMeasureSpec2, i11, 0, this.f878h);
            }
        } else if (this.f878h.size() > 0) {
            this.f879i.j(this.f878h, iMin);
            this.f879i.b(this.f896z, iMakeMeasureSpec2, iMakeMeasureSpec, i11, iMin, this.f883m.f908a, this.f878h);
        } else {
            this.f879i.s(i7);
            this.f879i.g(this.f896z, iMakeMeasureSpec, iMakeMeasureSpec2, i11, 0, this.f878h);
        }
        this.f878h = this.f896z.f949a;
        this.f879i.q(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
        this.f879i.Y(iMin);
    }

    private void c0(int i7, int i8) {
        this.f882l.f924i = i7;
        boolean zI = i();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z7 = !zI && this.f876f;
        if (i7 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.f882l.f920e = this.f884n.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View viewZ = z(childAt, (com.google.android.flexbox.b) this.f878h.get(this.f879i.f946c[position]));
            this.f882l.f923h = 1;
            c cVar = this.f882l;
            cVar.f919d = position + cVar.f923h;
            if (this.f879i.f946c.length <= this.f882l.f919d) {
                this.f882l.f918c = -1;
            } else {
                c cVar2 = this.f882l;
                cVar2.f918c = this.f879i.f946c[cVar2.f919d];
            }
            if (z7) {
                this.f882l.f920e = this.f884n.getDecoratedStart(viewZ);
                this.f882l.f921f = (-this.f884n.getDecoratedStart(viewZ)) + this.f884n.getStartAfterPadding();
                c cVar3 = this.f882l;
                cVar3.f921f = Math.max(cVar3.f921f, 0);
            } else {
                this.f882l.f920e = this.f884n.getDecoratedEnd(viewZ);
                this.f882l.f921f = this.f884n.getDecoratedEnd(viewZ) - this.f884n.getEndAfterPadding();
            }
            if ((this.f882l.f918c == -1 || this.f882l.f918c > this.f878h.size() - 1) && this.f882l.f919d <= getFlexItemCount()) {
                int i9 = i8 - this.f882l.f921f;
                this.f896z.a();
                if (i9 > 0) {
                    if (zI) {
                        this.f879i.d(this.f896z, iMakeMeasureSpec, iMakeMeasureSpec2, i9, this.f882l.f919d, this.f878h);
                    } else {
                        this.f879i.g(this.f896z, iMakeMeasureSpec, iMakeMeasureSpec2, i9, this.f882l.f919d, this.f878h);
                    }
                    this.f879i.q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f882l.f919d);
                    this.f879i.Y(this.f882l.f919d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.f882l.f920e = this.f884n.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View viewX = x(childAt2, (com.google.android.flexbox.b) this.f878h.get(this.f879i.f946c[position2]));
            this.f882l.f923h = 1;
            int i10 = this.f879i.f946c[position2];
            if (i10 == -1) {
                i10 = 0;
            }
            if (i10 > 0) {
                this.f882l.f919d = position2 - ((com.google.android.flexbox.b) this.f878h.get(i10 - 1)).b();
            } else {
                this.f882l.f919d = -1;
            }
            this.f882l.f918c = i10 > 0 ? i10 - 1 : 0;
            if (z7) {
                this.f882l.f920e = this.f884n.getDecoratedEnd(viewX);
                this.f882l.f921f = this.f884n.getDecoratedEnd(viewX) - this.f884n.getEndAfterPadding();
                c cVar4 = this.f882l;
                cVar4.f921f = Math.max(cVar4.f921f, 0);
            } else {
                this.f882l.f920e = this.f884n.getDecoratedStart(viewX);
                this.f882l.f921f = (-this.f884n.getDecoratedStart(viewX)) + this.f884n.getStartAfterPadding();
            }
        }
        c cVar5 = this.f882l;
        cVar5.f916a = i8 - cVar5.f921f;
    }

    private int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        u();
        View viewW = w(itemCount);
        View viewY = y(itemCount);
        if (state.getItemCount() == 0 || viewW == null || viewY == null) {
            return 0;
        }
        return Math.min(this.f884n.getTotalSpace(), this.f884n.getDecoratedEnd(viewY) - this.f884n.getDecoratedStart(viewW));
    }

    private int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewW = w(itemCount);
        View viewY = y(itemCount);
        if (state.getItemCount() != 0 && viewW != null && viewY != null) {
            int position = getPosition(viewW);
            int position2 = getPosition(viewY);
            int iAbs = Math.abs(this.f884n.getDecoratedEnd(viewY) - this.f884n.getDecoratedStart(viewW));
            int i7 = this.f879i.f946c[position];
            if (i7 != 0 && i7 != -1) {
                return Math.round((i7 * (iAbs / ((r4[position2] - i7) + 1))) + (this.f884n.getStartAfterPadding() - this.f884n.getDecoratedStart(viewW)));
            }
        }
        return 0;
    }

    private int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewW = w(itemCount);
        View viewY = y(itemCount);
        if (state.getItemCount() == 0 || viewW == null || viewY == null) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.f884n.getDecoratedEnd(viewY) - this.f884n.getDecoratedStart(viewW)) / ((findLastVisibleItemPosition() - iFindFirstVisibleItemPosition) + 1)) * state.getItemCount());
    }

    private void d0(b bVar, boolean z7, boolean z8) {
        if (z8) {
            S();
        } else {
            this.f882l.f917b = false;
        }
        if (i() || !this.f876f) {
            this.f882l.f916a = this.f884n.getEndAfterPadding() - bVar.f910c;
        } else {
            this.f882l.f916a = bVar.f910c - getPaddingRight();
        }
        this.f882l.f919d = bVar.f908a;
        this.f882l.f923h = 1;
        this.f882l.f924i = 1;
        this.f882l.f920e = bVar.f910c;
        this.f882l.f921f = Integer.MIN_VALUE;
        this.f882l.f918c = bVar.f909b;
        if (!z7 || this.f878h.size() <= 1 || bVar.f909b < 0 || bVar.f909b >= this.f878h.size() - 1) {
            return;
        }
        com.google.android.flexbox.b bVar2 = (com.google.android.flexbox.b) this.f878h.get(bVar.f909b);
        c.l(this.f882l);
        c.u(this.f882l, bVar2.b());
    }

    private void e0(b bVar, boolean z7, boolean z8) {
        if (z8) {
            S();
        } else {
            this.f882l.f917b = false;
        }
        if (i() || !this.f876f) {
            this.f882l.f916a = bVar.f910c - this.f884n.getStartAfterPadding();
        } else {
            this.f882l.f916a = (this.f894x.getWidth() - bVar.f910c) - this.f884n.getStartAfterPadding();
        }
        this.f882l.f919d = bVar.f908a;
        this.f882l.f923h = 1;
        this.f882l.f924i = -1;
        this.f882l.f920e = bVar.f910c;
        this.f882l.f921f = Integer.MIN_VALUE;
        this.f882l.f918c = bVar.f909b;
        if (!z7 || bVar.f909b <= 0 || this.f878h.size() <= bVar.f909b) {
            return;
        }
        com.google.android.flexbox.b bVar2 = (com.google.android.flexbox.b) this.f878h.get(bVar.f909b);
        c.m(this.f882l);
        c.v(this.f882l, bVar2.b());
    }

    private void ensureLayoutState() {
        if (this.f882l == null) {
            this.f882l = new c();
        }
    }

    private int fixLayoutEndGap(int i7, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z7) {
        int I;
        int endAfterPadding;
        if (i() || !this.f876f) {
            int endAfterPadding2 = this.f884n.getEndAfterPadding() - i7;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            I = -I(-endAfterPadding2, recycler, state);
        } else {
            int startAfterPadding = i7 - this.f884n.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            I = I(startAfterPadding, recycler, state);
        }
        int i8 = i7 + I;
        if (!z7 || (endAfterPadding = this.f884n.getEndAfterPadding() - i8) <= 0) {
            return I;
        }
        this.f884n.offsetChildren(endAfterPadding);
        return endAfterPadding + I;
    }

    private int fixLayoutStartGap(int i7, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z7) {
        int I;
        int startAfterPadding;
        if (i() || !this.f876f) {
            int startAfterPadding2 = i7 - this.f884n.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            I = -I(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.f884n.getEndAfterPadding() - i7;
            if (endAfterPadding <= 0) {
                return 0;
            }
            I = I(-endAfterPadding, recycler, state);
        }
        int i8 = i7 + I;
        if (!z7 || (startAfterPadding = i8 - this.f884n.getStartAfterPadding()) <= 0) {
            return I;
        }
        this.f884n.offsetChildren(-startAfterPadding);
        return I - startAfterPadding;
    }

    private View getChildClosestToStart() {
        return getChildAt(0);
    }

    private static boolean isMeasurementUpToDate(int i7, int i8, int i9) {
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        if (i9 > 0 && i7 != i9) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i7;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i7;
        }
        return true;
    }

    private boolean r(View view, int i7) {
        return (i() || !this.f876f) ? this.f884n.getDecoratedStart(view) >= this.f884n.getEnd() - i7 : this.f884n.getDecoratedEnd(view) <= i7;
    }

    private void recycleChildren(RecyclerView.Recycler recycler, int i7, int i8) {
        while (i8 >= i7) {
            removeAndRecycleViewAt(i8, recycler);
            i8--;
        }
    }

    private boolean s(View view, int i7) {
        return (i() || !this.f876f) ? this.f884n.getDecoratedEnd(view) <= i7 : this.f884n.getEnd() - this.f884n.getDecoratedStart(view) <= i7;
    }

    private boolean shouldMeasureChild(View view, int i7, int i8, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i7, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i8, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    private void t() {
        this.f878h.clear();
        this.f883m.t();
        this.f883m.f911d = 0;
    }

    private void u() {
        if (this.f884n != null) {
            return;
        }
        if (i()) {
            if (this.f872b == 0) {
                this.f884n = OrientationHelper.createHorizontalHelper(this);
                this.f885o = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.f884n = OrientationHelper.createVerticalHelper(this);
                this.f885o = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.f872b == 0) {
            this.f884n = OrientationHelper.createVerticalHelper(this);
            this.f885o = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.f884n = OrientationHelper.createHorizontalHelper(this);
            this.f885o = OrientationHelper.createVerticalHelper(this);
        }
    }

    private int v(RecyclerView.Recycler recycler, RecyclerView.State state, c cVar) {
        if (cVar.f921f != Integer.MIN_VALUE) {
            if (cVar.f916a < 0) {
                c.q(cVar, cVar.f916a);
            }
            P(recycler, cVar);
        }
        int i7 = cVar.f916a;
        int iA = cVar.f916a;
        boolean zI = i();
        int iM = 0;
        while (true) {
            if ((iA <= 0 && !this.f882l.f917b) || !cVar.D(state, this.f878h)) {
                break;
            }
            com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) this.f878h.get(cVar.f918c);
            cVar.f919d = bVar.f940o;
            iM += M(bVar, cVar);
            if (zI || !this.f876f) {
                c.c(cVar, bVar.a() * cVar.f924i);
            } else {
                c.d(cVar, bVar.a() * cVar.f924i);
            }
            iA -= bVar.a();
        }
        c.i(cVar, iM);
        if (cVar.f921f != Integer.MIN_VALUE) {
            c.q(cVar, iM);
            if (cVar.f916a < 0) {
                c.q(cVar, cVar.f916a);
            }
            P(recycler, cVar);
        }
        return i7 - cVar.f916a;
    }

    private View w(int i7) {
        View viewB = B(0, getChildCount(), i7);
        if (viewB == null) {
            return null;
        }
        int i8 = this.f879i.f946c[getPosition(viewB)];
        if (i8 == -1) {
            return null;
        }
        return x(viewB, (com.google.android.flexbox.b) this.f878h.get(i8));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.View x(android.view.View r6, com.google.android.flexbox.b r7) {
        /*
            r5 = this;
            boolean r0 = r5.i()
            int r7 = r7.f933h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.getChildAt(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.f876f
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f884n
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f884n
            int r4 = r4.getDecoratedEnd(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f884n
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f884n
            int r4 = r4.getDecoratedStart(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.x(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    private View y(int i7) {
        View viewB = B(getChildCount() - 1, -1, i7);
        if (viewB == null) {
            return null;
        }
        return z(viewB, (com.google.android.flexbox.b) this.f878h.get(this.f879i.f946c[getPosition(viewB)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.View z(android.view.View r6, com.google.android.flexbox.b r7) {
        /*
            r5 = this;
            boolean r0 = r5.i()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-2)
            int r2 = r5.getChildCount()
            int r7 = r7.f933h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.getChildAt(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.f876f
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f884n
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f884n
            int r4 = r4.getDecoratedStart(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f884n
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f884n
            int r4 = r4.getDecoratedEnd(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.z(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    public List G() {
        ArrayList arrayList = new ArrayList(this.f878h.size());
        int size = this.f878h.size();
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) this.f878h.get(i7);
            if (bVar.b() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    int H(int i7) {
        return this.f879i.f946c[i7];
    }

    boolean K() {
        return this.f876f;
    }

    public void U(int i7) {
        int i8 = this.f874d;
        if (i8 != i7) {
            if (i8 == 4 || i7 == 4) {
                removeAllViews();
                t();
            }
            this.f874d = i7;
            requestLayout();
        }
    }

    public void V(int i7) {
        if (this.f871a != i7) {
            removeAllViews();
            this.f871a = i7;
            this.f884n = null;
            this.f885o = null;
            t();
            requestLayout();
        }
    }

    public void W(int i7) {
        if (i7 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i8 = this.f872b;
        if (i8 != i7) {
            if (i8 == 0 || i7 == 0) {
                removeAllViews();
                t();
            }
            this.f872b = i7;
            this.f884n = null;
            this.f885o = null;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public View a(int i7) {
        View view = (View) this.f892v.get(i7);
        return view != null ? view : this.f880j.getViewForPosition(i7);
    }

    @Override // com.google.android.flexbox.a
    public int b(View view, int i7, int i8) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (i()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // com.google.android.flexbox.a
    public int c(int i7, int i8, int i9) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i8, i9, canScrollVertically());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.f872b == 0) {
            return i();
        }
        if (i()) {
            int width = getWidth();
            View view = this.f894x;
            if (width <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.f872b == 0) {
            return !i();
        }
        if (i()) {
            return true;
        }
        int height = getHeight();
        View view = this.f894x;
        return height > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i7) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i8 = i7 < getPosition(childAt) ? -1 : 1;
        return i() ? new PointF(0.0f, i8) : new PointF(i8, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // com.google.android.flexbox.a
    public void d(View view, int i7, int i8, com.google.android.flexbox.b bVar) {
        calculateItemDecorationsForChild(view, A);
        if (i()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            bVar.f930e += leftDecorationWidth;
            bVar.f931f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            bVar.f930e += topDecorationHeight;
            bVar.f931f += topDecorationHeight;
        }
    }

    @Override // com.google.android.flexbox.a
    public void e(com.google.android.flexbox.b bVar) {
    }

    @Override // com.google.android.flexbox.a
    public View f(int i7) {
        return a(i7);
    }

    public int findFirstVisibleItemPosition() {
        View viewA = A(0, getChildCount(), false);
        if (viewA == null) {
            return -1;
        }
        return getPosition(viewA);
    }

    public int findLastVisibleItemPosition() {
        View viewA = A(getChildCount() - 1, -1, false);
        if (viewA == null) {
            return -1;
        }
        return getPosition(viewA);
    }

    @Override // com.google.android.flexbox.a
    public int g(int i7, int i8, int i9) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i8, i9, canScrollHorizontally());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f874d;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f871a;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return this.f881k.getItemCount();
    }

    @Override // com.google.android.flexbox.a
    public List getFlexLinesInternal() {
        return this.f878h;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f872b;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        if (this.f878h.size() == 0) {
            return 0;
        }
        int size = this.f878h.size();
        int iMax = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < size; i7++) {
            iMax = Math.max(iMax, ((com.google.android.flexbox.b) this.f878h.get(i7)).f930e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f875e;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f878h.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            i7 += ((com.google.android.flexbox.b) this.f878h.get(i8)).f932g;
        }
        return i7;
    }

    @Override // com.google.android.flexbox.a
    public void h(int i7, View view) {
        this.f892v.put(i7, view);
    }

    @Override // com.google.android.flexbox.a
    public boolean i() {
        int i7 = this.f871a;
        return i7 == 0 || i7 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // com.google.android.flexbox.a
    public int j(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (i()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f894x = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f891u) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i7, int i8) {
        super.onItemsAdded(recyclerView, i7, i8);
        a0(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i7, int i8, int i9) {
        super.onItemsMoved(recyclerView, i7, i8, i9);
        a0(Math.min(i7, i8));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i7, int i8) {
        super.onItemsRemoved(recyclerView, i7, i8);
        a0(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i7, int i8, Object obj) {
        super.onItemsUpdated(recyclerView, i7, i8, obj);
        a0(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i7;
        int i8;
        this.f880j = recycler;
        this.f881k = state;
        int itemCount = state.getItemCount();
        if (itemCount == 0 && state.isPreLayout()) {
            return;
        }
        T();
        u();
        ensureLayoutState();
        this.f879i.t(itemCount);
        this.f879i.u(itemCount);
        this.f879i.s(itemCount);
        this.f882l.f925j = false;
        SavedState savedState = this.f886p;
        if (savedState != null && savedState.F(itemCount)) {
            this.f887q = this.f886p.f906a;
        }
        if (!this.f883m.f913f || this.f887q != -1 || this.f886p != null) {
            this.f883m.t();
            Z(state, this.f883m);
            this.f883m.f913f = true;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f883m.f912e) {
            e0(this.f883m, false, true);
        } else {
            d0(this.f883m, false, true);
        }
        b0(itemCount);
        v(recycler, state, this.f882l);
        if (this.f883m.f912e) {
            i8 = this.f882l.f920e;
            d0(this.f883m, true, false);
            v(recycler, state, this.f882l);
            i7 = this.f882l.f920e;
        } else {
            i7 = this.f882l.f920e;
            e0(this.f883m, true, false);
            v(recycler, state, this.f882l);
            i8 = this.f882l.f920e;
        }
        if (getChildCount() > 0) {
            if (this.f883m.f912e) {
                fixLayoutStartGap(i8 + fixLayoutEndGap(i7, recycler, state, true), recycler, state, false);
            } else {
                fixLayoutEndGap(i7 + fixLayoutStartGap(i8, recycler, state, true), recycler, state, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f886p = null;
        this.f887q = -1;
        this.f888r = Integer.MIN_VALUE;
        this.f895y = -1;
        this.f883m.t();
        this.f892v.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f886p = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.f886p != null) {
            return new SavedState(this.f886p);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            View childClosestToStart = getChildClosestToStart();
            savedState.f906a = getPosition(childClosestToStart);
            savedState.f907b = this.f884n.getDecoratedStart(childClosestToStart) - this.f884n.getStartAfterPadding();
        } else {
            savedState.G();
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!i() || this.f872b == 0) {
            int I = I(i7, recycler, state);
            this.f892v.clear();
            return I;
        }
        int iJ = J(i7);
        b.l(this.f883m, iJ);
        this.f885o.offsetChildren(-iJ);
        return iJ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i7) {
        this.f887q = i7;
        this.f888r = Integer.MIN_VALUE;
        SavedState savedState = this.f886p;
        if (savedState != null) {
            savedState.G();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (i() || (this.f872b == 0 && !i())) {
            int I = I(i7, recycler, state);
            this.f892v.clear();
            return I;
        }
        int iJ = J(i7);
        b.l(this.f883m, iJ);
        this.f885o.offsetChildren(-iJ);
        return iJ;
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List list) {
        this.f878h = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i7) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i7);
        startSmoothScroll(linearSmoothScroller);
    }

    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f907b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean F(int i7) {
            int i8 = this.f906a;
            return i8 >= 0 && i8 < i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G() {
            this.f906a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f906a + ", mAnchorOffset=" + this.f907b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeInt(this.f906a);
            parcel.writeInt(this.f907b);
        }

        SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.f906a = parcel.readInt();
            this.f907b = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.f906a = savedState.f906a;
            this.f907b = savedState.f907b;
        }
    }

    public FlexboxLayoutManager(Context context, int i7, int i8) {
        this.f875e = -1;
        this.f878h = new ArrayList();
        this.f879i = new com.google.android.flexbox.c(this);
        this.f883m = new b();
        this.f887q = -1;
        this.f888r = Integer.MIN_VALUE;
        this.f889s = Integer.MIN_VALUE;
        this.f890t = Integer.MIN_VALUE;
        this.f892v = new SparseArray();
        this.f895y = -1;
        this.f896z = new c.b();
        V(i7);
        W(i8);
        U(4);
        this.f893w = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i7, int i8) {
        super.onItemsUpdated(recyclerView, i7, i8);
        a0(i7);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f901e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f902f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f903g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f904h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f905i;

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
            this.f897a = 0.0f;
            this.f898b = 1.0f;
            this.f899c = -1;
            this.f900d = -1.0f;
            this.f903g = ViewCompat.MEASURED_SIZE_MASK;
            this.f904h = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int a() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int b() {
            return this.f902f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int c() {
            return this.f901e;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void e(int i7) {
            this.f902f = i7;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float f() {
            return this.f897a;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float k() {
            return this.f900d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int m() {
            return this.f899c;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float n() {
            return this.f898b;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int p() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean r() {
            return this.f905i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int s() {
            return this.f904h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void t(int i7) {
            this.f901e = i7;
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
            parcel.writeFloat(this.f897a);
            parcel.writeFloat(this.f898b);
            parcel.writeInt(this.f899c);
            parcel.writeFloat(this.f900d);
            parcel.writeInt(this.f901e);
            parcel.writeInt(this.f902f);
            parcel.writeInt(this.f903g);
            parcel.writeInt(this.f904h);
            parcel.writeByte(this.f905i ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        public int y() {
            return this.f903g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int z() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        public LayoutParams(int i7, int i8) {
            super(i7, i8);
            this.f897a = 0.0f;
            this.f898b = 1.0f;
            this.f899c = -1;
            this.f900d = -1.0f;
            this.f903g = ViewCompat.MEASURED_SIZE_MASK;
            this.f904h = ViewCompat.MEASURED_SIZE_MASK;
        }

        protected LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f897a = 0.0f;
            this.f898b = 1.0f;
            this.f899c = -1;
            this.f900d = -1.0f;
            this.f903g = ViewCompat.MEASURED_SIZE_MASK;
            this.f904h = ViewCompat.MEASURED_SIZE_MASK;
            this.f897a = parcel.readFloat();
            this.f898b = parcel.readFloat();
            this.f899c = parcel.readInt();
            this.f900d = parcel.readFloat();
            this.f901e = parcel.readInt();
            this.f902f = parcel.readInt();
            this.f903g = parcel.readInt();
            this.f904h = parcel.readInt();
            this.f905i = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i7, int i8) {
        this.f875e = -1;
        this.f878h = new ArrayList();
        this.f879i = new com.google.android.flexbox.c(this);
        this.f883m = new b();
        this.f887q = -1;
        this.f888r = Integer.MIN_VALUE;
        this.f889s = Integer.MIN_VALUE;
        this.f890t = Integer.MIN_VALUE;
        this.f892v = new SparseArray();
        this.f895y = -1;
        this.f896z = new c.b();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i7, i8);
        int i9 = properties.orientation;
        if (i9 != 0) {
            if (i9 == 1) {
                if (properties.reverseLayout) {
                    V(3);
                } else {
                    V(2);
                }
            }
        } else if (properties.reverseLayout) {
            V(1);
        } else {
            V(0);
        }
        W(1);
        U(4);
        this.f893w = context;
    }
}
