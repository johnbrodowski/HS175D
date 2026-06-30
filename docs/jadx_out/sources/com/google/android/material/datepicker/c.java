package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.R$string;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
abstract class c extends com.google.android.material.internal.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f1910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DateFormat f1911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CalendarConstraints f1912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f1914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f1915f;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1916a;

        a(String str) {
            this.f1916a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout textInputLayout = c.this.f1910a;
            DateFormat dateFormat = c.this.f1911b;
            Context context = textInputLayout.getContext();
            textInputLayout.setError(context.getString(R$string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R$string.mtrl_picker_invalid_format_use), this.f1916a) + "\n" + String.format(context.getString(R$string.mtrl_picker_invalid_format_example), dateFormat.format(new Date(o.j().getTimeInMillis()))));
            c.this.e();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f1918a;

        b(long j7) {
            this.f1918a = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f1910a.setError(String.format(c.this.f1913d, d.c(this.f1918a)));
            c.this.e();
        }
    }

    c(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f1911b = dateFormat;
        this.f1910a = textInputLayout;
        this.f1912c = calendarConstraints;
        this.f1913d = textInputLayout.getContext().getString(R$string.mtrl_picker_out_of_range);
        this.f1914e = new a(str);
    }

    private Runnable d(long j7) {
        return new b(j7);
    }

    abstract void e();

    abstract void f(Long l7);

    public void g(View view, Runnable runnable) {
        view.postDelayed(runnable, 1000L);
    }

    @Override // com.google.android.material.internal.l, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        this.f1910a.removeCallbacks(this.f1914e);
        this.f1910a.removeCallbacks(this.f1915f);
        this.f1910a.setError(null);
        f(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date date = this.f1911b.parse(charSequence.toString());
            this.f1910a.setError(null);
            long time = date.getTime();
            if (this.f1912c.E().j(time) && this.f1912c.K(time)) {
                f(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableD = d(time);
            this.f1915f = runnableD;
            g(this.f1910a, runnableD);
        } catch (ParseException unused) {
            g(this.f1910a, this.f1914e);
        }
    }
}
