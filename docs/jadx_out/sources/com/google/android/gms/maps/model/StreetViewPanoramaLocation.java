package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.p;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaLocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaLocation> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StreetViewPanoramaLink[] f1370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f1371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1372c;

    public StreetViewPanoramaLocation(StreetViewPanoramaLink[] streetViewPanoramaLinkArr, LatLng latLng, String str) {
        this.f1370a = streetViewPanoramaLinkArr;
        this.f1371b = latLng;
        this.f1372c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLocation)) {
            return false;
        }
        StreetViewPanoramaLocation streetViewPanoramaLocation = (StreetViewPanoramaLocation) obj;
        return this.f1372c.equals(streetViewPanoramaLocation.f1372c) && this.f1371b.equals(streetViewPanoramaLocation.f1371b);
    }

    public int hashCode() {
        return u1.f.b(this.f1371b, this.f1372c);
    }

    public String toString() {
        return u1.f.c(this).a("panoId", this.f1372c).a("position", this.f1371b.toString()).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.u(parcel, 2, this.f1370a, i7, false);
        v1.b.q(parcel, 3, this.f1371b, i7, false);
        v1.b.r(parcel, 4, this.f1372c, false);
        v1.b.b(parcel, iA);
    }
}
