package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.s;

/* JADX INFO: loaded from: classes.dex */
public final class Tile extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Tile> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f1382c;

    public Tile(int i7, int i8, byte[] bArr) {
        this.f1380a = i7;
        this.f1381b = i8;
        this.f1382c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 2, this.f1380a);
        v1.b.k(parcel, 3, this.f1381b);
        v1.b.f(parcel, 4, this.f1382c, false);
        v1.b.b(parcel, iA);
    }
}
