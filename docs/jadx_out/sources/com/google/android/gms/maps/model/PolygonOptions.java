package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PolygonOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f1342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f1343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f1347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f1352k;

    PolygonOptions(List list, List list2, float f7, int i7, int i8, float f8, boolean z7, boolean z8, boolean z9, int i9, List list3) {
        this.f1342a = list;
        this.f1343b = list2;
        this.f1344c = f7;
        this.f1345d = i7;
        this.f1346e = i8;
        this.f1347f = f8;
        this.f1348g = z7;
        this.f1349h = z8;
        this.f1350i = z9;
        this.f1351j = i9;
        this.f1352k = list3;
    }

    public final int A() {
        return this.f1346e;
    }

    public final List B() {
        return this.f1342a;
    }

    public final int C() {
        return this.f1345d;
    }

    public final int D() {
        return this.f1351j;
    }

    public final List E() {
        return this.f1352k;
    }

    public final float F() {
        return this.f1344c;
    }

    public final float G() {
        return this.f1347f;
    }

    public final boolean H() {
        return this.f1350i;
    }

    public final boolean I() {
        return this.f1349h;
    }

    public final boolean J() {
        return this.f1348g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.v(parcel, 2, B(), false);
        v1.b.n(parcel, 3, this.f1343b, false);
        v1.b.h(parcel, 4, F());
        v1.b.k(parcel, 5, C());
        v1.b.k(parcel, 6, A());
        v1.b.h(parcel, 7, G());
        v1.b.c(parcel, 8, J());
        v1.b.c(parcel, 9, I());
        v1.b.c(parcel, 10, H());
        v1.b.k(parcel, 11, D());
        v1.b.v(parcel, 12, E(), false);
        v1.b.b(parcel, iA);
    }
}
