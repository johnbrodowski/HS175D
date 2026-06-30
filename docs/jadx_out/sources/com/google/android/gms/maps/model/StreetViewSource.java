package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.r;

/* JADX INFO: loaded from: classes.dex */
public final class StreetViewSource extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewSource> CREATOR = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StreetViewSource f1377b = new StreetViewSource(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final StreetViewSource f1378c = new StreetViewSource(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1379a;

    public StreetViewSource(int i7) {
        this.f1379a = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StreetViewSource) && this.f1379a == ((StreetViewSource) obj).f1379a;
    }

    public final int hashCode() {
        return u1.f.b(Integer.valueOf(this.f1379a));
    }

    public final String toString() {
        int i7 = this.f1379a;
        return String.format("StreetViewSource:%s", i7 != 0 ? i7 != 1 ? String.format("UNKNOWN(%s)", Integer.valueOf(i7)) : "OUTDOOR" : "DEFAULT");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 2, this.f1379a);
        v1.b.b(parcel, iA);
    }
}
