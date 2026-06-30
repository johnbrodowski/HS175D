package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f<S> extends com.google.android.material.datepicker.l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Object f1924l = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final Object f1925m = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final Object f1926n = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Object f1927o = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DateSelector f1929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CalendarConstraints f1930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Month f1931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f1932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.material.datepicker.b f1933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RecyclerView f1934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f1935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f1936j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f1937k;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1938a;

        a(int i7) {
            this.f1938a = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f1935i.smoothScrollToPosition(this.f1938a);
        }
    }

    class b extends AccessibilityDelegateCompat {
        b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionInfo(null);
        }
    }

    class c extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1941a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i7, boolean z7, int i8) {
            super(context, i7, z7);
            this.f1941a = i8;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
            if (this.f1941a == 0) {
                iArr[0] = f.this.f1935i.getWidth();
                iArr[1] = f.this.f1935i.getWidth();
            } else {
                iArr[0] = f.this.f1935i.getHeight();
                iArr[1] = f.this.f1935i.getHeight();
            }
        }
    }

    class d implements l {
        d() {
        }

        @Override // com.google.android.material.datepicker.f.l
        public void a(long j7) {
            if (f.this.f1930d.E().j(j7)) {
                f.this.f1929c.w(j7);
                Iterator it = f.this.f2002a.iterator();
                while (it.hasNext()) {
                    ((com.google.android.material.datepicker.k) it.next()).b(f.this.f1929c.q());
                }
                f.this.f1935i.getAdapter().notifyDataSetChanged();
                if (f.this.f1934h != null) {
                    f.this.f1934h.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    class e extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f1944a = o.l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f1945b = o.l();

        e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            if ((recyclerView.getAdapter() instanceof p) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                p pVar = (p) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (Pair pair : f.this.f1929c.i()) {
                    F f7 = pair.first;
                    if (f7 != 0 && pair.second != null) {
                        this.f1944a.setTimeInMillis(((Long) f7).longValue());
                        this.f1945b.setTimeInMillis(((Long) pair.second).longValue());
                        int iC = pVar.c(this.f1944a.get(1));
                        int iC2 = pVar.c(this.f1945b.get(1));
                        View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iC);
                        View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iC2);
                        int spanCount = iC / gridLayoutManager.getSpanCount();
                        int spanCount2 = iC2 / gridLayoutManager.getSpanCount();
                        int i7 = spanCount;
                        while (i7 <= spanCount2) {
                            if (gridLayoutManager.findViewByPosition(gridLayoutManager.getSpanCount() * i7) != null) {
                                canvas.drawRect(i7 == spanCount ? viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2) : 0, r9.getTop() + f.this.f1933g.f1905d.c(), i7 == spanCount2 ? viewFindViewByPosition2.getLeft() + (viewFindViewByPosition2.getWidth() / 2) : recyclerView.getWidth(), r9.getBottom() - f.this.f1933g.f1905d.b(), f.this.f1933g.f1909h);
                            }
                            i7++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.f$f, reason: collision with other inner class name */
    class C0022f extends AccessibilityDelegateCompat {
        C0022f() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setHintText(f.this.f1937k.getVisibility() == 0 ? f.this.getString(R$string.mtrl_picker_toggle_to_year_selection) : f.this.getString(R$string.mtrl_picker_toggle_to_day_selection));
        }
    }

    class g extends RecyclerView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.j f1948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f1949b;

        g(com.google.android.material.datepicker.j jVar, MaterialButton materialButton) {
            this.f1948a = jVar;
            this.f1949b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i7) {
            if (i7 == 0) {
                recyclerView.announceForAccessibility(this.f1949b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i7, int i8) {
            int iFindFirstVisibleItemPosition = i7 < 0 ? f.this.r().findFirstVisibleItemPosition() : f.this.r().findLastVisibleItemPosition();
            f.this.f1931e = this.f1948a.b(iFindFirstVisibleItemPosition);
            this.f1949b.setText(this.f1948a.c(iFindFirstVisibleItemPosition));
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f.this.w();
        }
    }

    class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.j f1952a;

        i(com.google.android.material.datepicker.j jVar) {
            this.f1952a = jVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindFirstVisibleItemPosition = f.this.r().findFirstVisibleItemPosition() + 1;
            if (iFindFirstVisibleItemPosition < f.this.f1935i.getAdapter().getItemCount()) {
                f.this.u(this.f1952a.b(iFindFirstVisibleItemPosition));
            }
        }
    }

    class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.j f1954a;

        j(com.google.android.material.datepicker.j jVar) {
            this.f1954a = jVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindLastVisibleItemPosition = f.this.r().findLastVisibleItemPosition() - 1;
            if (iFindLastVisibleItemPosition >= 0) {
                f.this.u(this.f1954a.b(iFindLastVisibleItemPosition));
            }
        }
    }

    enum k {
        DAY,
        YEAR
    }

    interface l {
        void a(long j7);
    }

    private void k(View view, com.google.android.material.datepicker.j jVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(R$id.month_navigation_fragment_toggle);
        materialButton.setTag(f1927o);
        ViewCompat.setAccessibilityDelegate(materialButton, new C0022f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(R$id.month_navigation_previous);
        materialButton2.setTag(f1925m);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(R$id.month_navigation_next);
        materialButton3.setTag(f1926n);
        this.f1936j = view.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f1937k = view.findViewById(R$id.mtrl_calendar_day_selector_frame);
        v(k.DAY);
        materialButton.setText(this.f1931e.G(view.getContext()));
        this.f1935i.addOnScrollListener(new g(jVar, materialButton));
        materialButton.setOnClickListener(new h());
        materialButton3.setOnClickListener(new i(jVar));
        materialButton2.setOnClickListener(new j(jVar));
    }

    private RecyclerView.ItemDecoration l() {
        return new e();
    }

    static int q(Context context) {
        return context.getResources().getDimensionPixelSize(R$dimen.mtrl_calendar_day_height);
    }

    public static f s(DateSelector dateSelector, int i7, CalendarConstraints calendarConstraints) {
        f fVar = new f();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i7);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.H());
        fVar.setArguments(bundle);
        return fVar;
    }

    private void t(int i7) {
        this.f1935i.post(new a(i7));
    }

    @Override // com.google.android.material.datepicker.l
    public boolean b(com.google.android.material.datepicker.k kVar) {
        return super.b(kVar);
    }

    CalendarConstraints m() {
        return this.f1930d;
    }

    com.google.android.material.datepicker.b n() {
        return this.f1933g;
    }

    Month o() {
        return this.f1931e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f1928b = bundle.getInt("THEME_RES_ID_KEY");
        this.f1929c = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f1930d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f1931e = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i7;
        int i8;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f1928b);
        this.f1933g = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month monthI = this.f1930d.I();
        if (com.google.android.material.datepicker.g.q(contextThemeWrapper)) {
            i7 = R$layout.mtrl_calendar_vertical;
            i8 = 1;
        } else {
            i7 = R$layout.mtrl_calendar_horizontal;
            i8 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i7, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(R$id.mtrl_calendar_days_of_week);
        ViewCompat.setAccessibilityDelegate(gridView, new b());
        gridView.setAdapter((ListAdapter) new com.google.android.material.datepicker.e());
        gridView.setNumColumns(monthI.f1875d);
        gridView.setEnabled(false);
        this.f1935i = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_months);
        this.f1935i.setLayoutManager(new c(getContext(), i8, false, i8));
        this.f1935i.setTag(f1924l);
        com.google.android.material.datepicker.j jVar = new com.google.android.material.datepicker.j(contextThemeWrapper, this.f1929c, this.f1930d, new d());
        this.f1935i.setAdapter(jVar);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f1934h = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f1934h.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f1934h.setAdapter(new p(this));
            this.f1934h.addItemDecoration(l());
        }
        if (viewInflate.findViewById(R$id.month_navigation_fragment_toggle) != null) {
            k(viewInflate, jVar);
        }
        if (!com.google.android.material.datepicker.g.q(contextThemeWrapper)) {
            new PagerSnapHelper().attachToRecyclerView(this.f1935i);
        }
        this.f1935i.scrollToPosition(jVar.d(this.f1931e));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f1928b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f1929c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f1930d);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f1931e);
    }

    public DateSelector p() {
        return this.f1929c;
    }

    LinearLayoutManager r() {
        return (LinearLayoutManager) this.f1935i.getLayoutManager();
    }

    void u(Month month) {
        com.google.android.material.datepicker.j jVar = (com.google.android.material.datepicker.j) this.f1935i.getAdapter();
        int iD = jVar.d(month);
        int iD2 = iD - jVar.d(this.f1931e);
        boolean z7 = Math.abs(iD2) > 3;
        boolean z8 = iD2 > 0;
        this.f1931e = month;
        if (z7 && z8) {
            this.f1935i.scrollToPosition(iD - 3);
            t(iD);
        } else if (!z7) {
            t(iD);
        } else {
            this.f1935i.scrollToPosition(iD + 3);
            t(iD);
        }
    }

    void v(k kVar) {
        this.f1932f = kVar;
        if (kVar == k.YEAR) {
            this.f1934h.getLayoutManager().scrollToPosition(((p) this.f1934h.getAdapter()).c(this.f1931e.f1874c));
            this.f1936j.setVisibility(0);
            this.f1937k.setVisibility(8);
        } else if (kVar == k.DAY) {
            this.f1936j.setVisibility(8);
            this.f1937k.setVisibility(0);
            u(this.f1931e);
        }
    }

    void w() {
        k kVar = this.f1932f;
        k kVar2 = k.YEAR;
        if (kVar == kVar2) {
            v(k.DAY);
        } else if (kVar == k.DAY) {
            v(kVar2);
        }
    }
}
