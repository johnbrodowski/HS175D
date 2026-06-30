package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d2.d f1383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h2.g f1384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f1388f;

    TileOverlayOptions(IBinder iBinder, boolean z7, float f7, boolean z8, float f8) {
        this.f1385c = true;
        this.f1387e = true;
        this.f1388f = 0.0f;
        d2.d dVarU0 = d2.e.u0(iBinder);
        this.f1383a = dVarU0;
        this.f1384b = dVarU0 == null ? null : new g(this);
        this.f1385c = z7;
        this.f1386d = f7;
        this.f1387e = z8;
        this.f1388f = f8;
    }

    public final boolean A() {
        return this.f1387e;
    }

    public final float B() {
        return this.f1388f;
    }

    public final float C() {
        return this.f1386d;
    }

    public final boolean D() {
        return this.f1385c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.j(parcel, 2, this.f1383a.asBinder(), false);
        v1.b.c(parcel, 3, D());
        v1.b.h(parcel, 4, C());
        v1.b.c(parcel, 5, A());
        v1.b.h(parcel, 6, B());
        v1.b.b(parcel, iA);
    }
}
