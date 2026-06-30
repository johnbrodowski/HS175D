package y2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f13137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13138b;

    protected a(IBinder iBinder, String str) {
        this.f13137a = iBinder;
        this.f13138b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13137a;
    }

    protected final Parcel t0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f13138b);
        return parcelObtain;
    }

    protected final void u0(int i7, Parcel parcel) {
        try {
            this.f13137a.transact(i7, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
