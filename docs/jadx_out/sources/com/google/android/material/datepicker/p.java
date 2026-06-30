package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.datepicker.f;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class p extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f2008a;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2009a;

        a(int i7) {
            this.f2009a = i7;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p.this.f2008a.u(p.this.f2008a.m().D(Month.A(this.f2009a, p.this.f2008a.o().f1873b)));
            p.this.f2008a.v(f.k.DAY);
        }
    }

    public static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TextView f2011a;

        b(TextView textView) {
            super(textView);
            this.f2011a = textView;
        }
    }

    p(f fVar) {
        this.f2008a = fVar;
    }

    private View.OnClickListener b(int i7) {
        return new a(i7);
    }

    int c(int i7) {
        return i7 - this.f2008a.m().I().f1874c;
    }

    int d(int i7) {
        return this.f2008a.m().I().f1874c + i7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i7) {
        int iD = d(i7);
        String string = bVar.f2011a.getContext().getString(R$string.mtrl_picker_navigate_to_year_description);
        bVar.f2011a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iD)));
        bVar.f2011a.setContentDescription(String.format(string, Integer.valueOf(iD)));
        com.google.android.material.datepicker.b bVarN = this.f2008a.n();
        Calendar calendarJ = o.j();
        com.google.android.material.datepicker.a aVar = calendarJ.get(1) == iD ? bVarN.f1907f : bVarN.f1905d;
        Iterator it = this.f2008a.p().o().iterator();
        while (it.hasNext()) {
            calendarJ.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarJ.get(1) == iD) {
                aVar = bVarN.f1906e;
            }
        }
        aVar.d(bVar.f2011a);
        bVar.f2011a.setOnClickListener(b(iD));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f2008a.m().J();
    }
}
