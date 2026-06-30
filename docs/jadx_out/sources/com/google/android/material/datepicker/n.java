package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n f2004c = new n(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f2005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f2006b;

    private n(Long l7, TimeZone timeZone) {
        this.f2005a = l7;
        this.f2006b = timeZone;
    }

    static n c() {
        return f2004c;
    }

    Calendar a() {
        return b(this.f2006b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l7 = this.f2005a;
        if (l7 != null) {
            calendar.setTimeInMillis(l7.longValue());
        }
        return calendar;
    }
}
