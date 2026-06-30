package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.o;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaLink extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaLink> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1369b;

    public StreetViewPanoramaLink(String str, float f7) {
        this.f1368a = str;
        this.f1369b = (((double) f7) <= 0.0d ? (f7 % 360.0f) + 360.0f : f7) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLink)) {
            return false;
        }
        StreetViewPanoramaLink streetViewPanoramaLink = (StreetViewPanoramaLink) obj;
        return this.f1368a.equals(streetViewPanoramaLink.f1368a) && Float.floatToIntBits(this.f1369b) == Float.floatToIntBits(streetViewPanoramaLink.f1369b);
    }

    public int hashCode() {
        return u1.f.b(this.f1368a, Float.valueOf(this.f1369b));
    }

    public String toString() {
        return u1.f.c(this).a("panoId", this.f1368a).a("bearing", Float.valueOf(this.f1369b)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.r(parcel, 2, this.f1368a, false);
        v1.b.h(parcel, 3, this.f1369b);
        v1.b.b(parcel, iA);
    }
}
