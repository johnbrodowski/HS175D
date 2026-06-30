package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;
import g2.h;
import u1.f;

/* JADX INFO: loaded from: classes.dex */
public final class StreetViewPanoramaOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StreetViewPanoramaCamera f1262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLng f1264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f1265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f1266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f1267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f1268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f1269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f1270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private StreetViewSource f1271j;

    StreetViewPanoramaOptions(StreetViewPanoramaCamera streetViewPanoramaCamera, String str, LatLng latLng, Integer num, byte b8, byte b9, byte b10, byte b11, byte b12, StreetViewSource streetViewSource) {
        Boolean bool = Boolean.TRUE;
        this.f1266e = bool;
        this.f1267f = bool;
        this.f1268g = bool;
        this.f1269h = bool;
        this.f1271j = StreetViewSource.f1377b;
        this.f1262a = streetViewPanoramaCamera;
        this.f1264c = latLng;
        this.f1265d = num;
        this.f1263b = str;
        this.f1266e = h.b(b8);
        this.f1267f = h.b(b9);
        this.f1268g = h.b(b10);
        this.f1269h = h.b(b11);
        this.f1270i = h.b(b12);
        this.f1271j = streetViewSource;
    }

    public final String A() {
        return this.f1263b;
    }

    public final LatLng B() {
        return this.f1264c;
    }

    public final Integer C() {
        return this.f1265d;
    }

    public final StreetViewSource D() {
        return this.f1271j;
    }

    public final StreetViewPanoramaCamera E() {
        return this.f1262a;
    }

    public final String toString() {
        return f.c(this).a("PanoramaId", this.f1263b).a("Position", this.f1264c).a("Radius", this.f1265d).a("Source", this.f1271j).a("StreetViewPanoramaCamera", this.f1262a).a("UserNavigationEnabled", this.f1266e).a("ZoomGesturesEnabled", this.f1267f).a("PanningGesturesEnabled", this.f1268g).a("StreetNamesEnabled", this.f1269h).a("UseViewLifecycleInFragment", this.f1270i).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.q(parcel, 2, E(), i7, false);
        v1.b.r(parcel, 3, A(), false);
        v1.b.q(parcel, 4, B(), i7, false);
        v1.b.m(parcel, 5, C(), false);
        v1.b.e(parcel, 6, h.a(this.f1266e));
        v1.b.e(parcel, 7, h.a(this.f1267f));
        v1.b.e(parcel, 8, h.a(this.f1268g));
        v1.b.e(parcel, 9, h.a(this.f1269h));
        v1.b.e(parcel, 10, h.a(this.f1270i));
        v1.b.q(parcel, 11, D(), i7, false);
        v1.b.b(parcel, iA);
    }
}
