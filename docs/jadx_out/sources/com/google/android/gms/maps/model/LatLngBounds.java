package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.i;

/* JADX INFO: loaded from: classes.dex */
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f1320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f1321b;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        u1.g.k(latLng, "null southwest");
        u1.g.k(latLng2, "null northeast");
        double d8 = latLng2.f1318a;
        double d9 = latLng.f1318a;
        u1.g.c(d8 >= d9, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d9), Double.valueOf(latLng2.f1318a));
        this.f1320a = latLng;
        this.f1321b = latLng2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f1320a.equals(latLngBounds.f1320a) && this.f1321b.equals(latLngBounds.f1321b);
    }

    public final int hashCode() {
        return u1.f.b(this.f1320a, this.f1321b);
    }

    public final String toString() {
        return u1.f.c(this).a("southwest", this.f1320a).a("northeast", this.f1321b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.q(parcel, 2, this.f1320a, i7, false);
        v1.b.q(parcel, 3, this.f1321b, i7, false);
        v1.b.b(parcel, iA);
    }
}
