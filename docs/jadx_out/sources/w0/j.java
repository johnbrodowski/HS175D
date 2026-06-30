package w0;

import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import l0.f;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f12555a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f12556b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f12557a;

        a(ByteBuffer byteBuffer) {
            this.f12557a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // w0.j.c
        public int a(byte[] bArr, int i7) {
            int iMin = Math.min(i7, this.f12557a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f12557a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // w0.j.c
        public short b() {
            return (short) (d() & 255);
        }

        @Override // w0.j.c
        public int c() {
            return ((d() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (d() & 255);
        }

        @Override // w0.j.c
        public int d() {
            if (this.f12557a.remaining() < 1) {
                return -1;
            }
            return this.f12557a.get();
        }

        @Override // w0.j.c
        public long skip(long j7) {
            int iMin = (int) Math.min(this.f12557a.remaining(), j7);
            ByteBuffer byteBuffer = this.f12557a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f12558a;

        b(byte[] bArr, int i7) {
            this.f12558a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i7);
        }

        private boolean c(int i7, int i8) {
            return this.f12558a.remaining() - i7 >= i8;
        }

        short a(int i7) {
            if (c(i7, 2)) {
                return this.f12558a.getShort(i7);
            }
            return (short) -1;
        }

        int b(int i7) {
            if (c(i7, 4)) {
                return this.f12558a.getInt(i7);
            }
            return -1;
        }

        int d() {
            return this.f12558a.remaining();
        }

        void e(ByteOrder byteOrder) {
            this.f12558a.order(byteOrder);
        }
    }

    private interface c {
        int a(byte[] bArr, int i7);

        short b();

        int c();

        int d();

        long skip(long j7);
    }

    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f12559a;

        d(InputStream inputStream) {
            this.f12559a = inputStream;
        }

        @Override // w0.j.c
        public int a(byte[] bArr, int i7) throws IOException {
            int i8 = i7;
            while (i8 > 0) {
                int i9 = this.f12559a.read(bArr, i7 - i8, i8);
                if (i9 == -1) {
                    break;
                }
                i8 -= i9;
            }
            return i7 - i8;
        }

        @Override // w0.j.c
        public short b() {
            return (short) (this.f12559a.read() & 255);
        }

        @Override // w0.j.c
        public int c() {
            return ((this.f12559a.read() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (this.f12559a.read() & 255);
        }

        @Override // w0.j.c
        public int d() {
            return this.f12559a.read();
        }

        @Override // w0.j.c
        public long skip(long j7) throws IOException {
            if (j7 < 0) {
                return 0L;
            }
            long j8 = j7;
            while (j8 > 0) {
                long jSkip = this.f12559a.skip(j8);
                if (jSkip <= 0) {
                    if (this.f12559a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j8 -= jSkip;
            }
            return j7 - j8;
        }
    }

    private static int d(int i7, int i8) {
        return i7 + 2 + (i8 * 12);
    }

    private int e(c cVar, p0.b bVar) {
        int iC = cVar.c();
        if (!g(iC)) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iC);
            }
            return -1;
        }
        int i7 = i(cVar);
        if (i7 == -1) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
            }
            return -1;
        }
        byte[] bArr = (byte[]) bVar.d(i7, byte[].class);
        try {
            return k(cVar, bArr, i7);
        } finally {
            bVar.c(bArr, byte[].class);
        }
    }

    private f.a f(c cVar) {
        int iC = cVar.c();
        if (iC == 65496) {
            return f.a.JPEG;
        }
        int iC2 = ((iC << 16) & SupportMenu.CATEGORY_MASK) | (cVar.c() & 65535);
        if (iC2 == -1991225785) {
            cVar.skip(21L);
            return cVar.d() >= 3 ? f.a.PNG_A : f.a.PNG;
        }
        if ((iC2 >> 8) == 4671814) {
            return f.a.GIF;
        }
        if (iC2 != 1380533830) {
            return f.a.UNKNOWN;
        }
        cVar.skip(4L);
        if ((((cVar.c() << 16) & SupportMenu.CATEGORY_MASK) | (cVar.c() & 65535)) != 1464156752) {
            return f.a.UNKNOWN;
        }
        int iC3 = ((cVar.c() << 16) & SupportMenu.CATEGORY_MASK) | (cVar.c() & 65535);
        if ((iC3 & InputDeviceCompat.SOURCE_ANY) != 1448097792) {
            return f.a.UNKNOWN;
        }
        int i7 = iC3 & 255;
        if (i7 == 88) {
            cVar.skip(4L);
            return (cVar.d() & 16) != 0 ? f.a.WEBP_A : f.a.WEBP;
        }
        if (i7 != 76) {
            return f.a.WEBP;
        }
        cVar.skip(4L);
        return (cVar.d() & 8) != 0 ? f.a.WEBP_A : f.a.WEBP;
    }

    private static boolean g(int i7) {
        return (i7 & 65496) == 65496 || i7 == 19789 || i7 == 18761;
    }

    private boolean h(byte[] bArr, int i7) {
        boolean z7 = bArr != null && i7 > f12555a.length;
        if (z7) {
            int i8 = 0;
            while (true) {
                byte[] bArr2 = f12555a;
                if (i8 >= bArr2.length) {
                    break;
                }
                if (bArr[i8] != bArr2[i8]) {
                    return false;
                }
                i8++;
            }
        }
        return z7;
    }

    private int i(c cVar) {
        short sB;
        int iC;
        long j7;
        long jSkip;
        do {
            short sB2 = cVar.b();
            if (sB2 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sB2));
                }
                return -1;
            }
            sB = cVar.b();
            if (sB == 218) {
                return -1;
            }
            if (sB == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iC = cVar.c() - 2;
            if (sB == 225) {
                return iC;
            }
            j7 = iC;
            jSkip = cVar.skip(j7);
        } while (jSkip == j7);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) sB) + ", wanted to skip: " + iC + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    private static int j(b bVar) {
        ByteOrder byteOrder;
        short sA = bVar.a(6);
        if (sA == 19789) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (sA == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sA));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        bVar.e(byteOrder);
        int iB = bVar.b(10) + 6;
        short sA2 = bVar.a(iB);
        for (int i7 = 0; i7 < sA2; i7++) {
            int iD = d(iB, i7);
            short sA3 = bVar.a(iD);
            if (sA3 == 274) {
                short sA4 = bVar.a(iD + 2);
                if (sA4 >= 1 && sA4 <= 12) {
                    int iB2 = bVar.b(iD + 4);
                    if (iB2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i7 + " tagType=" + ((int) sA3) + " formatCode=" + ((int) sA4) + " componentCount=" + iB2);
                        }
                        int i8 = iB2 + f12556b[sA4];
                        if (i8 <= 4) {
                            int i9 = iD + 8;
                            if (i9 >= 0 && i9 <= bVar.d()) {
                                if (i8 >= 0 && i8 + i9 <= bVar.d()) {
                                    return bVar.a(i9);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sA3));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i9 + " tagType=" + ((int) sA3));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sA4));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sA4));
                }
            }
        }
        return -1;
    }

    private int k(c cVar, byte[] bArr, int i7) {
        int iA = cVar.a(bArr, i7);
        if (iA == i7) {
            if (h(bArr, i7)) {
                return j(new b(bArr, i7));
            }
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i7 + ", actually read: " + iA);
        }
        return -1;
    }

    @Override // l0.f
    public f.a a(ByteBuffer byteBuffer) {
        return f(new a((ByteBuffer) j1.h.d(byteBuffer)));
    }

    @Override // l0.f
    public int b(InputStream inputStream, p0.b bVar) {
        return e(new d((InputStream) j1.h.d(inputStream)), (p0.b) j1.h.d(bVar));
    }

    @Override // l0.f
    public f.a c(InputStream inputStream) {
        return f(new d((InputStream) j1.h.d(inputStream)));
    }
}
