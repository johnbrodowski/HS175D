package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.internal.q;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class RangeDateSelector implements DateSelector<Pair<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1880b = " ";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f1881c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f1882d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f1883e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f1884f = null;

    class a extends com.google.android.material.datepicker.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f1885g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f1886h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ k f1887i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, k kVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f1885g = textInputLayout2;
            this.f1886h = textInputLayout3;
            this.f1887i = kVar;
        }

        @Override // com.google.android.material.datepicker.c
        void e() {
            RangeDateSelector.this.f1883e = null;
            RangeDateSelector.this.I(this.f1885g, this.f1886h, this.f1887i);
        }

        @Override // com.google.android.material.datepicker.c
        void f(Long l7) {
            RangeDateSelector.this.f1883e = l7;
            RangeDateSelector.this.I(this.f1885g, this.f1886h, this.f1887i);
        }
    }

    class b extends com.google.android.material.datepicker.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f1889g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f1890h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ k f1891i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, k kVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f1889g = textInputLayout2;
            this.f1890h = textInputLayout3;
            this.f1891i = kVar;
        }

        @Override // com.google.android.material.datepicker.c
        void e() {
            RangeDateSelector.this.f1884f = null;
            RangeDateSelector.this.I(this.f1889g, this.f1890h, this.f1891i);
        }

        @Override // com.google.android.material.datepicker.c
        void f(Long l7) {
            RangeDateSelector.this.f1884f = l7;
            RangeDateSelector.this.I(this.f1889g, this.f1890h, this.f1891i);
        }
    }

    static class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f1881c = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f1882d = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i7) {
            return new RangeDateSelector[i7];
        }
    }

    private void E(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f1879a.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    private boolean G(long j7, long j8) {
        return j7 <= j8;
    }

    private void H(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f1879a);
        textInputLayout2.setError(" ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, k kVar) {
        Long l7 = this.f1883e;
        if (l7 == null || this.f1884f == null) {
            E(textInputLayout, textInputLayout2);
            kVar.a();
        } else if (!G(l7.longValue(), this.f1884f.longValue())) {
            H(textInputLayout, textInputLayout2);
            kVar.a();
        } else {
            this.f1881c = this.f1883e;
            this.f1882d = this.f1884f;
            kVar.b(q());
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public Pair q() {
        return new Pair(this.f1881c, this.f1882d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String g(Context context) {
        Resources resources = context.getResources();
        Long l7 = this.f1881c;
        if (l7 == null && this.f1882d == null) {
            return resources.getString(R$string.mtrl_picker_range_header_unselected);
        }
        Long l8 = this.f1882d;
        if (l8 == null) {
            return resources.getString(R$string.mtrl_picker_range_header_only_start_selected, d.c(l7.longValue()));
        }
        if (l7 == null) {
            return resources.getString(R$string.mtrl_picker_range_header_only_end_selected, d.c(l8.longValue()));
        }
        Pair pairA = d.a(l7, l8);
        return resources.getString(R$string.mtrl_picker_range_header_selected, pairA.first, pairA.second);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int h(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return s2.b.c(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R$dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? R$attr.materialCalendarTheme : R$attr.materialCalendarFullscreenTheme, g.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection i() {
        if (this.f1881c == null || this.f1882d == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(this.f1881c, this.f1882d));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean l() {
        Long l7 = this.f1881c;
        return (l7 == null || this.f1882d == null || !G(l7.longValue(), this.f1882d.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection o() {
        ArrayList arrayList = new ArrayList();
        Long l7 = this.f1881c;
        if (l7 != null) {
            arrayList.add(l7);
        }
        Long l8 = this.f1882d;
        if (l8 != null) {
            arrayList.add(l8);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void w(long j7) {
        Long l7 = this.f1881c;
        if (l7 == null) {
            this.f1881c = Long.valueOf(j7);
        } else if (this.f1882d == null && G(l7.longValue(), j7)) {
            this.f1882d = Long.valueOf(j7);
        } else {
            this.f1882d = null;
            this.f1881c = Long.valueOf(j7);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeValue(this.f1881c);
        parcel.writeValue(this.f1882d);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, k kVar) {
        View viewInflate = layoutInflater.inflate(R$layout.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R$id.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R$id.mtrl_picker_text_input_range_end);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (com.google.android.material.internal.d.a()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f1879a = viewInflate.getResources().getString(R$string.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatF = o.f();
        Long l7 = this.f1881c;
        if (l7 != null) {
            editText.setText(simpleDateFormatF.format(l7));
            this.f1883e = this.f1881c;
        }
        Long l8 = this.f1882d;
        if (l8 != null) {
            editText2.setText(simpleDateFormatF.format(l8));
            this.f1884f = this.f1882d;
        }
        String strG = o.g(viewInflate.getResources(), simpleDateFormatF);
        textInputLayout.setPlaceholderText(strG);
        textInputLayout2.setPlaceholderText(strG);
        editText.addTextChangedListener(new a(strG, simpleDateFormatF, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, kVar));
        editText2.addTextChangedListener(new b(strG, simpleDateFormatF, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, kVar));
        q.k(editText);
        return viewInflate;
    }
}
