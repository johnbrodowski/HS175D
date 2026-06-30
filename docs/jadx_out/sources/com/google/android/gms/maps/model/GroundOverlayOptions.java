package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class GroundOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h2.a f1306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLng f1307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLngBounds f1310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f1311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f1312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f1315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1317l;

    GroundOverlayOptions(IBinder iBinder, LatLng latLng, float f7, float f8, LatLngBounds latLngBounds, float f9, float f10, boolean z7, float f11, float f12, float f13, boolean z8) {
        this.f1313h = true;
        this.f1314i = 0.0f;
        this.f1315j = 0.5f;
        this.f1316k = 0.5f;
        this.f1317l = false;
        this.f1306a = new h2.a(b.a.u0(iBinder));
        this.f1307b = latLng;
        this.f1308c = f7;
        this.f1309d = f8;
        this.f1310e = latLngBounds;
        this.f1311f = f9;
        this.f1312g = f10;
        this.f1313h = z7;
        this.f1314i = f11;
        this.f1315j = f12;
        this.f1316k = f13;
        this.f1317l = z8;
    }

    public final float A() {
        return this.f1315j;
    }

    public final float B() {
        return this.f1316k;
    }

    public final float C() {
        return this.f1311f;
    }

    public final LatLngBounds D() {
        return this.f1310e;
    }

    public final float E() {
        return this.f1309d;
    }

    public final LatLng F() {
        return this.f1307b;
    }

    public final float G() {
        return this.f1314i;
    }

    public final float H() {
        return this.f1308c;
    }

    public final float I() {
        return this.f1312g;
    }

    public final boolean J() {
        return this.f1317l;
    }

    public final boolean K() {
        return this.f1313h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.j(parcel, 2, this.f1306a.a().asBinder(), false);
        v1.b.q(parcel, 3, F(), i7, false);
        v1.b.h(parcel, 4, H());
        v1.b.h(parcel, 5, E());
        v1.b.q(parcel, 6, D(), i7, false);
        v1.b.h(parcel, 7, C());
        v1.b.h(parcel, 8, I());
        v1.b.c(parcel, 9, K());
        v1.b.h(parcel, 10, G());
        v1.b.h(parcel, 11, A());
        v1.b.h(parcel, 12, B());
        v1.b.c(parcel, 13, J());
        v1.b.b(parcel, iA);
    }
}
