package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.material.timepicker.a f2883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.material.timepicker.a f2884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f2885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f2886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f2889g;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i7) {
            return new TimeModel[i7];
        }
    }

    public TimeModel(int i7, int i8, int i9, int i10) {
        this.f2886d = i7;
        this.f2887e = i8;
        this.f2888f = i9;
        this.f2885c = i10;
        this.f2889g = B(i7);
        this.f2883a = new com.google.android.material.timepicker.a(59);
        this.f2884b = new com.google.android.material.timepicker.a(i10 == 1 ? 24 : 12);
    }

    public static String A(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    private static int B(int i7) {
        return i7 >= 12 ? 1 : 0;
    }

    public static String d(Resources resources, CharSequence charSequence) {
        return A(resources, charSequence, "%02d");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f2886d == timeModel.f2886d && this.f2887e == timeModel.f2887e && this.f2885c == timeModel.f2885c && this.f2888f == timeModel.f2888f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2885c), Integer.valueOf(this.f2886d), Integer.valueOf(this.f2887e), Integer.valueOf(this.f2888f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f2886d);
        parcel.writeInt(this.f2887e);
        parcel.writeInt(this.f2888f);
        parcel.writeInt(this.f2885c);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
