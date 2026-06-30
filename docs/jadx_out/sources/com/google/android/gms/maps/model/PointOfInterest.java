package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.m;

/* JADX INFO: loaded from: classes.dex */
public final class PointOfInterest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PointOfInterest> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f1339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1341c;

    public PointOfInterest(LatLng latLng, String str, String str2) {
        this.f1339a = latLng;
        this.f1340b = str;
        this.f1341c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.q(parcel, 2, this.f1339a, i7, false);
        v1.b.r(parcel, 3, this.f1340b, false);
        v1.b.r(parcel, 4, this.f1341c, false);
        v1.b.b(parcel, iA);
    }
}
