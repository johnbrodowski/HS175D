package e3;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static byte[] a(Bitmap bitmap, int i7, boolean z7) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i8 = width * height;
        byte[] bArr = new byte[i8];
        int[] iArr = new int[i8];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i9 = 0; i9 < height; i9++) {
            for (int i10 = 0; i10 < width; i10++) {
                int i11 = (i9 * width) + i10;
                int i12 = iArr[i11];
                int i13 = (int) ((((double) ((16711680 & i12) >> 16)) * 0.299d) + (((double) ((65280 & i12) >> 8)) * 0.587d) + (((double) (i12 & 255)) * 0.114d));
                byte b8 = z7 ? (byte) 1 : (byte) 0;
                byte b9 = (byte) (!z7 ? 1 : 0);
                if (i13 >= i7) {
                    b8 = b9;
                }
                bArr[i11] = b8;
            }
        }
        return bArr;
    }

    public static byte[] b(Bitmap bitmap, int i7, boolean z7) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i8 = ((width - 1) / 8) + 1;
        byte[] bArr = new byte[i8 * height];
        byte[] bArrA = a(bitmap, i7, z7);
        for (int i9 = 0; i9 < height; i9++) {
            for (int i10 = 0; i10 < i8; i10++) {
                byte b8 = 0;
                for (int i11 = 0; i11 < 8; i11++) {
                    int i12 = i10 << 3;
                    if (i12 + i11 < width) {
                        b8 = (byte) (b8 | ((bArrA[((i9 * width) + i12) + i11] & 1) << (7 - i11)));
                    }
                }
                bArr[(i9 * i8) + i10] = b8;
            }
        }
        return bArr;
    }

    public static byte[] c(Bitmap bitmap, boolean z7) {
        return b(bitmap, 128, z7);
    }
}
