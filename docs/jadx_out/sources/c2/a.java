package c2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f430b;

    protected a(IBinder iBinder, String str) {
        this.f429a = iBinder;
        this.f430b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f429a;
    }

    protected final Parcel t0(int i7, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f429a.transact(i7, parcel, parcelObtain, 0);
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

    protected final Parcel u0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f430b);
        return parcelObtain;
    }
}
