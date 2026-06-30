package okio.internal;

import h6.g;
import kotlin.jvm.internal.j;
import okio.Buffer;
import okio.ByteString;
import okio.Segment;
import okio.SegmentedByteString;
import okio.Util;
import q6.p;

/* JADX INFO: loaded from: classes.dex */
public final class SegmentedByteStringKt {
    public static final int binarySearch(int[] binarySearch, int i7, int i8, int i9) {
        j.e(binarySearch, "$this$binarySearch");
        int i10 = i9 - 1;
        while (i8 <= i10) {
            int i11 = (i8 + i10) >>> 1;
            int i12 = binarySearch[i11];
            if (i12 < i7) {
                i8 = i11 + 1;
            } else {
                if (i12 <= i7) {
                    return i11;
                }
                i10 = i11 - 1;
            }
        }
        return (-i8) - 1;
    }

    public static final boolean commonEquals(SegmentedByteString commonEquals, Object obj) {
        j.e(commonEquals, "$this$commonEquals");
        if (obj == commonEquals) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == commonEquals.size() && commonEquals.rangeEquals(0, byteString, 0, commonEquals.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(SegmentedByteString commonGetSize) {
        j.e(commonGetSize, "$this$commonGetSize");
        return commonGetSize.getDirectory$okio()[commonGetSize.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(SegmentedByteString commonHashCode) {
        j.e(commonHashCode, "$this$commonHashCode");
        int hashCode$okio = commonHashCode.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = commonHashCode.getSegments$okio().length;
        int i7 = 0;
        int i8 = 1;
        int i9 = 0;
        while (i7 < length) {
            int i10 = commonHashCode.getDirectory$okio()[length + i7];
            int i11 = commonHashCode.getDirectory$okio()[i7];
            byte[] bArr = commonHashCode.getSegments$okio()[i7];
            int i12 = (i11 - i9) + i10;
            while (i10 < i12) {
                i8 = (i8 * 31) + bArr[i10];
                i10++;
            }
            i7++;
            i9 = i11;
        }
        commonHashCode.setHashCode$okio(i8);
        return i8;
    }

    public static final byte commonInternalGet(SegmentedByteString commonInternalGet, int i7) {
        j.e(commonInternalGet, "$this$commonInternalGet");
        Util.checkOffsetAndCount(commonInternalGet.getDirectory$okio()[commonInternalGet.getSegments$okio().length - 1], i7, 1L);
        int iSegment = segment(commonInternalGet, i7);
        return commonInternalGet.getSegments$okio()[iSegment][(i7 - (iSegment == 0 ? 0 : commonInternalGet.getDirectory$okio()[iSegment - 1])) + commonInternalGet.getDirectory$okio()[commonInternalGet.getSegments$okio().length + iSegment]];
    }

    public static final boolean commonRangeEquals(SegmentedByteString commonRangeEquals, int i7, ByteString other, int i8, int i9) {
        j.e(commonRangeEquals, "$this$commonRangeEquals");
        j.e(other, "other");
        if (i7 < 0 || i7 > commonRangeEquals.size() - i9) {
            return false;
        }
        int i10 = i9 + i7;
        int iSegment = segment(commonRangeEquals, i7);
        while (i7 < i10) {
            int i11 = iSegment == 0 ? 0 : commonRangeEquals.getDirectory$okio()[iSegment - 1];
            int i12 = commonRangeEquals.getDirectory$okio()[iSegment] - i11;
            int i13 = commonRangeEquals.getDirectory$okio()[commonRangeEquals.getSegments$okio().length + iSegment];
            int iMin = Math.min(i10, i12 + i11) - i7;
            if (!other.rangeEquals(i8, commonRangeEquals.getSegments$okio()[iSegment], i13 + (i7 - i11), iMin)) {
                return false;
            }
            i8 += iMin;
            i7 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(SegmentedByteString commonSubstring, int i7, int i8) {
        j.e(commonSubstring, "$this$commonSubstring");
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(("beginIndex=" + i7 + " < 0").toString());
        }
        if (!(i8 <= commonSubstring.size())) {
            throw new IllegalArgumentException(("endIndex=" + i8 + " > length(" + commonSubstring.size() + ')').toString());
        }
        int i9 = i8 - i7;
        if (!(i9 >= 0)) {
            throw new IllegalArgumentException(("endIndex=" + i8 + " < beginIndex=" + i7).toString());
        }
        if (i7 == 0 && i8 == commonSubstring.size()) {
            return commonSubstring;
        }
        if (i7 == i8) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(commonSubstring, i7);
        int iSegment2 = segment(commonSubstring, i8 - 1);
        byte[][] bArr = (byte[][]) g.f(commonSubstring.getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i10 = 0;
            int i11 = iSegment;
            while (true) {
                iArr[i10] = Math.min(commonSubstring.getDirectory$okio()[i11] - i7, i9);
                int i12 = i10 + 1;
                iArr[i10 + bArr.length] = commonSubstring.getDirectory$okio()[commonSubstring.getSegments$okio().length + i11];
                if (i11 == iSegment2) {
                    break;
                }
                i11++;
                i10 = i12;
            }
        }
        int i13 = iSegment != 0 ? commonSubstring.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i7 - i13);
        return new SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(SegmentedByteString commonToByteArray) {
        j.e(commonToByteArray, "$this$commonToByteArray");
        byte[] bArr = new byte[commonToByteArray.size()];
        int length = commonToByteArray.getSegments$okio().length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < length) {
            int i10 = commonToByteArray.getDirectory$okio()[length + i7];
            int i11 = commonToByteArray.getDirectory$okio()[i7];
            int i12 = i11 - i8;
            g.c(commonToByteArray.getSegments$okio()[i7], bArr, i9, i10, i10 + i12);
            i9 += i12;
            i7++;
            i8 = i11;
        }
        return bArr;
    }

    public static final void commonWrite(SegmentedByteString commonWrite, Buffer buffer, int i7, int i8) {
        j.e(commonWrite, "$this$commonWrite");
        j.e(buffer, "buffer");
        int i9 = i8 + i7;
        int iSegment = segment(commonWrite, i7);
        while (i7 < i9) {
            int i10 = iSegment == 0 ? 0 : commonWrite.getDirectory$okio()[iSegment - 1];
            int i11 = commonWrite.getDirectory$okio()[iSegment] - i10;
            int i12 = commonWrite.getDirectory$okio()[commonWrite.getSegments$okio().length + iSegment];
            int iMin = Math.min(i9, i11 + i10) - i7;
            int i13 = i12 + (i7 - i10);
            Segment segment = new Segment(commonWrite.getSegments$okio()[iSegment], i13, i13 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                j.c(segment2);
                Segment segment3 = segment2.prev;
                j.c(segment3);
                segment3.push(segment);
            }
            i7 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) commonWrite.size()));
    }

    public static final void forEachSegment(SegmentedByteString forEachSegment, p action) {
        j.e(forEachSegment, "$this$forEachSegment");
        j.e(action, "action");
        int length = forEachSegment.getSegments$okio().length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int i9 = forEachSegment.getDirectory$okio()[length + i7];
            int i10 = forEachSegment.getDirectory$okio()[i7];
            action.a(forEachSegment.getSegments$okio()[i7], Integer.valueOf(i9), Integer.valueOf(i10 - i8));
            i7++;
            i8 = i10;
        }
    }

    public static final int segment(SegmentedByteString segment, int i7) {
        j.e(segment, "$this$segment");
        int iBinarySearch = binarySearch(segment.getDirectory$okio(), i7 + 1, 0, segment.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void forEachSegment(SegmentedByteString segmentedByteString, int i7, int i8, p pVar) {
        int iSegment = segment(segmentedByteString, i7);
        while (i7 < i8) {
            int i9 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i10 = segmentedByteString.getDirectory$okio()[iSegment] - i9;
            int i11 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i8, i10 + i9) - i7;
            pVar.a(segmentedByteString.getSegments$okio()[iSegment], Integer.valueOf(i11 + (i7 - i9)), Integer.valueOf(iMin));
            i7 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(SegmentedByteString commonRangeEquals, int i7, byte[] other, int i8, int i9) {
        j.e(commonRangeEquals, "$this$commonRangeEquals");
        j.e(other, "other");
        if (i7 < 0 || i7 > commonRangeEquals.size() - i9 || i8 < 0 || i8 > other.length - i9) {
            return false;
        }
        int i10 = i9 + i7;
        int iSegment = segment(commonRangeEquals, i7);
        while (i7 < i10) {
            int i11 = iSegment == 0 ? 0 : commonRangeEquals.getDirectory$okio()[iSegment - 1];
            int i12 = commonRangeEquals.getDirectory$okio()[iSegment] - i11;
            int i13 = commonRangeEquals.getDirectory$okio()[commonRangeEquals.getSegments$okio().length + iSegment];
            int iMin = Math.min(i10, i12 + i11) - i7;
            if (!Util.arrayRangeEquals(commonRangeEquals.getSegments$okio()[iSegment], i13 + (i7 - i11), other, i8, iMin)) {
                return false;
            }
            i8 += iMin;
            i7 += iMin;
            iSegment++;
        }
        return true;
    }
}
