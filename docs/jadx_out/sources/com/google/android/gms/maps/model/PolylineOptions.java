package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PolylineOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f1353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f1354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Cap f1360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Cap f1361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f1363k;

    public PolylineOptions() {
        this.f1354b = 10.0f;
        this.f1355c = ViewCompat.MEASURED_STATE_MASK;
        this.f1356d = 0.0f;
        this.f1357e = true;
        this.f1358f = false;
        this.f1359g = false;
        this.f1360h = new ButtCap();
        this.f1361i = new ButtCap();
        this.f1362j = 0;
        this.f1363k = null;
        this.f1353a = new ArrayList();
    }

    public final PolylineOptions A(LatLng latLng) {
        this.f1353a.add(latLng);
        return this;
    }

    public final PolylineOptions B(int i7) {
        this.f1355c = i7;
        return this;
    }

    public final int C() {
        return this.f1355c;
    }

    public final Cap D() {
        return this.f1361i;
    }

    public final int E() {
        return this.f1362j;
    }

    public final List F() {
        return this.f1363k;
    }

    public final List G() {
        return this.f1353a;
    }

    public final Cap H() {
        return this.f1360h;
    }

    public final float I() {
        return this.f1354b;
    }

    public final float J() {
        return this.f1356d;
    }

    public final boolean K() {
        return this.f1359g;
    }

    public final boolean L() {
        return this.f1358f;
    }

    public final boolean M() {
        return this.f1357e;
    }

    public final PolylineOptions N(float f7) {
        this.f1354b = f7;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.v(parcel, 2, G(), false);
        v1.b.h(parcel, 3, I());
        v1.b.k(parcel, 4, C());
        v1.b.h(parcel, 5, J());
        v1.b.c(parcel, 6, M());
        v1.b.c(parcel, 7, L());
        v1.b.c(parcel, 8, K());
        v1.b.q(parcel, 9, H(), i7, false);
        v1.b.q(parcel, 10, D(), i7, false);
        v1.b.k(parcel, 11, E());
        v1.b.v(parcel, 12, F(), false);
        v1.b.b(parcel, iA);
    }

    PolylineOptions(List list, float f7, int i7, float f8, boolean z7, boolean z8, boolean z9, Cap cap, Cap cap2, int i8, List list2) {
        this.f1354b = 10.0f;
        this.f1355c = ViewCompat.MEASURED_STATE_MASK;
        this.f1356d = 0.0f;
        this.f1357e = true;
        this.f1358f = false;
        this.f1359g = false;
        this.f1360h = new ButtCap();
        this.f1361i = new ButtCap();
        this.f1362j = 0;
        this.f1363k = null;
        this.f1353a = list;
        this.f1354b = f7;
        this.f1355c = i7;
        this.f1356d = f8;
        this.f1357e = z7;
        this.f1358f = z8;
        this.f1359g = z9;
        if (cap != null) {
            this.f1360h = cap;
        }
        if (cap2 != null) {
            this.f1361i = cap2;
        }
        this.f1362j = i8;
        this.f1363k = list2;
    }
}
