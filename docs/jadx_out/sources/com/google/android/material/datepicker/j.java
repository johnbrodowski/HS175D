package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.datepicker.f;

/* JADX INFO: loaded from: classes.dex */
class j extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CalendarConstraints f1994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DateSelector f1995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f.l f1996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1997e;

    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f1998a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f1998a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
            if (this.f1998a.getAdapter().n(i7)) {
                j.this.f1996d.a(this.f1998a.getAdapter().getItem(i7).longValue());
            }
        }
    }

    public static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TextView f2000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final MaterialCalendarGridView f2001b;

        b(LinearLayout linearLayout, boolean z7) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R$id.month_title);
            this.f2000a = textView;
            ViewCompat.setAccessibilityHeading(textView, true);
            this.f2001b = (MaterialCalendarGridView) linearLayout.findViewById(R$id.month_grid);
            if (z7) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    j(Context context, DateSelector dateSelector, CalendarConstraints calendarConstraints, f.l lVar) {
        Month monthI = calendarConstraints.I();
        Month monthF = calendarConstraints.F();
        Month monthH = calendarConstraints.H();
        if (monthI.compareTo(monthH) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthH.compareTo(monthF) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int iQ = i.f1987f * f.q(context);
        int iQ2 = g.q(context) ? f.q(context) : 0;
        this.f1993a = context;
        this.f1997e = iQ + iQ2;
        this.f1994b = calendarConstraints;
        this.f1995c = dateSelector;
        this.f1996d = lVar;
        setHasStableIds(true);
    }

    Month b(int i7) {
        return this.f1994b.I().I(i7);
    }

    CharSequence c(int i7) {
        return b(i7).G(this.f1993a);
    }

    int d(Month month) {
        return this.f1994b.I().J(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i7) {
        Month monthI = this.f1994b.I().I(i7);
        bVar.f2000a.setText(monthI.G(bVar.itemView.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f2001b.findViewById(R$id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !monthI.equals(materialCalendarGridView.getAdapter().f1988a)) {
            i iVar = new i(monthI, this.f1995c, this.f1994b);
            materialCalendarGridView.setNumColumns(monthI.f1875d);
            materialCalendarGridView.setAdapter((ListAdapter) iVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i7) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!g.q(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.f1997e));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f1994b.G();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i7) {
        return this.f1994b.I().I(i7).H();
    }
}
