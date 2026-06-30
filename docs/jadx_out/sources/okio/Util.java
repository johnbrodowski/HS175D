package okio;

import kotlin.jvm.internal.j;
import okio.internal.ByteStringKt;

/* JADX INFO: renamed from: okio.-Util, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class Util {
    public static final int and(byte b8, int i7) {
        return b8 & i7;
    }

    public static final boolean arrayRangeEquals(byte[] a8, int i7, byte[] b8, int i8, int i9) {
        j.e(a8, "a");
        j.e(b8, "b");
        for (int i10 = 0; i10 < i9; i10++) {
            if (a8[i10 + i7] != b8[i10 + i8]) {
                return false;
            }
        }
        return true;
    }

    public static final void checkOffsetAndCount(long j7, long j8, long j9) {
        if ((j8 | j9) < 0 || j8 > j7 || j7 - j8 < j9) {
            throw new ArrayIndexOutOfBoundsException("size=" + j7 + " offset=" + j8 + " byteCount=" + j9);
        }
    }

    public static final long minOf(long j7, int i7) {
        return Math.min(j7, i7);
    }

    public static final int reverseBytes(int i7) {
        return ((i7 & 255) << 24) | (((-16777216) & i7) >>> 24) | ((16711680 & i7) >>> 8) | ((65280 & i7) << 8);
    }

    public static final int shl(byte b8, int i7) {
        return b8 << i7;
    }

    public static final int shr(byte b8, int i7) {
        return b8 >> i7;
    }

    public static final String toHexString(byte b8) {
        return new String(new char[]{ByteStringKt.getHEX_DIGIT_CHARS()[(b8 >> 4) & 15], ByteStringKt.getHEX_DIGIT_CHARS()[b8 & 15]});
    }

    public static final long and(byte b8, long j7) {
        return ((long) b8) & j7;
    }

    public static final long minOf(int i7, long j7) {
        return Math.min(i7, j7);
    }

    public static final long reverseBytes(long j7) {
        return ((j7 & 255) << 56) | (((-72057594037927936L) & j7) >>> 56) | ((71776119061217280L & j7) >>> 40) | ((280375465082880L & j7) >>> 24) | ((1095216660480L & j7) >>> 8) | ((4278190080L & j7) << 8) | ((16711680 & j7) << 24) | ((65280 & j7) << 40);
    }

    public static final long and(int i7, long j7) {
        return ((long) i7) & j7;
    }

    public static final short reverseBytes(short s7) {
        return (short) (((s7 & 255) << 8) | ((65280 & s7) >>> 8));
    }

    public static final String toHexString(int i7) {
        int i8 = 0;
        if (i7 == 0) {
            return "0";
        }
        char[] cArr = {ByteStringKt.getHEX_DIGIT_CHARS()[(i7 >> 28) & 15], ByteStringKt.getHEX_DIGIT_CHARS()[(i7 >> 24) & 15], ByteStringKt.getHEX_DIGIT_CHARS()[(i7 >> 20) & 15], ByteStringKt.getHEX_DIGIT_CHARS()[(i7 >> 16) & 15], ByteStringKt.getHEX_DIGIT_CHARS()[(i7 >> 12) & 15], ByteStringKt.getHEX_DIGIT_CHARS()[(i7 >> 8) & 15], ByteStringKt.getHEX_DIGIT_CHARS()[(i7 >> 4) & 15], ByteStringKt.getHEX_DIGIT_CHARS()[i7 & 15]};
        while (i8 < 8 && cArr[i8] == '0') {
            i8++;
        }
        return new String(cArr, i8, 8 - i8);
    }

    public static final String toHexString(long j7) {
        if (j7 == 0) {
            return "0";
        }
        char[] cArr = {ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 60) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 56) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 52) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 48) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 44) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 40) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 36) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 32) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 28) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 24) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 20) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 16) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 12) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 8) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j7 >> 4) & 15)], ByteStringKt.getHEX_DIGIT_CHARS()[(int) (j7 & 15)]};
        int i7 = 0;
        while (i7 < 16 && cArr[i7] == '0') {
            i7++;
        }
        return new String(cArr, i7, 16 - i7);
    }
}
