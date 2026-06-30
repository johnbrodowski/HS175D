package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import h2.n;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaCamera extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final StreetViewPanoramaOrientation f1367d;

    public StreetViewPanoramaCamera(float f7, float f8, float f9) {
        boolean z7 = -90.0f <= f8 && f8 <= 90.0f;
        StringBuilder sb = new StringBuilder(62);
        sb.append("Tilt needs to be between -90 and 90 inclusive: ");
        sb.append(f8);
        u1.g.b(z7, sb.toString());
        this.f1364a = ((double) f7) <= 0.0d ? 0.0f : f7;
        this.f1365b = 0.0f + f8;
        this.f1366c = (((double) f9) <= 0.0d ? (f9 % 360.0f) + 360.0f : f9) % 360.0f;
        this.f1367d = new StreetViewPanoramaOrientation.a().c(f8).a(f9).b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaCamera)) {
            return false;
        }
        StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) obj;
        return Float.floatToIntBits(this.f1364a) == Float.floatToIntBits(streetViewPanoramaCamera.f1364a) && Float.floatToIntBits(this.f1365b) == Float.floatToIntBits(streetViewPanoramaCamera.f1365b) && Float.floatToIntBits(this.f1366c) == Float.floatToIntBits(streetViewPanoramaCamera.f1366c);
    }

    public int hashCode() {
        return u1.f.b(Float.valueOf(this.f1364a), Float.valueOf(this.f1365b), Float.valueOf(this.f1366c));
    }

    public String toString() {
        return u1.f.c(this).a("zoom", Float.valueOf(this.f1364a)).a("tilt", Float.valueOf(this.f1365b)).a("bearing", Float.valueOf(this.f1366c)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.h(parcel, 2, this.f1364a);
        v1.b.h(parcel, 3, this.f1365b);
        v1.b.h(parcel, 4, this.f1366c);
        v1.b.b(parcel, iA);
    }
}
