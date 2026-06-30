package p1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static int[] a(int[] iArr) {
        int[] iArr2 = new int[iArr.length];
        if (iArr.length == 0) {
            return iArr2;
        }
        int i7 = 0;
        iArr2[0] = 0;
        for (int i8 = 1; i8 < iArr.length; i8++) {
            if (iArr[i8] != iArr[i8 - 1]) {
                i7++;
            }
            iArr2[i8] = i7;
        }
        return iArr2;
    }

    public static int[] b(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i7 = -1;
        int i8 = 0;
        while (i8 < length) {
            int i9 = iArr[i8];
            Integer numValueOf = Integer.valueOf(i9);
            if (i7 != i9) {
                arrayList.add(numValueOf);
            }
            i8++;
            i7 = i9;
        }
        int[] iArr2 = new int[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            iArr2[i10] = ((Integer) arrayList.get(i10)).intValue();
        }
        return iArr2;
    }
}
