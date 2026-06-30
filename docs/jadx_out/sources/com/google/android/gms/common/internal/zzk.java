package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f1129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Feature[] f1130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ConnectionTelemetryConfiguration f1132d;

    zzk(Bundle bundle, Feature[] featureArr, int i7, ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f1129a = bundle;
        this.f1130b = featureArr;
        this.f1131c = i7;
        this.f1132d = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.d(parcel, 1, this.f1129a, false);
        v1.b.u(parcel, 2, this.f1130b, i7, false);
        v1.b.k(parcel, 3, this.f1131c);
        v1.b.q(parcel, 4, this.f1132d, i7, false);
        v1.b.b(parcel, iA);
    }
}
