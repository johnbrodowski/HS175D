package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.t;

/* JADX INFO: loaded from: classes.dex */
public final class VisibleRegion extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisibleRegion> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f1389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f1390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LatLng f1391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LatLng f1392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LatLngBounds f1393e;

    public VisibleRegion(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f1389a = latLng;
        this.f1390b = latLng2;
        this.f1391c = latLng3;
        this.f1392d = latLng4;
        this.f1393e = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleRegion)) {
            return false;
        }
        VisibleRegion visibleRegion = (VisibleRegion) obj;
        return this.f1389a.equals(visibleRegion.f1389a) && this.f1390b.equals(visibleRegion.f1390b) && this.f1391c.equals(visibleRegion.f1391c) && this.f1392d.equals(visibleRegion.f1392d) && this.f1393e.equals(visibleRegion.f1393e);
    }

    public final int hashCode() {
        return u1.f.b(this.f1389a, this.f1390b, this.f1391c, this.f1392d, this.f1393e);
    }

    public final String toString() {
        return u1.f.c(this).a("nearLeft", this.f1389a).a("nearRight", this.f1390b).a("farLeft", this.f1391c).a("farRight", this.f1392d).a("latLngBounds", this.f1393e).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.q(parcel, 2, this.f1389a, i7, false);
        v1.b.q(parcel, 3, this.f1390b, i7, false);
        v1.b.q(parcel, 4, this.f1391c, i7, false);
        v1.b.q(parcel, 5, this.f1392d, i7, false);
        v1.b.q(parcel, 6, this.f1393e, i7, false);
        v1.b.b(parcel, iA);
    }
}
