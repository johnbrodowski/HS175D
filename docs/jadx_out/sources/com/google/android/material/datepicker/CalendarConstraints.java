package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.ObjectsCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Month f1851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Month f1852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DateValidator f1853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Month f1854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1856f;

    public interface DateValidator extends Parcelable {
        boolean j(long j7);
    }

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i7) {
            return new CalendarConstraints[i7];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f1857e = o.a(Month.A(1900, 0).f1877f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f1858f = o.a(Month.A(2100, 11).f1877f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f1859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f1861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DateValidator f1862d;

        b(CalendarConstraints calendarConstraints) {
            this.f1859a = f1857e;
            this.f1860b = f1858f;
            this.f1862d = DateValidatorPointForward.d(Long.MIN_VALUE);
            this.f1859a = calendarConstraints.f1851a.f1877f;
            this.f1860b = calendarConstraints.f1852b.f1877f;
            this.f1861c = Long.valueOf(calendarConstraints.f1854d.f1877f);
            this.f1862d = calendarConstraints.f1853c;
        }

        public CalendarConstraints a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f1862d);
            Month monthB = Month.B(this.f1859a);
            Month monthB2 = Month.B(this.f1860b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l7 = this.f1861c;
            return new CalendarConstraints(monthB, monthB2, dateValidator, l7 == null ? null : Month.B(l7.longValue()), null);
        }

        public b b(long j7) {
            this.f1861c = Long.valueOf(j7);
            return this;
        }
    }

    /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, a aVar) {
        this(month, month2, dateValidator, month3);
    }

    Month D(Month month) {
        return month.compareTo(this.f1851a) < 0 ? this.f1851a : month.compareTo(this.f1852b) > 0 ? this.f1852b : month;
    }

    public DateValidator E() {
        return this.f1853c;
    }

    Month F() {
        return this.f1852b;
    }

    int G() {
        return this.f1856f;
    }

    Month H() {
        return this.f1854d;
    }

    Month I() {
        return this.f1851a;
    }

    int J() {
        return this.f1855e;
    }

    boolean K(long j7) {
        if (this.f1851a.E(1) <= j7) {
            Month month = this.f1852b;
            if (j7 <= month.E(month.f1876e)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f1851a.equals(calendarConstraints.f1851a) && this.f1852b.equals(calendarConstraints.f1852b) && ObjectsCompat.equals(this.f1854d, calendarConstraints.f1854d) && this.f1853c.equals(calendarConstraints.f1853c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1851a, this.f1852b, this.f1854d, this.f1853c});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f1851a, 0);
        parcel.writeParcelable(this.f1852b, 0);
        parcel.writeParcelable(this.f1854d, 0);
        parcel.writeParcelable(this.f1853c, 0);
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3) {
        this.f1851a = month;
        this.f1852b = month2;
        this.f1854d = month3;
        this.f1853c = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f1856f = month.J(month2) + 1;
        this.f1855e = (month2.f1874c - month.f1874c) + 1;
    }
}
