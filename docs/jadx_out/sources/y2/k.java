package y2;

import androidx.recyclerview.widget.ItemTouchHelper;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static long a(l lVar, InputStream inputStream, OutputStream outputStream, long j7) throws IOException {
        byte[] bArr = new byte[16384];
        DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(inputStream, 4096));
        int i7 = dataInputStream.readInt();
        if (i7 != -771763713) {
            throw new j("Unexpected magic=".concat(String.format("%x", Integer.valueOf(i7))));
        }
        int i8 = dataInputStream.read();
        if (i8 != 4) {
            throw new j("Unexpected version=" + i8);
        }
        long j8 = 0;
        while (true) {
            long j9 = j7 - j8;
            try {
                int unsignedShort = dataInputStream.read();
                if (unsignedShort == -1) {
                    throw new IOException("Patch file overrun");
                }
                if (unsignedShort == 0) {
                    outputStream.flush();
                    return j8;
                }
                switch (unsignedShort) {
                    case 247:
                        unsignedShort = dataInputStream.readUnsignedShort();
                        c(bArr, dataInputStream, outputStream, unsignedShort, j9);
                        break;
                    case 248:
                        unsignedShort = dataInputStream.readInt();
                        c(bArr, dataInputStream, outputStream, unsignedShort, j9);
                        break;
                    case 249:
                        long unsignedShort2 = dataInputStream.readUnsignedShort();
                        unsignedShort = dataInputStream.read();
                        if (unsignedShort == -1) {
                            throw new IOException("Unexpected end of patch");
                        }
                        b(bArr, lVar, outputStream, unsignedShort2, unsignedShort, j9);
                        break;
                        break;
                    case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                        long unsignedShort3 = dataInputStream.readUnsignedShort();
                        unsignedShort = dataInputStream.readUnsignedShort();
                        b(bArr, lVar, outputStream, unsignedShort3, unsignedShort, j9);
                        break;
                    case 251:
                        long unsignedShort4 = dataInputStream.readUnsignedShort();
                        unsignedShort = dataInputStream.readInt();
                        b(bArr, lVar, outputStream, unsignedShort4, unsignedShort, j9);
                        break;
                    case 252:
                        long j10 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.read();
                        if (unsignedShort == -1) {
                            throw new IOException("Unexpected end of patch");
                        }
                        b(bArr, lVar, outputStream, j10, unsignedShort, j9);
                        break;
                        break;
                    case 253:
                        long j11 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.readUnsignedShort();
                        b(bArr, lVar, outputStream, j11, unsignedShort, j9);
                        break;
                    case 254:
                        long j12 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.readInt();
                        b(bArr, lVar, outputStream, j12, unsignedShort, j9);
                        break;
                    case 255:
                        long j13 = dataInputStream.readLong();
                        unsignedShort = dataInputStream.readInt();
                        b(bArr, lVar, outputStream, j13, unsignedShort, j9);
                        break;
                    default:
                        c(bArr, dataInputStream, outputStream, unsignedShort, j9);
                        break;
                }
                j8 += (long) unsignedShort;
            } catch (Throwable th) {
                outputStream.flush();
                throw th;
            }
        }
    }

    private static void b(byte[] bArr, l lVar, OutputStream outputStream, long j7, int i7, long j8) throws IOException {
        InputStream inputStreamC;
        if (i7 < 0) {
            throw new IOException("copyLength negative");
        }
        if (j7 < 0) {
            throw new IOException("inputOffset negative");
        }
        long j9 = i7;
        if (j9 > j8) {
            throw new IOException("Output length overrun");
        }
        try {
            inputStreamC = new m(lVar, j7, j9, false).c();
        } catch (EOFException e8) {
            throw new IOException("patch underrun", e8);
        }
        while (i7 > 0) {
            try {
                int iMin = Math.min(i7, 16384);
                int i8 = 0;
                while (i8 < iMin) {
                    int i9 = inputStreamC.read(bArr, i8, iMin - i8);
                    if (i9 == -1) {
                        throw new IOException("truncated input stream");
                    }
                    i8 += i9;
                    throw new IOException("patch underrun", e8);
                }
                outputStream.write(bArr, 0, iMin);
                i7 -= iMin;
            } finally {
            }
        }
        inputStreamC.close();
    }

    private static void c(byte[] bArr, DataInputStream dataInputStream, OutputStream outputStream, int i7, long j7) throws IOException {
        if (i7 < 0) {
            throw new IOException("copyLength negative");
        }
        if (i7 > j7) {
            throw new IOException("Output length overrun");
        }
        while (i7 > 0) {
            try {
                int iMin = Math.min(i7, 16384);
                dataInputStream.readFully(bArr, 0, iMin);
                outputStream.write(bArr, 0, iMin);
                i7 -= iMin;
            } catch (EOFException unused) {
                throw new IOException("patch underrun");
            }
        }
    }
}
