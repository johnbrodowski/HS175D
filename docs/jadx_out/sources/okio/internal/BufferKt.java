package okio.internal;

import h6.g;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.j;
import okhttp3.internal.connection.RealConnection;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import okio.Platform;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio.Utf8;
import okio.Util;
import q6.o;

/* JADX INFO: loaded from: classes.dex */
public final class BufferKt {
    private static final byte[] HEX_DIGIT_BYTES = Platform.asUtf8ToByteArray("0123456789abcdef");
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    public static final void commonClear(Buffer commonClear) throws EOFException {
        j.e(commonClear, "$this$commonClear");
        commonClear.skip(commonClear.size());
    }

    public static final long commonCompleteSegmentByteCount(Buffer commonCompleteSegmentByteCount) {
        j.e(commonCompleteSegmentByteCount, "$this$commonCompleteSegmentByteCount");
        long size = commonCompleteSegmentByteCount.size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = commonCompleteSegmentByteCount.head;
        j.c(segment);
        Segment segment2 = segment.prev;
        j.c(segment2);
        int i7 = segment2.limit;
        return (i7 >= 8192 || !segment2.owner) ? size : size - ((long) (i7 - segment2.pos));
    }

    public static final Buffer commonCopy(Buffer commonCopy) {
        j.e(commonCopy, "$this$commonCopy");
        Buffer buffer = new Buffer();
        if (commonCopy.size() == 0) {
            return buffer;
        }
        Segment segment = commonCopy.head;
        j.c(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            j.c(segment3);
            j.c(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer.setSize$okio(commonCopy.size());
        return buffer;
    }

    public static final Buffer commonCopyTo(Buffer commonCopyTo, Buffer out, long j7, long j8) {
        j.e(commonCopyTo, "$this$commonCopyTo");
        j.e(out, "out");
        Util.checkOffsetAndCount(commonCopyTo.size(), j7, j8);
        if (j8 == 0) {
            return commonCopyTo;
        }
        out.setSize$okio(out.size() + j8);
        Segment segment = commonCopyTo.head;
        while (true) {
            j.c(segment);
            int i7 = segment.limit;
            int i8 = segment.pos;
            if (j7 < i7 - i8) {
                break;
            }
            j7 -= (long) (i7 - i8);
            segment = segment.next;
        }
        while (j8 > 0) {
            j.c(segment);
            Segment segmentSharedCopy = segment.sharedCopy();
            int i9 = segmentSharedCopy.pos + ((int) j7);
            segmentSharedCopy.pos = i9;
            segmentSharedCopy.limit = Math.min(i9 + ((int) j8), segmentSharedCopy.limit);
            Segment segment2 = out.head;
            if (segment2 == null) {
                segmentSharedCopy.prev = segmentSharedCopy;
                segmentSharedCopy.next = segmentSharedCopy;
                out.head = segmentSharedCopy;
            } else {
                j.c(segment2);
                Segment segment3 = segment2.prev;
                j.c(segment3);
                segment3.push(segmentSharedCopy);
            }
            j8 -= (long) (segmentSharedCopy.limit - segmentSharedCopy.pos);
            segment = segment.next;
            j7 = 0;
        }
        return commonCopyTo;
    }

    public static final boolean commonEquals(Buffer commonEquals, Object obj) {
        j.e(commonEquals, "$this$commonEquals");
        if (commonEquals == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        if (commonEquals.size() != buffer.size()) {
            return false;
        }
        if (commonEquals.size() == 0) {
            return true;
        }
        Segment segment = commonEquals.head;
        j.c(segment);
        Segment segment2 = buffer.head;
        j.c(segment2);
        int i7 = segment.pos;
        int i8 = segment2.pos;
        long j7 = 0;
        while (j7 < commonEquals.size()) {
            long jMin = Math.min(segment.limit - i7, segment2.limit - i8);
            long j8 = 0;
            while (j8 < jMin) {
                int i9 = i7 + 1;
                int i10 = i8 + 1;
                if (segment.data[i7] != segment2.data[i8]) {
                    return false;
                }
                j8++;
                i7 = i9;
                i8 = i10;
            }
            if (i7 == segment.limit) {
                segment = segment.next;
                j.c(segment);
                i7 = segment.pos;
            }
            if (i8 == segment2.limit) {
                segment2 = segment2.next;
                j.c(segment2);
                i8 = segment2.pos;
            }
            j7 += jMin;
        }
        return true;
    }

    public static final byte commonGet(Buffer commonGet, long j7) {
        j.e(commonGet, "$this$commonGet");
        Util.checkOffsetAndCount(commonGet.size(), j7, 1L);
        Segment segment = commonGet.head;
        if (segment == null) {
            j.c(null);
            throw null;
        }
        if (commonGet.size() - j7 < j7) {
            long size = commonGet.size();
            while (size > j7) {
                segment = segment.prev;
                j.c(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            j.c(segment);
            return segment.data[(int) ((((long) segment.pos) + j7) - size)];
        }
        long j8 = 0;
        while (true) {
            long j9 = ((long) (segment.limit - segment.pos)) + j8;
            if (j9 > j7) {
                j.c(segment);
                return segment.data[(int) ((((long) segment.pos) + j7) - j8)];
            }
            segment = segment.next;
            j.c(segment);
            j8 = j9;
        }
    }

    public static final int commonHashCode(Buffer commonHashCode) {
        j.e(commonHashCode, "$this$commonHashCode");
        Segment segment = commonHashCode.head;
        if (segment == null) {
            return 0;
        }
        int i7 = 1;
        do {
            int i8 = segment.limit;
            for (int i9 = segment.pos; i9 < i8; i9++) {
                i7 = (i7 * 31) + segment.data[i9];
            }
            segment = segment.next;
            j.c(segment);
        } while (segment != commonHashCode.head);
        return i7;
    }

    public static final long commonIndexOf(Buffer commonIndexOf, byte b8, long j7, long j8) {
        Segment segment;
        int i7;
        j.e(commonIndexOf, "$this$commonIndexOf");
        long size = 0;
        if (!(0 <= j7 && j8 >= j7)) {
            throw new IllegalArgumentException(("size=" + commonIndexOf.size() + " fromIndex=" + j7 + " toIndex=" + j8).toString());
        }
        if (j8 > commonIndexOf.size()) {
            j8 = commonIndexOf.size();
        }
        if (j7 == j8 || (segment = commonIndexOf.head) == null) {
            return -1L;
        }
        if (commonIndexOf.size() - j7 < j7) {
            size = commonIndexOf.size();
            while (size > j7) {
                segment = segment.prev;
                j.c(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            while (size < j8) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j8) - size);
                i7 = (int) ((((long) segment.pos) + j7) - size);
                while (i7 < iMin) {
                    if (bArr[i7] != b8) {
                        i7++;
                    }
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                j.c(segment);
                j7 = size;
            }
            return -1L;
        }
        while (true) {
            long j9 = ((long) (segment.limit - segment.pos)) + size;
            if (j9 > j7) {
                break;
            }
            segment = segment.next;
            j.c(segment);
            size = j9;
        }
        while (size < j8) {
            byte[] bArr2 = segment.data;
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j8) - size);
            i7 = (int) ((((long) segment.pos) + j7) - size);
            while (i7 < iMin2) {
                if (bArr2[i7] != b8) {
                    i7++;
                }
            }
            size += (long) (segment.limit - segment.pos);
            segment = segment.next;
            j.c(segment);
            j7 = size;
        }
        return -1L;
        return ((long) (i7 - segment.pos)) + size;
    }

    public static final long commonIndexOfElement(Buffer commonIndexOfElement, ByteString targetBytes, long j7) {
        int i7;
        int i8;
        j.e(commonIndexOfElement, "$this$commonIndexOfElement");
        j.e(targetBytes, "targetBytes");
        long size = 0;
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j7).toString());
        }
        Segment segment = commonIndexOfElement.head;
        if (segment == null) {
            return -1L;
        }
        if (commonIndexOfElement.size() - j7 < j7) {
            size = commonIndexOfElement.size();
            while (size > j7) {
                segment = segment.prev;
                j.c(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            if (targetBytes.size() == 2) {
                byte b8 = targetBytes.getByte(0);
                byte b9 = targetBytes.getByte(1);
                while (size < commonIndexOfElement.size()) {
                    byte[] bArr = segment.data;
                    i7 = (int) ((((long) segment.pos) + j7) - size);
                    int i9 = segment.limit;
                    while (i7 < i9) {
                        byte b10 = bArr[i7];
                        if (b10 == b8 || b10 == b9) {
                            i8 = segment.pos;
                        } else {
                            i7++;
                        }
                    }
                    size += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    j.c(segment);
                    j7 = size;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < commonIndexOfElement.size()) {
                    byte[] bArr2 = segment.data;
                    i7 = (int) ((((long) segment.pos) + j7) - size);
                    int i10 = segment.limit;
                    while (i7 < i10) {
                        byte b11 = bArr2[i7];
                        for (byte b12 : bArrInternalArray$okio) {
                            if (b11 == b12) {
                                i8 = segment.pos;
                            }
                        }
                        i7++;
                    }
                    size += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    j.c(segment);
                    j7 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j8 = ((long) (segment.limit - segment.pos)) + size;
            if (j8 > j7) {
                break;
            }
            segment = segment.next;
            j.c(segment);
            size = j8;
        }
        if (targetBytes.size() == 2) {
            byte b13 = targetBytes.getByte(0);
            byte b14 = targetBytes.getByte(1);
            while (size < commonIndexOfElement.size()) {
                byte[] bArr3 = segment.data;
                i7 = (int) ((((long) segment.pos) + j7) - size);
                int i11 = segment.limit;
                while (i7 < i11) {
                    byte b15 = bArr3[i7];
                    if (b15 == b13 || b15 == b14) {
                        i8 = segment.pos;
                    } else {
                        i7++;
                    }
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                j.c(segment);
                j7 = size;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < commonIndexOfElement.size()) {
                byte[] bArr4 = segment.data;
                i7 = (int) ((((long) segment.pos) + j7) - size);
                int i12 = segment.limit;
                while (i7 < i12) {
                    byte b16 = bArr4[i7];
                    for (byte b17 : bArrInternalArray$okio2) {
                        if (b16 == b17) {
                            i8 = segment.pos;
                        }
                    }
                    i7++;
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                j.c(segment);
                j7 = size;
            }
        }
        return -1L;
        return ((long) (i7 - i8)) + size;
    }

    public static final boolean commonRangeEquals(Buffer commonRangeEquals, long j7, ByteString bytes, int i7, int i8) {
        j.e(commonRangeEquals, "$this$commonRangeEquals");
        j.e(bytes, "bytes");
        if (j7 < 0 || i7 < 0 || i8 < 0 || commonRangeEquals.size() - j7 < i8 || bytes.size() - i7 < i8) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (commonRangeEquals.getByte(((long) i9) + j7) != bytes.getByte(i7 + i9)) {
                return false;
            }
        }
        return true;
    }

    public static final int commonRead(Buffer commonRead, byte[] sink) {
        j.e(commonRead, "$this$commonRead");
        j.e(sink, "sink");
        return commonRead.read(sink, 0, sink.length);
    }

    public static final long commonReadAll(Buffer commonReadAll, Sink sink) throws IOException {
        j.e(commonReadAll, "$this$commonReadAll");
        j.e(sink, "sink");
        long size = commonReadAll.size();
        if (size > 0) {
            sink.write(commonReadAll, size);
        }
        return size;
    }

    public static final byte commonReadByte(Buffer commonReadByte) throws EOFException {
        j.e(commonReadByte, "$this$commonReadByte");
        if (commonReadByte.size() == 0) {
            throw new EOFException();
        }
        Segment segment = commonReadByte.head;
        j.c(segment);
        int i7 = segment.pos;
        int i8 = segment.limit;
        int i9 = i7 + 1;
        byte b8 = segment.data[i7];
        commonReadByte.setSize$okio(commonReadByte.size() - 1);
        if (i9 == i8) {
            commonReadByte.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i9;
        }
        return b8;
    }

    public static final byte[] commonReadByteArray(Buffer commonReadByteArray) {
        j.e(commonReadByteArray, "$this$commonReadByteArray");
        return commonReadByteArray.readByteArray(commonReadByteArray.size());
    }

    public static final ByteString commonReadByteString(Buffer commonReadByteString) {
        j.e(commonReadByteString, "$this$commonReadByteString");
        return commonReadByteString.readByteString(commonReadByteString.size());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8 A[EDGE_INSN: B:48:0x00b8->B:38:0x00b8 BREAK  A[LOOP:0: B:5:0x0016->B:50:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long commonReadDecimalLong(okio.Buffer r15) throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.BufferKt.commonReadDecimalLong(okio.Buffer):long");
    }

    public static final void commonReadFully(Buffer commonReadFully, byte[] sink) throws EOFException {
        j.e(commonReadFully, "$this$commonReadFully");
        j.e(sink, "sink");
        int i7 = 0;
        while (i7 < sink.length) {
            int i8 = commonReadFully.read(sink, i7, sink.length - i7);
            if (i8 == -1) {
                throw new EOFException();
            }
            i7 += i8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3 A[EDGE_INSN: B:43:0x00b3->B:37:0x00b3 BREAK  A[LOOP:0: B:5:0x0012->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long commonReadHexadecimalUnsignedLong(okio.Buffer r14) throws java.io.EOFException {
        /*
            java.lang.String r0 = "$this$commonReadHexadecimalUnsignedLong"
            kotlin.jvm.internal.j.e(r14, r0)
            long r0 = r14.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lbd
            r0 = 0
            r1 = r0
            r4 = r2
        L12:
            okio.Segment r6 = r14.head
            kotlin.jvm.internal.j.c(r6)
            byte[] r7 = r6.data
            int r8 = r6.pos
            int r9 = r6.limit
        L1d:
            if (r8 >= r9) goto L9f
            r10 = r7[r8]
            r11 = 48
            byte r11 = (byte) r11
            if (r10 < r11) goto L2e
            r12 = 57
            byte r12 = (byte) r12
            if (r10 > r12) goto L2e
            int r11 = r10 - r11
            goto L48
        L2e:
            r11 = 97
            byte r11 = (byte) r11
            if (r10 < r11) goto L3d
            r12 = 102(0x66, float:1.43E-43)
            byte r12 = (byte) r12
            if (r10 > r12) goto L3d
        L38:
            int r11 = r10 - r11
            int r11 = r11 + 10
            goto L48
        L3d:
            r11 = 65
            byte r11 = (byte) r11
            if (r10 < r11) goto L80
            r12 = 70
            byte r12 = (byte) r12
            if (r10 > r12) goto L80
            goto L38
        L48:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L58
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L1d
        L58:
            okio.Buffer r14 = new okio.Buffer
            r14.<init>()
            okio.Buffer r14 = r14.writeHexadecimalUnsignedLong(r4)
            okio.Buffer r14 = r14.writeByte(r10)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Number too large: "
            r1.append(r2)
            java.lang.String r14 = r14.readUtf8()
            r1.append(r14)
            java.lang.String r14 = r1.toString()
            r0.<init>(r14)
            throw r0
        L80:
            if (r0 == 0) goto L84
            r1 = 1
            goto L9f
        L84:
            java.lang.NumberFormatException r14 = new java.lang.NumberFormatException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            r0.append(r1)
            java.lang.String r1 = okio.Util.toHexString(r10)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L9f:
            if (r8 != r9) goto Lab
            okio.Segment r7 = r6.pop()
            r14.head = r7
            okio.SegmentPool.recycle(r6)
            goto Lad
        Lab:
            r6.pos = r8
        Lad:
            if (r1 != 0) goto Lb3
            okio.Segment r6 = r14.head
            if (r6 != 0) goto L12
        Lb3:
            long r1 = r14.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.setSize$okio(r1)
            return r4
        Lbd:
            java.io.EOFException r14 = new java.io.EOFException
            r14.<init>()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.BufferKt.commonReadHexadecimalUnsignedLong(okio.Buffer):long");
    }

    public static final int commonReadInt(Buffer commonReadInt) throws EOFException {
        j.e(commonReadInt, "$this$commonReadInt");
        if (commonReadInt.size() < 4) {
            throw new EOFException();
        }
        Segment segment = commonReadInt.head;
        j.c(segment);
        int i7 = segment.pos;
        int i8 = segment.limit;
        if (i8 - i7 < 4) {
            return (commonReadInt.readByte() & 255) | ((commonReadInt.readByte() & 255) << 24) | ((commonReadInt.readByte() & 255) << 16) | ((commonReadInt.readByte() & 255) << 8);
        }
        byte[] bArr = segment.data;
        int i9 = i7 + 3;
        int i10 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 2] & 255) << 8);
        int i11 = i7 + 4;
        int i12 = (bArr[i9] & 255) | i10;
        commonReadInt.setSize$okio(commonReadInt.size() - 4);
        if (i11 == i8) {
            commonReadInt.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i11;
        }
        return i12;
    }

    public static final long commonReadLong(Buffer commonReadLong) throws EOFException {
        j.e(commonReadLong, "$this$commonReadLong");
        if (commonReadLong.size() < 8) {
            throw new EOFException();
        }
        Segment segment = commonReadLong.head;
        j.c(segment);
        int i7 = segment.pos;
        int i8 = segment.limit;
        if (i8 - i7 < 8) {
            return ((((long) commonReadLong.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) commonReadLong.readInt()));
        }
        byte[] bArr = segment.data;
        int i9 = i7 + 7;
        long j7 = ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
        int i10 = i7 + 8;
        long j8 = j7 | (((long) bArr[i9]) & 255);
        commonReadLong.setSize$okio(commonReadLong.size() - 8);
        if (i10 == i8) {
            commonReadLong.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i10;
        }
        return j8;
    }

    public static final short commonReadShort(Buffer commonReadShort) throws EOFException {
        j.e(commonReadShort, "$this$commonReadShort");
        if (commonReadShort.size() < 2) {
            throw new EOFException();
        }
        Segment segment = commonReadShort.head;
        j.c(segment);
        int i7 = segment.pos;
        int i8 = segment.limit;
        if (i8 - i7 < 2) {
            return (short) ((commonReadShort.readByte() & 255) | ((commonReadShort.readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i9 = i7 + 1;
        int i10 = (bArr[i7] & 255) << 8;
        int i11 = i7 + 2;
        int i12 = (bArr[i9] & 255) | i10;
        commonReadShort.setSize$okio(commonReadShort.size() - 2);
        if (i11 == i8) {
            commonReadShort.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i11;
        }
        return (short) i12;
    }

    public static final String commonReadUtf8(Buffer commonReadUtf8, long j7) throws EOFException {
        j.e(commonReadUtf8, "$this$commonReadUtf8");
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (commonReadUtf8.size() < j7) {
            throw new EOFException();
        }
        if (j7 == 0) {
            return "";
        }
        Segment segment = commonReadUtf8.head;
        j.c(segment);
        int i7 = segment.pos;
        if (((long) i7) + j7 > segment.limit) {
            return _Utf8Kt.commonToUtf8String$default(commonReadUtf8.readByteArray(j7), 0, 0, 3, null);
        }
        int i8 = (int) j7;
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i7, i7 + i8);
        segment.pos += i8;
        commonReadUtf8.setSize$okio(commonReadUtf8.size() - j7);
        if (segment.pos == segment.limit) {
            commonReadUtf8.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return strCommonToUtf8String;
    }

    public static final int commonReadUtf8CodePoint(Buffer commonReadUtf8CodePoint) throws EOFException {
        int i7;
        int i8;
        int i9;
        j.e(commonReadUtf8CodePoint, "$this$commonReadUtf8CodePoint");
        if (commonReadUtf8CodePoint.size() == 0) {
            throw new EOFException();
        }
        byte b8 = commonReadUtf8CodePoint.getByte(0L);
        if ((b8 & 128) == 0) {
            i7 = b8 & 127;
            i9 = 0;
            i8 = 1;
        } else if ((b8 & 224) == 192) {
            i7 = b8 & 31;
            i8 = 2;
            i9 = 128;
        } else if ((b8 & 240) == 224) {
            i7 = b8 & 15;
            i8 = 3;
            i9 = 2048;
        } else {
            if ((b8 & 248) != 240) {
                commonReadUtf8CodePoint.skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i7 = b8 & 7;
            i8 = 4;
            i9 = 65536;
        }
        long j7 = i8;
        if (commonReadUtf8CodePoint.size() < j7) {
            throw new EOFException("size < " + i8 + ": " + commonReadUtf8CodePoint.size() + " (to read code point prefixed 0x" + Util.toHexString(b8) + ')');
        }
        for (int i10 = 1; i10 < i8; i10++) {
            long j8 = i10;
            byte b9 = commonReadUtf8CodePoint.getByte(j8);
            if ((b9 & 192) != 128) {
                commonReadUtf8CodePoint.skip(j8);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i7 = (i7 << 6) | (b9 & Utf8.REPLACEMENT_BYTE);
        }
        commonReadUtf8CodePoint.skip(j7);
        return i7 > 1114111 ? Utf8.REPLACEMENT_CODE_POINT : ((55296 <= i7 && 57343 >= i7) || i7 < i9) ? Utf8.REPLACEMENT_CODE_POINT : i7;
    }

    public static final String commonReadUtf8Line(Buffer commonReadUtf8Line) {
        j.e(commonReadUtf8Line, "$this$commonReadUtf8Line");
        long jIndexOf = commonReadUtf8Line.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(commonReadUtf8Line, jIndexOf);
        }
        if (commonReadUtf8Line.size() != 0) {
            return commonReadUtf8Line.readUtf8(commonReadUtf8Line.size());
        }
        return null;
    }

    public static final String commonReadUtf8LineStrict(Buffer commonReadUtf8LineStrict, long j7) throws EOFException {
        j.e(commonReadUtf8LineStrict, "$this$commonReadUtf8LineStrict");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j7).toString());
        }
        long j8 = j7 != Long.MAX_VALUE ? j7 + 1 : Long.MAX_VALUE;
        byte b8 = (byte) 10;
        long jIndexOf = commonReadUtf8LineStrict.indexOf(b8, 0L, j8);
        if (jIndexOf != -1) {
            return readUtf8Line(commonReadUtf8LineStrict, jIndexOf);
        }
        if (j8 < commonReadUtf8LineStrict.size() && commonReadUtf8LineStrict.getByte(j8 - 1) == ((byte) 13) && commonReadUtf8LineStrict.getByte(j8) == b8) {
            return readUtf8Line(commonReadUtf8LineStrict, j8);
        }
        Buffer buffer = new Buffer();
        commonReadUtf8LineStrict.copyTo(buffer, 0L, Math.min(32, commonReadUtf8LineStrict.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(commonReadUtf8LineStrict.size(), j7) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    public static final int commonSelect(Buffer commonSelect, Options options) throws EOFException {
        j.e(commonSelect, "$this$commonSelect");
        j.e(options, "options");
        int iSelectPrefix$default = selectPrefix$default(commonSelect, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        commonSelect.skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public static final void commonSkip(Buffer commonSkip, long j7) throws EOFException {
        j.e(commonSkip, "$this$commonSkip");
        while (j7 > 0) {
            Segment segment = commonSkip.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j7, segment.limit - segment.pos);
            long j8 = iMin;
            commonSkip.setSize$okio(commonSkip.size() - j8);
            j7 -= j8;
            int i7 = segment.pos + iMin;
            segment.pos = i7;
            if (i7 == segment.limit) {
                commonSkip.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public static final ByteString commonSnapshot(Buffer commonSnapshot) {
        j.e(commonSnapshot, "$this$commonSnapshot");
        if (commonSnapshot.size() <= ((long) Integer.MAX_VALUE)) {
            return commonSnapshot.snapshot((int) commonSnapshot.size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + commonSnapshot.size()).toString());
    }

    public static final Segment commonWritableSegment(Buffer commonWritableSegment, int i7) {
        j.e(commonWritableSegment, "$this$commonWritableSegment");
        if (!(i7 >= 1 && i7 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        Segment segment = commonWritableSegment.head;
        if (segment != null) {
            j.c(segment);
            Segment segment2 = segment.prev;
            j.c(segment2);
            return (segment2.limit + i7 > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        commonWritableSegment.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    public static final Buffer commonWrite(Buffer commonWrite, ByteString byteString, int i7, int i8) {
        j.e(commonWrite, "$this$commonWrite");
        j.e(byteString, "byteString");
        byteString.write$okio(commonWrite, i7, i8);
        return commonWrite;
    }

    public static /* synthetic */ Buffer commonWrite$default(Buffer commonWrite, ByteString byteString, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            i8 = byteString.size();
        }
        j.e(commonWrite, "$this$commonWrite");
        j.e(byteString, "byteString");
        byteString.write$okio(commonWrite, i7, i8);
        return commonWrite;
    }

    public static final long commonWriteAll(Buffer commonWriteAll, Source source) throws IOException {
        j.e(commonWriteAll, "$this$commonWriteAll");
        j.e(source, "source");
        long j7 = 0;
        while (true) {
            long j8 = source.read(commonWriteAll, 8192);
            if (j8 == -1) {
                return j7;
            }
            j7 += j8;
        }
    }

    public static final Buffer commonWriteByte(Buffer commonWriteByte, int i7) {
        j.e(commonWriteByte, "$this$commonWriteByte");
        Segment segmentWritableSegment$okio = commonWriteByte.writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i8 + 1;
        bArr[i8] = (byte) i7;
        commonWriteByte.setSize$okio(commonWriteByte.size() + 1);
        return commonWriteByte;
    }

    public static final Buffer commonWriteDecimalLong(Buffer commonWriteDecimalLong, long j7) {
        boolean z7;
        j.e(commonWriteDecimalLong, "$this$commonWriteDecimalLong");
        if (j7 == 0) {
            return commonWriteDecimalLong.writeByte(48);
        }
        int i7 = 1;
        if (j7 < 0) {
            j7 = -j7;
            if (j7 < 0) {
                return commonWriteDecimalLong.writeUtf8("-9223372036854775808");
            }
            z7 = true;
        } else {
            z7 = false;
        }
        if (j7 >= 100000000) {
            i7 = j7 < 1000000000000L ? j7 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j7 < 1000000000 ? 9 : 10 : j7 < 100000000000L ? 11 : 12 : j7 < 1000000000000000L ? j7 < 10000000000000L ? 13 : j7 < 100000000000000L ? 14 : 15 : j7 < 100000000000000000L ? j7 < 10000000000000000L ? 16 : 17 : j7 < 1000000000000000000L ? 18 : 19;
        } else if (j7 >= 10000) {
            i7 = j7 < 1000000 ? j7 < 100000 ? 5 : 6 : j7 < 10000000 ? 7 : 8;
        } else if (j7 >= 100) {
            i7 = j7 < 1000 ? 3 : 4;
        } else if (j7 >= 10) {
            i7 = 2;
        }
        if (z7) {
            i7++;
        }
        Segment segmentWritableSegment$okio = commonWriteDecimalLong.writableSegment$okio(i7);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit + i7;
        while (j7 != 0) {
            long j8 = 10;
            i8--;
            bArr[i8] = getHEX_DIGIT_BYTES()[(int) (j7 % j8)];
            j7 /= j8;
        }
        if (z7) {
            bArr[i8 - 1] = (byte) 45;
        }
        segmentWritableSegment$okio.limit += i7;
        commonWriteDecimalLong.setSize$okio(commonWriteDecimalLong.size() + ((long) i7));
        return commonWriteDecimalLong;
    }

    public static final Buffer commonWriteHexadecimalUnsignedLong(Buffer commonWriteHexadecimalUnsignedLong, long j7) {
        j.e(commonWriteHexadecimalUnsignedLong, "$this$commonWriteHexadecimalUnsignedLong");
        if (j7 == 0) {
            return commonWriteHexadecimalUnsignedLong.writeByte(48);
        }
        long j8 = (j7 >>> 1) | j7;
        long j9 = j8 | (j8 >>> 2);
        long j10 = j9 | (j9 >>> 4);
        long j11 = j10 | (j10 >>> 8);
        long j12 = j11 | (j11 >>> 16);
        long j13 = j12 | (j12 >>> 32);
        long j14 = j13 - ((j13 >>> 1) & 6148914691236517205L);
        long j15 = ((j14 >>> 2) & 3689348814741910323L) + (j14 & 3689348814741910323L);
        long j16 = ((j15 >>> 4) + j15) & 1085102592571150095L;
        long j17 = j16 + (j16 >>> 8);
        long j18 = j17 + (j17 >>> 16);
        int i7 = (int) ((((j18 & 63) + ((j18 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment segmentWritableSegment$okio = commonWriteHexadecimalUnsignedLong.writableSegment$okio(i7);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit;
        for (int i9 = (i8 + i7) - 1; i9 >= i8; i9--) {
            bArr[i9] = getHEX_DIGIT_BYTES()[(int) (15 & j7)];
            j7 >>>= 4;
        }
        segmentWritableSegment$okio.limit += i7;
        commonWriteHexadecimalUnsignedLong.setSize$okio(commonWriteHexadecimalUnsignedLong.size() + ((long) i7));
        return commonWriteHexadecimalUnsignedLong;
    }

    public static final Buffer commonWriteInt(Buffer commonWriteInt, int i7) {
        j.e(commonWriteInt, "$this$commonWriteInt");
        Segment segmentWritableSegment$okio = commonWriteInt.writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit;
        bArr[i8] = (byte) ((i7 >>> 24) & 255);
        bArr[i8 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i8 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 3] = (byte) (i7 & 255);
        segmentWritableSegment$okio.limit = i8 + 4;
        commonWriteInt.setSize$okio(commonWriteInt.size() + 4);
        return commonWriteInt;
    }

    public static final Buffer commonWriteLong(Buffer commonWriteLong, long j7) {
        j.e(commonWriteLong, "$this$commonWriteLong");
        Segment segmentWritableSegment$okio = commonWriteLong.writableSegment$okio(8);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i7 = segmentWritableSegment$okio.limit;
        bArr[i7] = (byte) ((j7 >>> 56) & 255);
        bArr[i7 + 1] = (byte) ((j7 >>> 48) & 255);
        bArr[i7 + 2] = (byte) ((j7 >>> 40) & 255);
        bArr[i7 + 3] = (byte) ((j7 >>> 32) & 255);
        bArr[i7 + 4] = (byte) ((j7 >>> 24) & 255);
        bArr[i7 + 5] = (byte) ((j7 >>> 16) & 255);
        bArr[i7 + 6] = (byte) ((j7 >>> 8) & 255);
        bArr[i7 + 7] = (byte) (j7 & 255);
        segmentWritableSegment$okio.limit = i7 + 8;
        commonWriteLong.setSize$okio(commonWriteLong.size() + 8);
        return commonWriteLong;
    }

    public static final Buffer commonWriteShort(Buffer commonWriteShort, int i7) {
        j.e(commonWriteShort, "$this$commonWriteShort");
        Segment segmentWritableSegment$okio = commonWriteShort.writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit;
        bArr[i8] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 1] = (byte) (i7 & 255);
        segmentWritableSegment$okio.limit = i8 + 2;
        commonWriteShort.setSize$okio(commonWriteShort.size() + 2);
        return commonWriteShort;
    }

    public static final Buffer commonWriteUtf8(Buffer commonWriteUtf8, String string, int i7, int i8) {
        j.e(commonWriteUtf8, "$this$commonWriteUtf8");
        j.e(string, "string");
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i7).toString());
        }
        if (!(i8 >= i7)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i8 + " < " + i7).toString());
        }
        if (!(i8 <= string.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i8 + " > " + string.length()).toString());
        }
        while (i7 < i8) {
            char cCharAt = string.charAt(i7);
            if (cCharAt < 128) {
                Segment segmentWritableSegment$okio = commonWriteUtf8.writableSegment$okio(1);
                byte[] bArr = segmentWritableSegment$okio.data;
                int i9 = segmentWritableSegment$okio.limit - i7;
                int iMin = Math.min(i8, 8192 - i9);
                int i10 = i7 + 1;
                bArr[i7 + i9] = (byte) cCharAt;
                while (i10 < iMin) {
                    char cCharAt2 = string.charAt(i10);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i10 + i9] = (byte) cCharAt2;
                    i10++;
                }
                int i11 = segmentWritableSegment$okio.limit;
                int i12 = (i9 + i10) - i11;
                segmentWritableSegment$okio.limit = i11 + i12;
                commonWriteUtf8.setSize$okio(commonWriteUtf8.size() + ((long) i12));
                i7 = i10;
            } else {
                if (cCharAt < 2048) {
                    Segment segmentWritableSegment$okio2 = commonWriteUtf8.writableSegment$okio(2);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i13 = segmentWritableSegment$okio2.limit;
                    bArr2[i13] = (byte) ((cCharAt >> 6) | 192);
                    bArr2[i13 + 1] = (byte) ((cCharAt & '?') | 128);
                    segmentWritableSegment$okio2.limit = i13 + 2;
                    commonWriteUtf8.setSize$okio(commonWriteUtf8.size() + 2);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    Segment segmentWritableSegment$okio3 = commonWriteUtf8.writableSegment$okio(3);
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    int i14 = segmentWritableSegment$okio3.limit;
                    bArr3[i14] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i14 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i14 + 2] = (byte) ((cCharAt & '?') | 128);
                    segmentWritableSegment$okio3.limit = i14 + 3;
                    commonWriteUtf8.setSize$okio(commonWriteUtf8.size() + 3);
                } else {
                    int i15 = i7 + 1;
                    char cCharAt3 = i15 < i8 ? string.charAt(i15) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        commonWriteUtf8.writeByte(63);
                        i7 = i15;
                    } else {
                        int i16 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        Segment segmentWritableSegment$okio4 = commonWriteUtf8.writableSegment$okio(4);
                        byte[] bArr4 = segmentWritableSegment$okio4.data;
                        int i17 = segmentWritableSegment$okio4.limit;
                        bArr4[i17] = (byte) ((i16 >> 18) | 240);
                        bArr4[i17 + 1] = (byte) (((i16 >> 12) & 63) | 128);
                        bArr4[i17 + 2] = (byte) (((i16 >> 6) & 63) | 128);
                        bArr4[i17 + 3] = (byte) ((i16 & 63) | 128);
                        segmentWritableSegment$okio4.limit = i17 + 4;
                        commonWriteUtf8.setSize$okio(commonWriteUtf8.size() + 4);
                        i7 += 2;
                    }
                }
                i7++;
            }
        }
        return commonWriteUtf8;
    }

    public static final Buffer commonWriteUtf8CodePoint(Buffer commonWriteUtf8CodePoint, int i7) {
        j.e(commonWriteUtf8CodePoint, "$this$commonWriteUtf8CodePoint");
        if (i7 < 128) {
            commonWriteUtf8CodePoint.writeByte(i7);
        } else if (i7 < 2048) {
            Segment segmentWritableSegment$okio = commonWriteUtf8CodePoint.writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i8 = segmentWritableSegment$okio.limit;
            bArr[i8] = (byte) ((i7 >> 6) | 192);
            bArr[i8 + 1] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio.limit = i8 + 2;
            commonWriteUtf8CodePoint.setSize$okio(commonWriteUtf8CodePoint.size() + 2);
        } else if (55296 <= i7 && 57343 >= i7) {
            commonWriteUtf8CodePoint.writeByte(63);
        } else if (i7 < 65536) {
            Segment segmentWritableSegment$okio2 = commonWriteUtf8CodePoint.writableSegment$okio(3);
            byte[] bArr2 = segmentWritableSegment$okio2.data;
            int i9 = segmentWritableSegment$okio2.limit;
            bArr2[i9] = (byte) ((i7 >> 12) | 224);
            bArr2[i9 + 1] = (byte) (((i7 >> 6) & 63) | 128);
            bArr2[i9 + 2] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio2.limit = i9 + 3;
            commonWriteUtf8CodePoint.setSize$okio(commonWriteUtf8CodePoint.size() + 3);
        } else {
            if (i7 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + Util.toHexString(i7));
            }
            Segment segmentWritableSegment$okio3 = commonWriteUtf8CodePoint.writableSegment$okio(4);
            byte[] bArr3 = segmentWritableSegment$okio3.data;
            int i10 = segmentWritableSegment$okio3.limit;
            bArr3[i10] = (byte) ((i7 >> 18) | 240);
            bArr3[i10 + 1] = (byte) (((i7 >> 12) & 63) | 128);
            bArr3[i10 + 2] = (byte) (((i7 >> 6) & 63) | 128);
            bArr3[i10 + 3] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio3.limit = i10 + 4;
            commonWriteUtf8CodePoint.setSize$okio(commonWriteUtf8CodePoint.size() + 4);
        }
        return commonWriteUtf8CodePoint;
    }

    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static final boolean rangeEquals(Segment segment, int i7, byte[] bytes, int i8, int i9) {
        j.e(segment, "segment");
        j.e(bytes, "bytes");
        int i10 = segment.limit;
        byte[] bArr = segment.data;
        while (i8 < i9) {
            if (i7 == i10) {
                segment = segment.next;
                j.c(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i7 = segment.pos;
                i10 = segment.limit;
            }
            if (bArr[i7] != bytes[i8]) {
                return false;
            }
            i7++;
            i8++;
        }
        return true;
    }

    public static final String readUtf8Line(Buffer readUtf8Line, long j7) throws EOFException {
        j.e(readUtf8Line, "$this$readUtf8Line");
        if (j7 > 0) {
            long j8 = j7 - 1;
            if (readUtf8Line.getByte(j8) == ((byte) 13)) {
                String utf8 = readUtf8Line.readUtf8(j8);
                readUtf8Line.skip(2L);
                return utf8;
            }
        }
        String utf82 = readUtf8Line.readUtf8(j7);
        readUtf8Line.skip(1L);
        return utf82;
    }

    public static final <T> T seek(Buffer seek, long j7, o lambda) {
        j.e(seek, "$this$seek");
        j.e(lambda, "lambda");
        Segment segment = seek.head;
        if (segment == null) {
            return (T) lambda.a(null, -1L);
        }
        if (seek.size() - j7 < j7) {
            long size = seek.size();
            while (size > j7) {
                segment = segment.prev;
                j.c(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            return (T) lambda.a(segment, Long.valueOf(size));
        }
        long j8 = 0;
        while (true) {
            long j9 = ((long) (segment.limit - segment.pos)) + j8;
            if (j9 > j7) {
                return (T) lambda.a(segment, Long.valueOf(j8));
            }
            segment = segment.next;
            j.c(segment);
            j8 = j9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r19 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int selectPrefix(okio.Buffer r17, okio.Options r18, boolean r19) {
        /*
            r0 = r17
            java.lang.String r1 = "$this$selectPrefix"
            kotlin.jvm.internal.j.e(r0, r1)
            java.lang.String r1 = "options"
            r2 = r18
            kotlin.jvm.internal.j.e(r2, r1)
            okio.Segment r0 = r0.head
            r1 = -2
            r3 = -1
            if (r0 == 0) goto La9
            byte[] r4 = r0.data
            int r5 = r0.pos
            int r6 = r0.limit
            int[] r2 = r18.getTrie$okio()
            r7 = 0
            r9 = r0
            r10 = r3
            r8 = r7
        L22:
            int r11 = r8 + 1
            r12 = r2[r8]
            int r8 = r8 + 2
            r11 = r2[r11]
            if (r11 == r3) goto L2d
            r10 = r11
        L2d:
            if (r9 != 0) goto L30
            goto L5d
        L30:
            r11 = 0
            if (r12 >= 0) goto L7a
            int r12 = r12 * (-1)
            int r13 = r8 + r12
        L37:
            int r12 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r14 = r8 + 1
            r8 = r2[r8]
            if (r5 == r8) goto L44
            return r10
        L44:
            if (r14 != r13) goto L48
            r5 = 1
            goto L49
        L48:
            r5 = r7
        L49:
            if (r12 != r6) goto L6a
            kotlin.jvm.internal.j.c(r9)
            okio.Segment r4 = r9.next
            kotlin.jvm.internal.j.c(r4)
            int r6 = r4.pos
            byte[] r8 = r4.data
            int r9 = r4.limit
            if (r4 != r0) goto L64
            if (r5 != 0) goto L61
        L5d:
            if (r19 == 0) goto L60
            return r1
        L60:
            return r10
        L61:
            r4 = r8
            r8 = r11
            goto L6d
        L64:
            r16 = r8
            r8 = r4
            r4 = r16
            goto L6d
        L6a:
            r8 = r9
            r9 = r6
            r6 = r12
        L6d:
            if (r5 == 0) goto L75
            r5 = r2[r14]
            r13 = r6
            r6 = r9
            r9 = r8
            goto L9f
        L75:
            r5 = r6
            r6 = r9
            r9 = r8
            r8 = r14
            goto L37
        L7a:
            int r13 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r14 = r8 + r12
        L82:
            if (r8 != r14) goto L85
            return r10
        L85:
            r15 = r2[r8]
            if (r5 != r15) goto La6
            int r8 = r8 + r12
            r5 = r2[r8]
            if (r13 != r6) goto L9f
            okio.Segment r9 = r9.next
            kotlin.jvm.internal.j.c(r9)
            int r4 = r9.pos
            byte[] r6 = r9.data
            int r8 = r9.limit
            r13 = r4
            r4 = r6
            r6 = r8
            if (r9 != r0) goto L9f
            r9 = r11
        L9f:
            if (r5 < 0) goto La2
            return r5
        La2:
            int r8 = -r5
            r5 = r13
            goto L22
        La6:
            int r8 = r8 + 1
            goto L82
        La9:
            if (r19 == 0) goto Lac
            goto Lad
        Lac:
            r1 = r3
        Lad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.BufferKt.selectPrefix(okio.Buffer, okio.Options, boolean):int");
    }

    public static /* synthetic */ int selectPrefix$default(Buffer buffer, Options options, boolean z7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        return selectPrefix(buffer, options, z7);
    }

    public static final int commonRead(Buffer commonRead, byte[] sink, int i7, int i8) {
        j.e(commonRead, "$this$commonRead");
        j.e(sink, "sink");
        Util.checkOffsetAndCount(sink.length, i7, i8);
        Segment segment = commonRead.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i8, segment.limit - segment.pos);
        byte[] bArr = segment.data;
        int i9 = segment.pos;
        g.c(bArr, sink, i7, i9, i9 + iMin);
        segment.pos += iMin;
        commonRead.setSize$okio(commonRead.size() - ((long) iMin));
        if (segment.pos == segment.limit) {
            commonRead.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public static final byte[] commonReadByteArray(Buffer commonReadByteArray, long j7) throws EOFException {
        j.e(commonReadByteArray, "$this$commonReadByteArray");
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (commonReadByteArray.size() < j7) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j7];
        commonReadByteArray.readFully(bArr);
        return bArr;
    }

    public static final ByteString commonReadByteString(Buffer commonReadByteString, long j7) throws EOFException {
        j.e(commonReadByteString, "$this$commonReadByteString");
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (commonReadByteString.size() < j7) {
            throw new EOFException();
        }
        if (j7 < 4096) {
            return new ByteString(commonReadByteString.readByteArray(j7));
        }
        ByteString byteStringSnapshot = commonReadByteString.snapshot((int) j7);
        commonReadByteString.skip(j7);
        return byteStringSnapshot;
    }

    public static final Buffer commonWrite(Buffer commonWrite, byte[] source) {
        j.e(commonWrite, "$this$commonWrite");
        j.e(source, "source");
        return commonWrite.write(source, 0, source.length);
    }

    public static final Buffer commonWrite(Buffer commonWrite, byte[] source, int i7, int i8) {
        j.e(commonWrite, "$this$commonWrite");
        j.e(source, "source");
        long j7 = i8;
        Util.checkOffsetAndCount(source.length, i7, j7);
        int i9 = i8 + i7;
        while (i7 < i9) {
            Segment segmentWritableSegment$okio = commonWrite.writableSegment$okio(1);
            int iMin = Math.min(i9 - i7, 8192 - segmentWritableSegment$okio.limit);
            int i10 = i7 + iMin;
            g.c(source, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i7, i10);
            segmentWritableSegment$okio.limit += iMin;
            i7 = i10;
        }
        commonWrite.setSize$okio(commonWrite.size() + j7);
        return commonWrite;
    }

    public static final void commonReadFully(Buffer commonReadFully, Buffer sink, long j7) throws EOFException {
        j.e(commonReadFully, "$this$commonReadFully");
        j.e(sink, "sink");
        if (commonReadFully.size() >= j7) {
            sink.write(commonReadFully, j7);
        } else {
            sink.write(commonReadFully, commonReadFully.size());
            throw new EOFException();
        }
    }

    public static final ByteString commonSnapshot(Buffer commonSnapshot, int i7) {
        j.e(commonSnapshot, "$this$commonSnapshot");
        if (i7 == 0) {
            return ByteString.EMPTY;
        }
        Util.checkOffsetAndCount(commonSnapshot.size(), 0L, i7);
        Segment segment = commonSnapshot.head;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            j.c(segment);
            int i11 = segment.limit;
            int i12 = segment.pos;
            if (i11 != i12) {
                i9 += i11 - i12;
                i10++;
                segment = segment.next;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i10][];
        int[] iArr = new int[i10 * 2];
        Segment segment2 = commonSnapshot.head;
        int i13 = 0;
        while (i8 < i7) {
            j.c(segment2);
            bArr[i13] = segment2.data;
            i8 += segment2.limit - segment2.pos;
            iArr[i13] = Math.min(i8, i7);
            iArr[i13 + i10] = segment2.pos;
            segment2.shared = true;
            i13++;
            segment2 = segment2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public static final Buffer commonWrite(Buffer commonWrite, Source source, long j7) throws IOException {
        j.e(commonWrite, "$this$commonWrite");
        j.e(source, "source");
        while (j7 > 0) {
            long j8 = source.read(commonWrite, j7);
            if (j8 == -1) {
                throw new EOFException();
            }
            j7 -= j8;
        }
        return commonWrite;
    }

    public static final long commonRead(Buffer commonRead, Buffer sink, long j7) {
        j.e(commonRead, "$this$commonRead");
        j.e(sink, "sink");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (commonRead.size() == 0) {
            return -1L;
        }
        if (j7 > commonRead.size()) {
            j7 = commonRead.size();
        }
        sink.write(commonRead, j7);
        return j7;
    }

    public static final void commonWrite(Buffer commonWrite, Buffer source, long j7) {
        Segment segment;
        j.e(commonWrite, "$this$commonWrite");
        j.e(source, "source");
        if (source != commonWrite) {
            Util.checkOffsetAndCount(source.size(), 0L, j7);
            while (j7 > 0) {
                Segment segment2 = source.head;
                j.c(segment2);
                int i7 = segment2.limit;
                j.c(source.head);
                if (j7 < i7 - r2.pos) {
                    Segment segment3 = commonWrite.head;
                    if (segment3 != null) {
                        j.c(segment3);
                        segment = segment3.prev;
                    } else {
                        segment = null;
                    }
                    if (segment != null && segment.owner) {
                        if ((((long) segment.limit) + j7) - ((long) (segment.shared ? 0 : segment.pos)) <= 8192) {
                            Segment segment4 = source.head;
                            j.c(segment4);
                            segment4.writeTo(segment, (int) j7);
                            source.setSize$okio(source.size() - j7);
                            commonWrite.setSize$okio(commonWrite.size() + j7);
                            return;
                        }
                    }
                    Segment segment5 = source.head;
                    j.c(segment5);
                    source.head = segment5.split((int) j7);
                }
                Segment segment6 = source.head;
                j.c(segment6);
                long j8 = segment6.limit - segment6.pos;
                source.head = segment6.pop();
                Segment segment7 = commonWrite.head;
                if (segment7 == null) {
                    commonWrite.head = segment6;
                    segment6.prev = segment6;
                    segment6.next = segment6;
                } else {
                    j.c(segment7);
                    Segment segment8 = segment7.prev;
                    j.c(segment8);
                    segment8.push(segment6).compact();
                }
                source.setSize$okio(source.size() - j8);
                commonWrite.setSize$okio(commonWrite.size() + j8);
                j7 -= j8;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    public static final long commonIndexOf(Buffer commonIndexOf, ByteString bytes, long j7) {
        long j8 = j7;
        j.e(commonIndexOf, "$this$commonIndexOf");
        j.e(bytes, "bytes");
        boolean z7 = true;
        if (!(bytes.size() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        long j9 = 0;
        if (j8 >= 0) {
            Segment segment = commonIndexOf.head;
            if (segment == null) {
                return -1L;
            }
            if (commonIndexOf.size() - j8 < j8) {
                long size = commonIndexOf.size();
                while (size > j8) {
                    segment = segment.prev;
                    j.c(segment);
                    size -= (long) (segment.limit - segment.pos);
                }
                byte[] bArrInternalArray$okio = bytes.internalArray$okio();
                byte b8 = bArrInternalArray$okio[0];
                int size2 = bytes.size();
                long size3 = (commonIndexOf.size() - ((long) size2)) + 1;
                while (size < size3) {
                    byte[] bArr = segment.data;
                    int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + size3) - size);
                    for (int i7 = (int) ((((long) segment.pos) + j8) - size); i7 < iMin; i7++) {
                        if (bArr[i7] == b8 && rangeEquals(segment, i7 + 1, bArrInternalArray$okio, 1, size2)) {
                            return ((long) (i7 - segment.pos)) + size;
                        }
                    }
                    size += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    j.c(segment);
                    j8 = size;
                }
                return -1L;
            }
            while (true) {
                long j10 = ((long) (segment.limit - segment.pos)) + j9;
                if (j10 > j8) {
                    break;
                }
                segment = segment.next;
                j.c(segment);
                j9 = j10;
                z7 = z7;
            }
            byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
            byte b9 = bArrInternalArray$okio2[0];
            int size4 = bytes.size();
            long size5 = (commonIndexOf.size() - ((long) size4)) + 1;
            while (j9 < size5) {
                byte[] bArr2 = segment.data;
                long j11 = j9;
                int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + size5) - j9);
                for (int i8 = (int) ((((long) segment.pos) + j8) - j11); i8 < iMin2; i8++) {
                    if (bArr2[i8] == b9 && rangeEquals(segment, i8 + 1, bArrInternalArray$okio2, 1, size4)) {
                        return ((long) (i8 - segment.pos)) + j11;
                    }
                }
                j9 = j11 + ((long) (segment.limit - segment.pos));
                segment = segment.next;
                j.c(segment);
                j8 = j9;
            }
            return -1L;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j8).toString());
    }
}
