package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public class Cap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Cap> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.a f1291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Float f1292c;

    private Cap(int i7, h2.a aVar, Float f7) {
        boolean z7 = false;
        boolean z8 = f7 != null && f7.floatValue() > 0.0f;
        if (i7 != 3 || (aVar != null && z8)) {
            z7 = true;
        }
        u1.g.b(z7, String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", Integer.valueOf(i7), aVar, f7));
        this.f1290a = i7;
        this.f1291b = aVar;
        this.f1292c = f7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.f1290a == cap.f1290a && u1.f.a(this.f1291b, cap.f1291b) && u1.f.a(this.f1292c, cap.f1292c);
    }

    public int hashCode() {
        return u1.f.b(Integer.valueOf(this.f1290a), this.f1291b, this.f1292c);
    }

    public String toString() {
        int i7 = this.f1290a;
        StringBuilder sb = new StringBuilder(23);
        sb.append("[Cap: type=");
        sb.append(i7);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 2, this.f1290a);
        h2.a aVar = this.f1291b;
        v1.b.j(parcel, 3, aVar == null ? null : aVar.a().asBinder(), false);
        v1.b.i(parcel, 4, this.f1292c, false);
        v1.b.b(parcel, iA);
    }

    Cap(int i7, IBinder iBinder, Float f7) {
        this(i7, iBinder == null ? null : new h2.a(b.a.u0(iBinder)), f7);
    }

    protected Cap(int i7) {
        this(i7, (h2.a) null, (Float) null);
    }
}
