package y2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends u implements a0 {
    public z() {
        super("com.google.android.play.core.assetpacks.protocol.IAssetModuleServiceCallback");
    }

    @Override // y2.u
    protected final boolean t0(int i7, Parcel parcel, Parcel parcel2, int i8) {
        switch (i7) {
            case 2:
                int i9 = parcel.readInt();
                Bundle bundle = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                D(i9, bundle);
                return true;
            case 3:
                int i10 = parcel.readInt();
                Bundle bundle2 = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                l(i10, bundle2);
                return true;
            case 4:
                int i11 = parcel.readInt();
                Bundle bundle3 = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                j(i11, bundle3);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                v.b(parcel);
                L(arrayListCreateTypedArrayList);
                return true;
            case 6:
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle4 = (Bundle) v.a(parcel, creator);
                Bundle bundle5 = (Bundle) v.a(parcel, creator);
                v.b(parcel);
                M(bundle4, bundle5);
                return true;
            case 7:
                Bundle bundle6 = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                F(bundle6);
                return true;
            case 8:
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle7 = (Bundle) v.a(parcel, creator2);
                Bundle bundle8 = (Bundle) v.a(parcel, creator2);
                v.b(parcel);
                i0(bundle7, bundle8);
                return true;
            case 9:
            default:
                return false;
            case 10:
                Parcelable.Creator creator3 = Bundle.CREATOR;
                Bundle bundle9 = (Bundle) v.a(parcel, creator3);
                Bundle bundle10 = (Bundle) v.a(parcel, creator3);
                v.b(parcel);
                i(bundle9, bundle10);
                return true;
            case 11:
                Parcelable.Creator creator4 = Bundle.CREATOR;
                Bundle bundle11 = (Bundle) v.a(parcel, creator4);
                Bundle bundle12 = (Bundle) v.a(parcel, creator4);
                v.b(parcel);
                C(bundle11, bundle12);
                return true;
            case 12:
                Parcelable.Creator creator5 = Bundle.CREATOR;
                Bundle bundle13 = (Bundle) v.a(parcel, creator5);
                Bundle bundle14 = (Bundle) v.a(parcel, creator5);
                v.b(parcel);
                T(bundle13, bundle14);
                return true;
            case 13:
                Parcelable.Creator creator6 = Bundle.CREATOR;
                Bundle bundle15 = (Bundle) v.a(parcel, creator6);
                Bundle bundle16 = (Bundle) v.a(parcel, creator6);
                v.b(parcel);
                H(bundle15, bundle16);
                return true;
            case 14:
                Parcelable.Creator creator7 = Bundle.CREATOR;
                Bundle bundle17 = (Bundle) v.a(parcel, creator7);
                Bundle bundle18 = (Bundle) v.a(parcel, creator7);
                v.b(parcel);
                v(bundle17, bundle18);
                return true;
            case 15:
                Bundle bundle19 = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                V(bundle19);
                return true;
        }
    }
}
