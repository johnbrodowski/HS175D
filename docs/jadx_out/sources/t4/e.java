package t4;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static byte[] a(double d8) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d8);
        byte[] bArr = new byte[8];
        for (int i7 = 0; i7 < 8; i7++) {
            bArr[i7] = (byte) ((jDoubleToRawLongBits >> (i7 * 8)) & 255);
        }
        return bArr;
    }

    public static byte[] b(float f7) {
        int iFloatToIntBits = Float.floatToIntBits(f7);
        byte[] bArr = new byte[4];
        for (int i7 = 0; i7 < 4; i7++) {
            bArr[i7] = (byte) (iFloatToIntBits >> (24 - (i7 * 8)));
        }
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        for (int i8 = 0; i8 < 2; i8++) {
            byte b8 = bArr2[i8];
            int i9 = 3 - i8;
            bArr2[i8] = bArr2[i9];
            bArr2[i9] = b8;
        }
        return bArr2;
    }

    public static byte[] c(int i7) {
        return new byte[]{(byte) (i7 & 255), (byte) ((i7 >> 8) & 255), (byte) ((i7 >> 16) & 255), (byte) ((i7 >> 24) & 255)};
    }
}
