package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class e extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f1920d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f1921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1923c;

    static {
        f1920d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public e() {
        Calendar calendarL = o.l();
        this.f1921a = calendarL;
        this.f1922b = calendarL.getMaximum(7);
        this.f1923c = calendarL.getFirstDayOfWeek();
    }

    private int b(int i7) {
        int i8 = i7 + this.f1923c;
        int i9 = this.f1922b;
        return i8 > i9 ? i8 - i9 : i8;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i7) {
        if (i7 >= this.f1922b) {
            return null;
        }
        return Integer.valueOf(b(i7));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f1922b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.f1921a.set(7, b(i7));
        textView.setText(this.f1921a.getDisplayName(7, f1920d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R$string.mtrl_picker_day_of_week_column_header), this.f1921a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
