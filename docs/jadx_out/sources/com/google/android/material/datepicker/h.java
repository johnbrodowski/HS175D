package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class h<S> extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DateSelector f1984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CalendarConstraints f1985d;

    class a extends k {
        a() {
        }

        @Override // com.google.android.material.datepicker.k
        public void a() {
            Iterator it = h.this.f2002a.iterator();
            while (it.hasNext()) {
                ((k) it.next()).a();
            }
        }

        @Override // com.google.android.material.datepicker.k
        public void b(Object obj) {
            Iterator it = h.this.f2002a.iterator();
            while (it.hasNext()) {
                ((k) it.next()).b(obj);
            }
        }
    }

    static h d(DateSelector dateSelector, int i7, CalendarConstraints calendarConstraints) {
        h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i7);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        hVar.setArguments(bundle);
        return hVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f1983b = bundle.getInt("THEME_RES_ID_KEY");
        this.f1984c = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f1985d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f1984c.x(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f1983b)), viewGroup, bundle, this.f1985d, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f1983b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f1984c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f1985d);
    }
}
