package v1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.internal.view.SupportMenu;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: v1.a$a, reason: collision with other inner class name */
    public static class C0159a extends RuntimeException {
        public C0159a(String str, Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static int A(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder B(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iG);
        return strongBinder;
    }

    public static int C(Parcel parcel, int i7) {
        K(parcel, i7, 4);
        return parcel.readInt();
    }

    public static Integer D(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        if (iG == 0) {
            return null;
        }
        J(parcel, i7, iG, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static void E(Parcel parcel, int i7, List list, ClassLoader classLoader) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return;
        }
        parcel.readList(list, classLoader);
        parcel.setDataPosition(iDataPosition + iG);
    }

    public static long F(Parcel parcel, int i7) {
        K(parcel, i7, 8);
        return parcel.readLong();
    }

    public static int G(Parcel parcel, int i7) {
        return (i7 & SupportMenu.CATEGORY_MASK) != -65536 ? (char) (i7 >> 16) : parcel.readInt();
    }

    public static void H(Parcel parcel, int i7) {
        parcel.setDataPosition(parcel.dataPosition() + G(parcel, i7));
    }

    public static int I(Parcel parcel) {
        int iA = A(parcel);
        int iG = G(parcel, iA);
        int iU = u(iA);
        int iDataPosition = parcel.dataPosition();
        if (iU != 20293) {
            throw new C0159a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iA))), parcel);
        }
        int i7 = iG + iDataPosition;
        if (i7 >= iDataPosition && i7 <= parcel.dataSize()) {
            return i7;
        }
        throw new C0159a("Size read is invalid start=" + iDataPosition + " end=" + i7, parcel);
    }

    private static void J(Parcel parcel, int i7, int i8, int i9) {
        if (i8 == i9) {
            return;
        }
        throw new C0159a("Expected size " + i9 + " got " + i8 + " (0x" + Integer.toHexString(i8) + ")", parcel);
    }

    private static void K(Parcel parcel, int i7, int i8) {
        int iG = G(parcel, i7);
        if (iG == i8) {
            return;
        }
        throw new C0159a("Expected size " + i8 + " got " + iG + " (0x" + Integer.toHexString(iG) + ")", parcel);
    }

    public static BigDecimal a(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i8 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iG);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i8);
    }

    public static BigDecimal[] b(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        int i8 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i9] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iG);
        return bigDecimalArr;
    }

    public static BigInteger c(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iG);
        return new BigInteger(bArrCreateByteArray);
    }

    public static BigInteger[] d(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        int i8 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            bigIntegerArr[i9] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iG);
        return bigIntegerArr;
    }

    public static boolean[] e(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iG);
        return zArrCreateBooleanArray;
    }

    public static Bundle f(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iG);
        return bundle;
    }

    public static byte[] g(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iG);
        return bArrCreateByteArray;
    }

    public static double[] h(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iG);
        return dArrCreateDoubleArray;
    }

    public static float[] i(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iG);
        return fArrCreateFloatArray;
    }

    public static int[] j(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iG);
        return iArrCreateIntArray;
    }

    public static long[] k(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iG);
        return jArrCreateLongArray;
    }

    public static Parcel l(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iG);
        parcel.setDataPosition(iDataPosition + iG);
        return parcelObtain;
    }

    public static Parcel[] m(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        int i8 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = parcel.readInt();
            if (i10 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i10);
                parcelArr[i9] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i10);
            } else {
                parcelArr[i9] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iG);
        return parcelArr;
    }

    public static Parcelable n(Parcel parcel, int i7, Parcelable.Creator creator) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iG);
        return parcelable;
    }

    public static String o(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iG);
        return string;
    }

    public static String[] p(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iG);
        return strArrCreateStringArray;
    }

    public static ArrayList q(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iG);
        return arrayListCreateStringArrayList;
    }

    public static Object[] r(Parcel parcel, int i7, Parcelable.Creator creator) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iG);
        return objArrCreateTypedArray;
    }

    public static ArrayList s(Parcel parcel, int i7, Parcelable.Creator creator) {
        int iG = G(parcel, i7);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iG);
        return arrayListCreateTypedArrayList;
    }

    public static void t(Parcel parcel, int i7) {
        if (parcel.dataPosition() == i7) {
            return;
        }
        throw new C0159a("Overread allowed size end=" + i7, parcel);
    }

    public static int u(int i7) {
        return (char) i7;
    }

    public static boolean v(Parcel parcel, int i7) {
        K(parcel, i7, 4);
        return parcel.readInt() != 0;
    }

    public static byte w(Parcel parcel, int i7) {
        K(parcel, i7, 4);
        return (byte) parcel.readInt();
    }

    public static double x(Parcel parcel, int i7) {
        K(parcel, i7, 8);
        return parcel.readDouble();
    }

    public static float y(Parcel parcel, int i7) {
        K(parcel, i7, 4);
        return parcel.readFloat();
    }

    public static Float z(Parcel parcel, int i7) {
        int iG = G(parcel, i7);
        if (iG == 0) {
            return null;
        }
        J(parcel, i7, iG, 4);
        return Float.valueOf(parcel.readFloat());
    }
}
