package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.q;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaOrientation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOrientation> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1374b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f1375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1376b;

        public final a a(float f7) {
            this.f1375a = f7;
            return this;
        }

        public final StreetViewPanoramaOrientation b() {
            return new StreetViewPanoramaOrientation(this.f1376b, this.f1375a);
        }

        public final a c(float f7) {
            this.f1376b = f7;
            return this;
        }
    }

    public StreetViewPanoramaOrientation(float f7, float f8) {
        boolean z7 = -90.0f <= f7 && f7 <= 90.0f;
        StringBuilder sb = new StringBuilder(62);
        sb.append("Tilt needs to be between -90 and 90 inclusive: ");
        sb.append(f7);
        u1.g.b(z7, sb.toString());
        this.f1373a = f7 + 0.0f;
        this.f1374b = (((double) f8) <= 0.0d ? (f8 % 360.0f) + 360.0f : f8) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaOrientation)) {
            return false;
        }
        StreetViewPanoramaOrientation streetViewPanoramaOrientation = (StreetViewPanoramaOrientation) obj;
        return Float.floatToIntBits(this.f1373a) == Float.floatToIntBits(streetViewPanoramaOrientation.f1373a) && Float.floatToIntBits(this.f1374b) == Float.floatToIntBits(streetViewPanoramaOrientation.f1374b);
    }

    public int hashCode() {
        return u1.f.b(Float.valueOf(this.f1373a), Float.valueOf(this.f1374b));
    }

    public String toString() {
        return u1.f.c(this).a("tilt", Float.valueOf(this.f1373a)).a("bearing", Float.valueOf(this.f1374b)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.h(parcel, 2, this.f1373a);
        v1.b.h(parcel, 3, this.f1374b);
        v1.b.b(parcel, iA);
    }
}
