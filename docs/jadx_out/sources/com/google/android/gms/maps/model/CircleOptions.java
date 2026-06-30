package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CircleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CircleOptions> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f1293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f1294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f1298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f1301i;

    public CircleOptions() {
        this.f1293a = null;
        this.f1294b = 0.0d;
        this.f1295c = 10.0f;
        this.f1296d = ViewCompat.MEASURED_STATE_MASK;
        this.f1297e = 0;
        this.f1298f = 0.0f;
        this.f1299g = true;
        this.f1300h = false;
        this.f1301i = null;
    }

    public final CircleOptions A(LatLng latLng) {
        this.f1293a = latLng;
        return this;
    }

    public final CircleOptions B(int i7) {
        this.f1297e = i7;
        return this;
    }

    public final LatLng C() {
        return this.f1293a;
    }

    public final int D() {
        return this.f1297e;
    }

    public final double E() {
        return this.f1294b;
    }

    public final int F() {
        return this.f1296d;
    }

    public final List G() {
        return this.f1301i;
    }

    public final float H() {
        return this.f1295c;
    }

    public final float I() {
        return this.f1298f;
    }

    public final boolean J() {
        return this.f1300h;
    }

    public final boolean K() {
        return this.f1299g;
    }

    public final CircleOptions L(double d8) {
        this.f1294b = d8;
        return this;
    }

    public final CircleOptions M(int i7) {
        this.f1296d = i7;
        return this;
    }

    public final CircleOptions N(float f7) {
        this.f1295c = f7;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.q(parcel, 2, C(), i7, false);
        v1.b.g(parcel, 3, E());
        v1.b.h(parcel, 4, H());
        v1.b.k(parcel, 5, F());
        v1.b.k(parcel, 6, D());
        v1.b.h(parcel, 7, I());
        v1.b.c(parcel, 8, K());
        v1.b.c(parcel, 9, J());
        v1.b.v(parcel, 10, G(), false);
        v1.b.b(parcel, iA);
    }

    CircleOptions(LatLng latLng, double d8, float f7, int i7, int i8, float f8, boolean z7, boolean z8, List list) {
        this.f1293a = latLng;
        this.f1294b = d8;
        this.f1295c = f7;
        this.f1296d = i7;
        this.f1297e = i8;
        this.f1298f = f8;
        this.f1299g = z7;
        this.f1300h = z8;
        this.f1301i = list;
    }
}
