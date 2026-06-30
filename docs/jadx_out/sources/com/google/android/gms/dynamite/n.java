package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class n extends c2.a implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final z1.b v0(z1.b bVar, String str, int i7, z1.b bVar2) {
        Parcel parcelU0 = u0();
        c2.c.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(i7);
        c2.c.b(parcelU0, bVar2);
        Parcel parcelT0 = t0(2, parcelU0);
        z1.b bVarU0 = b.a.u0(parcelT0.readStrongBinder());
        parcelT0.recycle();
        return bVarU0;
    }

    public final z1.b w0(z1.b bVar, String str, int i7, z1.b bVar2) {
        Parcel parcelU0 = u0();
        c2.c.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(i7);
        c2.c.b(parcelU0, bVar2);
        Parcel parcelT0 = t0(3, parcelU0);
        z1.b bVarU0 = b.a.u0(parcelT0.readStrongBinder());
        parcelT0.recycle();
        return bVarU0;
    }
}
