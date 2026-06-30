package y2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w extends a implements y {
    w(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetModuleService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y2.y
    public final void A(String str, Bundle bundle, Bundle bundle2, a0 a0Var) {
        Parcel parcelT0 = t0();
        parcelT0.writeString(str);
        v.c(parcelT0, bundle);
        v.c(parcelT0, bundle2);
        parcelT0.writeStrongBinder(a0Var);
        u0(9, parcelT0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y2.y
    public final void O(String str, Bundle bundle, a0 a0Var) {
        Parcel parcelT0 = t0();
        parcelT0.writeString(str);
        v.c(parcelT0, bundle);
        parcelT0.writeStrongBinder(a0Var);
        u0(5, parcelT0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y2.y
    public final void P(String str, Bundle bundle, Bundle bundle2, a0 a0Var) {
        Parcel parcelT0 = t0();
        parcelT0.writeString(str);
        v.c(parcelT0, bundle);
        v.c(parcelT0, bundle2);
        parcelT0.writeStrongBinder(a0Var);
        u0(7, parcelT0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y2.y
    public final void e0(String str, Bundle bundle, Bundle bundle2, a0 a0Var) {
        Parcel parcelT0 = t0();
        parcelT0.writeString(str);
        v.c(parcelT0, bundle);
        v.c(parcelT0, bundle2);
        parcelT0.writeStrongBinder(a0Var);
        u0(11, parcelT0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y2.y
    public final void f0(String str, Bundle bundle, a0 a0Var) {
        Parcel parcelT0 = t0();
        parcelT0.writeString(str);
        v.c(parcelT0, bundle);
        parcelT0.writeStrongBinder(a0Var);
        u0(10, parcelT0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y2.y
    public final void g0(String str, Bundle bundle, Bundle bundle2, a0 a0Var) {
        Parcel parcelT0 = t0();
        parcelT0.writeString(str);
        v.c(parcelT0, bundle);
        v.c(parcelT0, bundle2);
        parcelT0.writeStrongBinder(a0Var);
        u0(6, parcelT0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y2.y
    public final void m(String str, List list, Bundle bundle, a0 a0Var) {
        Parcel parcelT0 = t0();
        parcelT0.writeString(str);
        parcelT0.writeTypedList(list);
        v.c(parcelT0, bundle);
        parcelT0.writeStrongBinder(a0Var);
        u0(14, parcelT0);
    }
}
