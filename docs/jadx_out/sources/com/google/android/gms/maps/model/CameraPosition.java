package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class CameraPosition extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new h2.h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f1282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1285d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLng f1286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f1287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f1288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f1289d;

        public final a a(float f7) {
            this.f1289d = f7;
            return this;
        }

        public final CameraPosition b() {
            return new CameraPosition(this.f1286a, this.f1287b, this.f1288c, this.f1289d);
        }

        public final a c(LatLng latLng) {
            this.f1286a = latLng;
            return this;
        }

        public final a d(float f7) {
            this.f1288c = f7;
            return this;
        }

        public final a e(float f7) {
            this.f1287b = f7;
            return this;
        }
    }

    public CameraPosition(LatLng latLng, float f7, float f8, float f9) {
        u1.g.k(latLng, "null camera target");
        u1.g.c(0.0f <= f8 && f8 <= 90.0f, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f8));
        this.f1282a = latLng;
        this.f1283b = f7;
        this.f1284c = f8 + 0.0f;
        this.f1285d = (((double) f9) <= 0.0d ? (f9 % 360.0f) + 360.0f : f9) % 360.0f;
    }

    public static a A() {
        return new a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f1282a.equals(cameraPosition.f1282a) && Float.floatToIntBits(this.f1283b) == Float.floatToIntBits(cameraPosition.f1283b) && Float.floatToIntBits(this.f1284c) == Float.floatToIntBits(cameraPosition.f1284c) && Float.floatToIntBits(this.f1285d) == Float.floatToIntBits(cameraPosition.f1285d);
    }

    public final int hashCode() {
        return u1.f.b(this.f1282a, Float.valueOf(this.f1283b), Float.valueOf(this.f1284c), Float.valueOf(this.f1285d));
    }

    public final String toString() {
        return u1.f.c(this).a("target", this.f1282a).a("zoom", Float.valueOf(this.f1283b)).a("tilt", Float.valueOf(this.f1284c)).a("bearing", Float.valueOf(this.f1285d)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.q(parcel, 2, this.f1282a, i7, false);
        v1.b.h(parcel, 3, this.f1283b);
        v1.b.h(parcel, 4, this.f1284c);
        v1.b.h(parcel, 5, this.f1285d);
        v1.b.b(parcel, iA);
    }
}
