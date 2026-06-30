package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class i extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f1987f = o.l().getMaximum(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Month f1988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final DateSelector f1989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Collection f1990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f1991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final CalendarConstraints f1992e;

    i(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints) {
        this.f1988a = month;
        this.f1989b = dateSelector;
        this.f1992e = calendarConstraints;
        this.f1990c = dateSelector.o();
    }

    private void e(Context context) {
        if (this.f1991d == null) {
            this.f1991d = new b(context);
        }
    }

    private boolean h(long j7) {
        Iterator it = this.f1989b.o().iterator();
        while (it.hasNext()) {
            if (o.a(j7) == o.a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    private void k(TextView textView, long j7) {
        a aVar;
        if (textView == null) {
            return;
        }
        if (this.f1992e.E().j(j7)) {
            textView.setEnabled(true);
            aVar = h(j7) ? this.f1991d.f1903b : o.j().getTimeInMillis() == j7 ? this.f1991d.f1904c : this.f1991d.f1902a;
        } else {
            textView.setEnabled(false);
            aVar = this.f1991d.f1908g;
        }
        aVar.d(textView);
    }

    private void l(MaterialCalendarGridView materialCalendarGridView, long j7) {
        if (Month.B(j7).equals(this.f1988a)) {
            k((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(this.f1988a.F(j7)) - materialCalendarGridView.getFirstVisiblePosition()), j7);
        }
    }

    int a(int i7) {
        return b() + (i7 - 1);
    }

    int b() {
        return this.f1988a.D();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i7) {
        if (i7 < this.f1988a.D() || i7 > i()) {
            return null;
        }
        return Long.valueOf(this.f1988a.E(j(i7)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.e(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L1e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = com.google.android.material.R$layout.mtrl_calendar_day
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L1e:
            int r7 = r5.b()
            int r7 = r6 - r7
            if (r7 < 0) goto L75
            com.google.android.material.datepicker.Month r8 = r5.f1988a
            int r2 = r8.f1876e
            if (r7 < r2) goto L2d
            goto L75
        L2d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            com.google.android.material.datepicker.Month r8 = r5.f1988a
            long r7 = r8.E(r7)
            com.google.android.material.datepicker.Month r3 = r5.f1988a
            int r3 = r3.f1874c
            com.google.android.material.datepicker.Month r4 = com.google.android.material.datepicker.Month.C()
            int r4 = r4.f1874c
            if (r3 != r4) goto L67
            java.lang.String r7 = com.google.android.material.datepicker.d.g(r7)
            r0.setContentDescription(r7)
            goto L6e
        L67:
            java.lang.String r7 = com.google.android.material.datepicker.d.l(r7)
            r0.setContentDescription(r7)
        L6e:
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L7d
        L75:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
        L7d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L84
            return r0
        L84:
            long r6 = r6.longValue()
            r5.k(r0, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.i.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    boolean f(int i7) {
        return i7 % this.f1988a.f1875d == 0;
    }

    boolean g(int i7) {
        return (i7 + 1) % this.f1988a.f1875d == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f1988a.f1876e + b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7 / this.f1988a.f1875d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    int i() {
        return (this.f1988a.D() + this.f1988a.f1876e) - 1;
    }

    int j(int i7) {
        return (i7 - this.f1988a.D()) + 1;
    }

    public void m(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f1990c.iterator();
        while (it.hasNext()) {
            l(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        DateSelector dateSelector = this.f1989b;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.o().iterator();
            while (it2.hasNext()) {
                l(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f1990c = this.f1989b.o();
        }
    }

    boolean n(int i7) {
        return i7 >= b() && i7 <= i();
    }
}
