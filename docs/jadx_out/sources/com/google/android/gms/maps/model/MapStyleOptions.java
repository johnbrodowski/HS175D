package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.k;

/* JADX INFO: loaded from: classes.dex */
public final class MapStyleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1322a;

    public MapStyleOptions(String str) {
        this.f1322a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.r(parcel, 2, this.f1322a, false);
        v1.b.b(parcel, iA);
    }
}
