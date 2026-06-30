package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f1210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f1212d;

    zzs(String str, IBinder iBinder, boolean z7, boolean z8) {
        this.f1209a = str;
        m mVar = null;
        if (iBinder != null) {
            try {
                z1.b bVarU = u1.s.u0(iBinder).u();
                byte[] bArr = bVarU == null ? null : (byte[]) z1.d.v0(bVarU);
                if (bArr != null) {
                    mVar = new m(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e8) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e8);
            }
        }
        this.f1210b = mVar;
        this.f1211c = z7;
        this.f1212d = z8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String str = this.f1209a;
        int iA = v1.b.a(parcel);
        v1.b.r(parcel, 1, str, false);
        l lVar = this.f1210b;
        if (lVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            lVar = null;
        }
        v1.b.j(parcel, 2, lVar, false);
        v1.b.c(parcel, 3, this.f1211c);
        v1.b.c(parcel, 4, this.f1212d);
        v1.b.b(parcel, iA);
    }
}
