package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.j;

/* JADX INFO: loaded from: classes.dex */
public final class LatLng extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f1318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f1319b;

    public LatLng(double d8, double d9) {
        if (-180.0d > d9 || d9 >= 180.0d) {
            this.f1319b = ((((d9 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        } else {
            this.f1319b = d9;
        }
        this.f1318a = Math.max(-90.0d, Math.min(90.0d, d8));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.f1318a) == Double.doubleToLongBits(latLng.f1318a) && Double.doubleToLongBits(this.f1319b) == Double.doubleToLongBits(latLng.f1319b);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f1318a);
        int i7 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f1319b);
        return (i7 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public final String toString() {
        double d8 = this.f1318a;
        double d9 = this.f1319b;
        StringBuilder sb = new StringBuilder(60);
        sb.append("lat/lng: (");
        sb.append(d8);
        sb.append(",");
        sb.append(d9);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.g(parcel, 2, this.f1318a);
        v1.b.g(parcel, 3, this.f1319b);
        v1.b.b(parcel, iA);
    }
}
