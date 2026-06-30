package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class MarkerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f1323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h2.a f1326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f1328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f1332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1333k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1334l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f1335m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1336n;

    public MarkerOptions() {
        this.f1327e = 0.5f;
        this.f1328f = 1.0f;
        this.f1330h = true;
        this.f1331i = false;
        this.f1332j = 0.0f;
        this.f1333k = 0.5f;
        this.f1334l = 0.0f;
        this.f1335m = 1.0f;
    }

    public final float A() {
        return this.f1335m;
    }

    public final float B() {
        return this.f1327e;
    }

    public final float C() {
        return this.f1328f;
    }

    public final float D() {
        return this.f1333k;
    }

    public final float E() {
        return this.f1334l;
    }

    public final LatLng F() {
        return this.f1323a;
    }

    public final float G() {
        return this.f1332j;
    }

    public final String H() {
        return this.f1325c;
    }

    public final String I() {
        return this.f1324b;
    }

    public final float J() {
        return this.f1336n;
    }

    public final MarkerOptions K(h2.a aVar) {
        this.f1326d = aVar;
        return this;
    }

    public final boolean L() {
        return this.f1329g;
    }

    public final boolean M() {
        return this.f1331i;
    }

    public final boolean N() {
        return this.f1330h;
    }

    public final MarkerOptions O(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f1323a = latLng;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.q(parcel, 2, F(), i7, false);
        v1.b.r(parcel, 3, I(), false);
        v1.b.r(parcel, 4, H(), false);
        h2.a aVar = this.f1326d;
        v1.b.j(parcel, 5, aVar == null ? null : aVar.a().asBinder(), false);
        v1.b.h(parcel, 6, B());
        v1.b.h(parcel, 7, C());
        v1.b.c(parcel, 8, L());
        v1.b.c(parcel, 9, N());
        v1.b.c(parcel, 10, M());
        v1.b.h(parcel, 11, G());
        v1.b.h(parcel, 12, D());
        v1.b.h(parcel, 13, E());
        v1.b.h(parcel, 14, A());
        v1.b.h(parcel, 15, J());
        v1.b.b(parcel, iA);
    }

    MarkerOptions(LatLng latLng, String str, String str2, IBinder iBinder, float f7, float f8, boolean z7, boolean z8, boolean z9, float f9, float f10, float f11, float f12, float f13) {
        this.f1327e = 0.5f;
        this.f1328f = 1.0f;
        this.f1330h = true;
        this.f1331i = false;
        this.f1332j = 0.0f;
        this.f1333k = 0.5f;
        this.f1334l = 0.0f;
        this.f1335m = 1.0f;
        this.f1323a = latLng;
        this.f1324b = str;
        this.f1325c = str2;
        if (iBinder == null) {
            this.f1326d = null;
        } else {
            this.f1326d = new h2.a(b.a.u0(iBinder));
        }
        this.f1327e = f7;
        this.f1328f = f8;
        this.f1329g = z7;
        this.f1330h = z8;
        this.f1331i = z9;
        this.f1332j = f9;
        this.f1333k = f10;
        this.f1334l = f11;
        this.f1335m = f12;
        this.f1336n = f13;
    }
}
