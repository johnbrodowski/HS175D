package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import g2.h;
import u1.f;

/* JADX INFO: loaded from: classes.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f1236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f1237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CameraPosition f1239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f1240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f1241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f1242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f1243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f1244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f1245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f1246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f1247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f1248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Float f1249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Float f1250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LatLngBounds f1251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f1252q;

    GoogleMapOptions(byte b8, byte b9, int i7, CameraPosition cameraPosition, byte b10, byte b11, byte b12, byte b13, byte b14, byte b15, byte b16, byte b17, byte b18, Float f7, Float f8, LatLngBounds latLngBounds, byte b19) {
        this.f1238c = -1;
        this.f1249n = null;
        this.f1250o = null;
        this.f1251p = null;
        this.f1236a = h.b(b8);
        this.f1237b = h.b(b9);
        this.f1238c = i7;
        this.f1239d = cameraPosition;
        this.f1240e = h.b(b10);
        this.f1241f = h.b(b11);
        this.f1242g = h.b(b12);
        this.f1243h = h.b(b13);
        this.f1244i = h.b(b14);
        this.f1245j = h.b(b15);
        this.f1246k = h.b(b16);
        this.f1247l = h.b(b17);
        this.f1248m = h.b(b18);
        this.f1249n = f7;
        this.f1250o = f8;
        this.f1251p = latLngBounds;
        this.f1252q = h.b(b19);
    }

    public static GoogleMapOptions D(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        int i7 = R$styleable.MapAttrs_mapType;
        if (typedArrayObtainAttributes.hasValue(i7)) {
            googleMapOptions.M(typedArrayObtainAttributes.getInt(i7, -1));
        }
        int i8 = R$styleable.MapAttrs_zOrderOnTop;
        if (typedArrayObtainAttributes.hasValue(i8)) {
            googleMapOptions.U(typedArrayObtainAttributes.getBoolean(i8, false));
        }
        int i9 = R$styleable.MapAttrs_useViewLifecycle;
        if (typedArrayObtainAttributes.hasValue(i9)) {
            googleMapOptions.T(typedArrayObtainAttributes.getBoolean(i9, false));
        }
        int i10 = R$styleable.MapAttrs_uiCompass;
        if (typedArrayObtainAttributes.hasValue(i10)) {
            googleMapOptions.C(typedArrayObtainAttributes.getBoolean(i10, true));
        }
        int i11 = R$styleable.MapAttrs_uiRotateGestures;
        if (typedArrayObtainAttributes.hasValue(i11)) {
            googleMapOptions.P(typedArrayObtainAttributes.getBoolean(i11, true));
        }
        int i12 = R$styleable.MapAttrs_uiScrollGesturesDuringRotateOrZoom;
        if (typedArrayObtainAttributes.hasValue(i12)) {
            googleMapOptions.R(typedArrayObtainAttributes.getBoolean(i12, true));
        }
        int i13 = R$styleable.MapAttrs_uiScrollGestures;
        if (typedArrayObtainAttributes.hasValue(i13)) {
            googleMapOptions.Q(typedArrayObtainAttributes.getBoolean(i13, true));
        }
        int i14 = R$styleable.MapAttrs_uiTiltGestures;
        if (typedArrayObtainAttributes.hasValue(i14)) {
            googleMapOptions.S(typedArrayObtainAttributes.getBoolean(i14, true));
        }
        int i15 = R$styleable.MapAttrs_uiZoomGestures;
        if (typedArrayObtainAttributes.hasValue(i15)) {
            googleMapOptions.W(typedArrayObtainAttributes.getBoolean(i15, true));
        }
        int i16 = R$styleable.MapAttrs_uiZoomControls;
        if (typedArrayObtainAttributes.hasValue(i16)) {
            googleMapOptions.V(typedArrayObtainAttributes.getBoolean(i16, true));
        }
        int i17 = R$styleable.MapAttrs_liteMode;
        if (typedArrayObtainAttributes.hasValue(i17)) {
            googleMapOptions.K(typedArrayObtainAttributes.getBoolean(i17, false));
        }
        int i18 = R$styleable.MapAttrs_uiMapToolbar;
        if (typedArrayObtainAttributes.hasValue(i18)) {
            googleMapOptions.L(typedArrayObtainAttributes.getBoolean(i18, true));
        }
        int i19 = R$styleable.MapAttrs_ambientEnabled;
        if (typedArrayObtainAttributes.hasValue(i19)) {
            googleMapOptions.A(typedArrayObtainAttributes.getBoolean(i19, false));
        }
        int i20 = R$styleable.MapAttrs_cameraMinZoomPreference;
        if (typedArrayObtainAttributes.hasValue(i20)) {
            googleMapOptions.O(typedArrayObtainAttributes.getFloat(i20, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(i20)) {
            googleMapOptions.N(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraMaxZoomPreference, Float.POSITIVE_INFINITY));
        }
        googleMapOptions.J(X(context, attributeSet));
        googleMapOptions.B(Y(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public static LatLngBounds X(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        int i7 = R$styleable.MapAttrs_latLngBoundsSouthWestLatitude;
        Float fValueOf = typedArrayObtainAttributes.hasValue(i7) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i7, 0.0f)) : null;
        int i8 = R$styleable.MapAttrs_latLngBoundsSouthWestLongitude;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(i8) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i8, 0.0f)) : null;
        int i9 = R$styleable.MapAttrs_latLngBoundsNorthEastLatitude;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(i9) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i9, 0.0f)) : null;
        int i10 = R$styleable.MapAttrs_latLngBoundsNorthEastLongitude;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(i10) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i10, 0.0f)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    public static CameraPosition Y(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        int i7 = R$styleable.MapAttrs_cameraTargetLat;
        LatLng latLng = new LatLng(typedArrayObtainAttributes.hasValue(i7) ? typedArrayObtainAttributes.getFloat(i7, 0.0f) : 0.0f, typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraTargetLng) ? typedArrayObtainAttributes.getFloat(r0, 0.0f) : 0.0f);
        CameraPosition.a aVarA = CameraPosition.A();
        aVarA.c(latLng);
        int i8 = R$styleable.MapAttrs_cameraZoom;
        if (typedArrayObtainAttributes.hasValue(i8)) {
            aVarA.e(typedArrayObtainAttributes.getFloat(i8, 0.0f));
        }
        int i9 = R$styleable.MapAttrs_cameraBearing;
        if (typedArrayObtainAttributes.hasValue(i9)) {
            aVarA.a(typedArrayObtainAttributes.getFloat(i9, 0.0f));
        }
        int i10 = R$styleable.MapAttrs_cameraTilt;
        if (typedArrayObtainAttributes.hasValue(i10)) {
            aVarA.d(typedArrayObtainAttributes.getFloat(i10, 0.0f));
        }
        typedArrayObtainAttributes.recycle();
        return aVarA.b();
    }

    public final GoogleMapOptions A(boolean z7) {
        this.f1248m = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions B(CameraPosition cameraPosition) {
        this.f1239d = cameraPosition;
        return this;
    }

    public final GoogleMapOptions C(boolean z7) {
        this.f1241f = Boolean.valueOf(z7);
        return this;
    }

    public final CameraPosition E() {
        return this.f1239d;
    }

    public final LatLngBounds F() {
        return this.f1251p;
    }

    public final int G() {
        return this.f1238c;
    }

    public final Float H() {
        return this.f1250o;
    }

    public final Float I() {
        return this.f1249n;
    }

    public final GoogleMapOptions J(LatLngBounds latLngBounds) {
        this.f1251p = latLngBounds;
        return this;
    }

    public final GoogleMapOptions K(boolean z7) {
        this.f1246k = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions L(boolean z7) {
        this.f1247l = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions M(int i7) {
        this.f1238c = i7;
        return this;
    }

    public final GoogleMapOptions N(float f7) {
        this.f1250o = Float.valueOf(f7);
        return this;
    }

    public final GoogleMapOptions O(float f7) {
        this.f1249n = Float.valueOf(f7);
        return this;
    }

    public final GoogleMapOptions P(boolean z7) {
        this.f1245j = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions Q(boolean z7) {
        this.f1242g = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions R(boolean z7) {
        this.f1252q = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions S(boolean z7) {
        this.f1244i = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions T(boolean z7) {
        this.f1237b = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions U(boolean z7) {
        this.f1236a = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions V(boolean z7) {
        this.f1240e = Boolean.valueOf(z7);
        return this;
    }

    public final GoogleMapOptions W(boolean z7) {
        this.f1243h = Boolean.valueOf(z7);
        return this;
    }

    public final String toString() {
        return f.c(this).a("MapType", Integer.valueOf(this.f1238c)).a("LiteMode", this.f1246k).a("Camera", this.f1239d).a("CompassEnabled", this.f1241f).a("ZoomControlsEnabled", this.f1240e).a("ScrollGesturesEnabled", this.f1242g).a("ZoomGesturesEnabled", this.f1243h).a("TiltGesturesEnabled", this.f1244i).a("RotateGesturesEnabled", this.f1245j).a("ScrollGesturesEnabledDuringRotateOrZoom", this.f1252q).a("MapToolbarEnabled", this.f1247l).a("AmbientEnabled", this.f1248m).a("MinZoomPreference", this.f1249n).a("MaxZoomPreference", this.f1250o).a("LatLngBoundsForCameraTarget", this.f1251p).a("ZOrderOnTop", this.f1236a).a("UseViewLifecycleInFragment", this.f1237b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.e(parcel, 2, h.a(this.f1236a));
        v1.b.e(parcel, 3, h.a(this.f1237b));
        v1.b.k(parcel, 4, G());
        v1.b.q(parcel, 5, E(), i7, false);
        v1.b.e(parcel, 6, h.a(this.f1240e));
        v1.b.e(parcel, 7, h.a(this.f1241f));
        v1.b.e(parcel, 8, h.a(this.f1242g));
        v1.b.e(parcel, 9, h.a(this.f1243h));
        v1.b.e(parcel, 10, h.a(this.f1244i));
        v1.b.e(parcel, 11, h.a(this.f1245j));
        v1.b.e(parcel, 12, h.a(this.f1246k));
        v1.b.e(parcel, 14, h.a(this.f1247l));
        v1.b.e(parcel, 15, h.a(this.f1248m));
        v1.b.i(parcel, 16, I(), false);
        v1.b.i(parcel, 17, H(), false);
        v1.b.q(parcel, 18, F(), i7, false);
        v1.b.e(parcel, 19, h.a(this.f1252q));
        v1.b.b(parcel, iA);
    }

    public GoogleMapOptions() {
        this.f1238c = -1;
        this.f1249n = null;
        this.f1250o = null;
        this.f1251p = null;
    }
}
