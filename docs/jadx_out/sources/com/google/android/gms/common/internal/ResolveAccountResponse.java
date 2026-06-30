package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ResolveAccountResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountResponse> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IBinder f1115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConnectionResult f1116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1118e;

    ResolveAccountResponse(int i7, IBinder iBinder, ConnectionResult connectionResult, boolean z7, boolean z8) {
        this.f1114a = i7;
        this.f1115b = iBinder;
        this.f1116c = connectionResult;
        this.f1117d = z7;
        this.f1118e = z8;
    }

    public b A() {
        return b.a.u0(this.f1115b);
    }

    public ConnectionResult B() {
        return this.f1116c;
    }

    public boolean C() {
        return this.f1117d;
    }

    public boolean D() {
        return this.f1118e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolveAccountResponse)) {
            return false;
        }
        ResolveAccountResponse resolveAccountResponse = (ResolveAccountResponse) obj;
        return this.f1116c.equals(resolveAccountResponse.f1116c) && A().equals(resolveAccountResponse.A());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1114a);
        v1.b.j(parcel, 2, this.f1115b, false);
        v1.b.q(parcel, 3, B(), i7, false);
        v1.b.c(parcel, 4, C());
        v1.b.c(parcel, 5, D());
        v1.b.b(parcel, iA);
    }
}
