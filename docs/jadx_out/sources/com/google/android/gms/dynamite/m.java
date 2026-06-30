package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class m extends c2.a implements IInterface {
    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final z1.b A0(z1.b bVar, String str, int i7) {
        Parcel parcelU0 = u0();
        c2.c.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(i7);
        Parcel parcelT0 = t0(4, parcelU0);
        z1.b bVarU0 = b.a.u0(parcelT0.readStrongBinder());
        parcelT0.recycle();
        return bVarU0;
    }

    public final z1.b B0(z1.b bVar, String str, boolean z7, long j7) {
        Parcel parcelU0 = u0();
        c2.c.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(z7 ? 1 : 0);
        parcelU0.writeLong(j7);
        Parcel parcelT0 = t0(7, parcelU0);
        z1.b bVarU0 = b.a.u0(parcelT0.readStrongBinder());
        parcelT0.recycle();
        return bVarU0;
    }

    public final int v0() {
        Parcel parcelT0 = t0(6, u0());
        int i7 = parcelT0.readInt();
        parcelT0.recycle();
        return i7;
    }

    public final int w0(z1.b bVar, String str, boolean z7) {
        Parcel parcelU0 = u0();
        c2.c.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(z7 ? 1 : 0);
        Parcel parcelT0 = t0(3, parcelU0);
        int i7 = parcelT0.readInt();
        parcelT0.recycle();
        return i7;
    }

    public final int x0(z1.b bVar, String str, boolean z7) {
        Parcel parcelU0 = u0();
        c2.c.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(z7 ? 1 : 0);
        Parcel parcelT0 = t0(5, parcelU0);
        int i7 = parcelT0.readInt();
        parcelT0.recycle();
        return i7;
    }

    public final z1.b y0(z1.b bVar, String str, int i7) {
        Parcel parcelU0 = u0();
        c2.c.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(i7);
        Parcel parcelT0 = t0(2, parcelU0);
        z1.b bVarU0 = b.a.u0(parcelT0.readStrongBinder());
        parcelT0.recycle();
        return bVarU0;
    }

    public final z1.b z0(z1.b bVar, String str, int i7, z1.b bVar2) {
        Parcel parcelU0 = u0();
        c2.c.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(i7);
        c2.c.b(parcelU0, bVar2);
        Parcel parcelT0 = t0(8, parcelU0);
        z1.b bVarU0 = b.a.u0(parcelT0.readStrongBinder());
        parcelT0.recycle();
        return bVarU0;
    }
}
