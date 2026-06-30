package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f1872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f1873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f1874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f1875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f1876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f1877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1878g;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.A(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i7) {
            return new Month[i7];
        }
    }

    private Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarE = o.e(calendar);
        this.f1872a = calendarE;
        this.f1873b = calendarE.get(2);
        this.f1874c = calendarE.get(1);
        this.f1875d = calendarE.getMaximum(7);
        this.f1876e = calendarE.getActualMaximum(5);
        this.f1877f = calendarE.getTimeInMillis();
    }

    static Month A(int i7, int i8) {
        Calendar calendarL = o.l();
        calendarL.set(1, i7);
        calendarL.set(2, i8);
        return new Month(calendarL);
    }

    static Month B(long j7) {
        Calendar calendarL = o.l();
        calendarL.setTimeInMillis(j7);
        return new Month(calendarL);
    }

    static Month C() {
        return new Month(o.j());
    }

    int D() {
        int firstDayOfWeek = this.f1872a.get(7) - this.f1872a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f1875d : firstDayOfWeek;
    }

    long E(int i7) {
        Calendar calendarE = o.e(this.f1872a);
        calendarE.set(5, i7);
        return calendarE.getTimeInMillis();
    }

    int F(long j7) {
        Calendar calendarE = o.e(this.f1872a);
        calendarE.setTimeInMillis(j7);
        return calendarE.get(5);
    }

    String G(Context context) {
        if (this.f1878g == null) {
            this.f1878g = d.i(context, this.f1872a.getTimeInMillis());
        }
        return this.f1878g;
    }

    long H() {
        return this.f1872a.getTimeInMillis();
    }

    Month I(int i7) {
        Calendar calendarE = o.e(this.f1872a);
        calendarE.add(2, i7);
        return new Month(calendarE);
    }

    int J(Month month) {
        if (this.f1872a instanceof GregorianCalendar) {
            return ((month.f1874c - this.f1874c) * 12) + (month.f1873b - this.f1873b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f1872a.compareTo(month.f1872a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f1873b == month.f1873b && this.f1874c == month.f1874c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1873b), Integer.valueOf(this.f1874c)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1874c);
        parcel.writeInt(this.f1873b);
    }
}
