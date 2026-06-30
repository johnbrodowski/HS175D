package e3;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b8 : bArr) {
            sb.append(String.format("%02X ", Byte.valueOf(b8)));
        }
        return sb.toString();
    }

    public static byte[] b(Vector vector) {
        byte[] bArr = new byte[vector.size()];
        if (vector.size() > 0) {
            for (int i7 = 0; i7 < vector.size(); i7++) {
                bArr[i7] = ((Byte) vector.get(i7)).byteValue();
            }
        }
        return bArr;
    }

    public static List c(byte[] bArr, int i7) {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length / i7;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            byte[] bArr2 = new byte[i7];
            for (int i10 = 0; i10 < i7; i10++) {
                bArr2[i10] = bArr[(i9 * i7) + i10];
            }
            i8 += i7;
            arrayList.add(bArr2);
        }
        if (i8 < bArr.length) {
            byte[] bArr3 = new byte[bArr.length - i8];
            for (int i11 = 0; i11 < bArr.length - i8; i11++) {
                bArr3[i11] = bArr[i8 + i11];
            }
            arrayList.add(bArr3);
        }
        return arrayList;
    }

    public static byte[] d(byte[] bArr, int i7, int i8) {
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, i7, bArr2, 0, i8);
        return bArr2;
    }
}
