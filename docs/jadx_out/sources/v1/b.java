package v1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.internal.view.SupportMenu;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static int a(Parcel parcel) {
        return w(parcel, 20293);
    }

    public static void b(Parcel parcel, int i7) {
        x(parcel, i7);
    }

    public static void c(Parcel parcel, int i7, boolean z7) {
        y(parcel, i7, 4);
        parcel.writeInt(z7 ? 1 : 0);
    }

    public static void d(Parcel parcel, int i7, Bundle bundle, boolean z7) {
        if (bundle == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.writeBundle(bundle);
            x(parcel, iW);
        }
    }

    public static void e(Parcel parcel, int i7, byte b8) {
        y(parcel, i7, 4);
        parcel.writeInt(b8);
    }

    public static void f(Parcel parcel, int i7, byte[] bArr, boolean z7) {
        if (bArr == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.writeByteArray(bArr);
            x(parcel, iW);
        }
    }

    public static void g(Parcel parcel, int i7, double d8) {
        y(parcel, i7, 8);
        parcel.writeDouble(d8);
    }

    public static void h(Parcel parcel, int i7, float f7) {
        y(parcel, i7, 4);
        parcel.writeFloat(f7);
    }

    public static void i(Parcel parcel, int i7, Float f7, boolean z7) {
        if (f7 != null) {
            y(parcel, i7, 4);
            parcel.writeFloat(f7.floatValue());
        } else if (z7) {
            y(parcel, i7, 0);
        }
    }

    public static void j(Parcel parcel, int i7, IBinder iBinder, boolean z7) {
        if (iBinder == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.writeStrongBinder(iBinder);
            x(parcel, iW);
        }
    }

    public static void k(Parcel parcel, int i7, int i8) {
        y(parcel, i7, 4);
        parcel.writeInt(i8);
    }

    public static void l(Parcel parcel, int i7, int[] iArr, boolean z7) {
        if (iArr == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.writeIntArray(iArr);
            x(parcel, iW);
        }
    }

    public static void m(Parcel parcel, int i7, Integer num, boolean z7) {
        if (num != null) {
            y(parcel, i7, 4);
            parcel.writeInt(num.intValue());
        } else if (z7) {
            y(parcel, i7, 0);
        }
    }

    public static void n(Parcel parcel, int i7, List list, boolean z7) {
        if (list == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.writeList(list);
            x(parcel, iW);
        }
    }

    public static void o(Parcel parcel, int i7, long j7) {
        y(parcel, i7, 8);
        parcel.writeLong(j7);
    }

    public static void p(Parcel parcel, int i7, Parcel parcel2, boolean z7) {
        if (parcel2 == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            x(parcel, iW);
        }
    }

    public static void q(Parcel parcel, int i7, Parcelable parcelable, int i8, boolean z7) {
        if (parcelable == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcelable.writeToParcel(parcel, i8);
            x(parcel, iW);
        }
    }

    public static void r(Parcel parcel, int i7, String str, boolean z7) {
        if (str == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.writeString(str);
            x(parcel, iW);
        }
    }

    public static void s(Parcel parcel, int i7, String[] strArr, boolean z7) {
        if (strArr == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.writeStringArray(strArr);
            x(parcel, iW);
        }
    }

    public static void t(Parcel parcel, int i7, List list, boolean z7) {
        if (list == null) {
            if (z7) {
                y(parcel, i7, 0);
            }
        } else {
            int iW = w(parcel, i7);
            parcel.writeStringList(list);
            x(parcel, iW);
        }
    }

    public static void u(Parcel parcel, int i7, Parcelable[] parcelableArr, int i8, boolean z7) {
        if (parcelableArr == null) {
            if (z7) {
                y(parcel, i7, 0);
                return;
            }
            return;
        }
        int iW = w(parcel, i7);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                z(parcel, parcelable, i8);
            }
        }
        x(parcel, iW);
    }

    public static void v(Parcel parcel, int i7, List list, boolean z7) {
        if (list == null) {
            if (z7) {
                y(parcel, i7, 0);
                return;
            }
            return;
        }
        int iW = w(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            Parcelable parcelable = (Parcelable) list.get(i8);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                z(parcel, parcelable, 0);
            }
        }
        x(parcel, iW);
    }

    private static int w(Parcel parcel, int i7) {
        parcel.writeInt(i7 | SupportMenu.CATEGORY_MASK);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void x(Parcel parcel, int i7) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i7 - 4);
        parcel.writeInt(iDataPosition - i7);
        parcel.setDataPosition(iDataPosition);
    }

    private static void y(Parcel parcel, int i7, int i8) {
        parcel.writeInt(i7 | (i8 << 16));
    }

    private static void z(Parcel parcel, Parcelable parcelable, int i7) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i7);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
