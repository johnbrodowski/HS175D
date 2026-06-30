package e3;

import android.graphics.Bitmap;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0037: MOVE (r1 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:56), block:B:24:0x0037 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r10v12, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.graphics.pdf.PdfRenderer] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.graphics.pdf.PdfRenderer] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.graphics.pdf.PdfRenderer] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.graphics.pdf.PdfRenderer] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [android.graphics.pdf.PdfRenderer$Page] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.graphics.pdf.PdfRenderer$Page] */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.graphics.pdf.PdfRenderer$Page] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [android.graphics.pdf.PdfRenderer$Page] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap[] a(java.io.File r10, int r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "File no exit"
            r1 = 0
            if (r10 != 0) goto Lb
            java.lang.Exception r10 = new java.lang.Exception
            r10.<init>(r0)
            return r1
        Lb:
            r2 = 268435456(0x10000000, float:2.524355E-29)
            android.os.ParcelFileDescriptor r10 = android.os.ParcelFileDescriptor.open(r10, r2)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L7c java.io.FileNotFoundException -> L99
            if (r10 == 0) goto L25
            android.graphics.pdf.PdfRenderer r2 = new android.graphics.pdf.PdfRenderer     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1d java.io.FileNotFoundException -> L21
            r2.<init>(r10)     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1d java.io.FileNotFoundException -> L21
            goto L26
        L19:
            r11 = move-exception
            r2 = r1
            goto Lb4
        L1d:
            r2 = r1
        L1e:
            r6 = r2
            goto L7f
        L21:
            r2 = r1
        L22:
            r6 = r2
            goto L9c
        L25:
            r2 = r1
        L26:
            int r3 = r2.getPageCount()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74 java.io.FileNotFoundException -> L76
            android.graphics.Bitmap[] r4 = new android.graphics.Bitmap[r3]     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74 java.io.FileNotFoundException -> L76
            r5 = 0
            r6 = r1
        L2e:
            if (r5 >= r3) goto L61
            if (r6 == 0) goto L3a
            r6.close()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            goto L3a
        L36:
            r11 = move-exception
            r1 = r6
            goto Lb4
        L3a:
            android.graphics.pdf.PdfRenderer$Page r6 = r2.openPage(r5)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            int r7 = r11 + 7
            int r7 = r7 / 8
            int r7 = r7 * 8
            int r8 = r6.getHeight()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            int r8 = r8 * r7
            int r9 = r6.getWidth()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            int r8 = r8 / r9
            android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r7, r8, r9)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            r8 = -1
            r7.eraseColor(r8)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            r8 = 1
            r6.render(r7, r1, r1, r8)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            r4[r5] = r7     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L7f java.io.FileNotFoundException -> L9c
            int r5 = r5 + 1
            goto L2e
        L61:
            if (r6 == 0) goto L66
            r6.close()
        L66:
            r2.close()
            r10.close()     // Catch: java.io.IOException -> L6d
            goto L71
        L6d:
            r10 = move-exception
            r10.printStackTrace()
        L71:
            return r4
        L72:
            r11 = move-exception
            goto Lb4
        L74:
            r6 = r1
            goto L7f
        L76:
            r6 = r1
            goto L9c
        L78:
            r11 = move-exception
            r10 = r1
            r2 = r10
            goto Lb4
        L7c:
            r10 = r1
            r2 = r10
            goto L1e
        L7f:
            java.lang.Exception r11 = new java.lang.Exception     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = "Parsing File no error"
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L36
            if (r6 == 0) goto L8b
            r6.close()
        L8b:
            if (r2 == 0) goto L90
            r2.close()
        L90:
            r10.close()     // Catch: java.io.IOException -> L94
            goto L98
        L94:
            r10 = move-exception
            r10.printStackTrace()
        L98:
            return r1
        L99:
            r10 = r1
            r2 = r10
            goto L22
        L9c:
            java.lang.Exception r11 = new java.lang.Exception     // Catch: java.lang.Throwable -> L36
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L36
            if (r6 == 0) goto La6
            r6.close()
        La6:
            if (r2 == 0) goto Lab
            r2.close()
        Lab:
            r10.close()     // Catch: java.io.IOException -> Laf
            goto Lb3
        Laf:
            r10 = move-exception
            r10.printStackTrace()
        Lb3:
            return r1
        Lb4:
            if (r1 == 0) goto Lb9
            r1.close()
        Lb9:
            if (r2 == 0) goto Lbe
            r2.close()
        Lbe:
            r10.close()     // Catch: java.io.IOException -> Lc2
            goto Lc6
        Lc2:
            r10 = move-exception
            r10.printStackTrace()
        Lc6:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.h.a(java.io.File, int):android.graphics.Bitmap[]");
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] c(Bitmap bitmap) {
        int width = bitmap.getWidth() % 8 == 0 ? bitmap.getWidth() / 8 : (bitmap.getWidth() / 8) + 1;
        String str = "BITMAP 0,0," + width + "," + bitmap.getHeight() + ",0,";
        int i7 = 0;
        byte[] bArrB = a.b(bitmap, 128, false);
        int width2 = bitmap.getWidth() % 8;
        if (width2 != 0) {
            while (i7 < bArrB.length) {
                i7 += width;
                int i8 = i7 - 1;
                bArrB[i8] = (byte) (bArrB[i8] | ((byte) (255 >> width2)));
            }
        }
        return b(str.getBytes("GB18030"), bArrB);
    }

    public static byte[] d(Bitmap bitmap) {
        int width = bitmap.getWidth() % 8 == 0 ? bitmap.getWidth() / 8 : (bitmap.getWidth() / 8) + 1;
        int height = bitmap.getHeight();
        byte[] bArrB = a.b(bitmap, 190, true);
        int width2 = bitmap.getWidth() % 8;
        if (width2 != 0) {
            int i7 = 0;
            while (i7 < bArrB.length) {
                i7 += width;
                int i8 = i7 - 1;
                bArrB[i8] = (byte) (bArrB[i8] | ((byte) (255 >> width2)));
            }
        }
        byte[] bArrA = new byte[0];
        try {
            bArrA = k.a(bArrB, 9);
        } catch (IOException e8) {
            e8.printStackTrace();
        }
        return b(("BITMAP 0,0," + width + "," + height + ",3," + bArrA.length + ",").getBytes("GB18030"), bArrA);
    }
}
