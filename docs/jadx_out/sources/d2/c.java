package d2;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a implements r {
    c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate");
    }

    @Override // d2.r
    public final int b() {
        Parcel parcelU0 = u0(16, t0());
        int i7 = parcelU0.readInt();
        parcelU0.recycle();
        return i7;
    }

    @Override // d2.r
    public final void m0(List list) {
        Parcel parcelT0 = t0();
        parcelT0.writeTypedList(list);
        v0(3, parcelT0);
    }

    @Override // d2.r
    public final boolean o(r rVar) {
        Parcel parcelT0 = t0();
        h.c(parcelT0, rVar);
        Parcel parcelU0 = u0(15, parcelT0);
        boolean zE = h.e(parcelU0);
        parcelU0.recycle();
        return zE;
    }

    @Override // d2.r
    public final void remove() {
        v0(1, t0());
    }
}
