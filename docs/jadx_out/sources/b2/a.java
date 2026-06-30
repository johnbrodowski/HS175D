package b2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f228b;

    protected a(IBinder iBinder, String str) {
        this.f227a = iBinder;
        this.f228b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f227a;
    }

    protected final Parcel t0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f228b);
        return parcelObtain;
    }

    protected final Parcel u0(int i7, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f227a.transact(i7, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e8) {
                parcelObtain.recycle();
                throw e8;
            }
        } finally {
            parcel.recycle();
        }
    }
}
