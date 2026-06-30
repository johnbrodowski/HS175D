package okio.internal;

import h6.g;
import java.util.Arrays;
import kotlin.jvm.internal.j;
import okio.Base64;
import okio.Buffer;
import okio.ByteString;
import okio.Platform;
import okio.Util;
import v6.p;

/* JADX INFO: loaded from: classes.dex */
public final class ByteStringKt {
    private static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005b, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int codePointIndexToCharIndex(byte[] r18, int r19) {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ByteStringKt.codePointIndexToCharIndex(byte[], int):int");
    }

    public static final String commonBase64(ByteString commonBase64) {
        j.e(commonBase64, "$this$commonBase64");
        return Base64.encodeBase64$default(commonBase64.getData$okio(), null, 1, null);
    }

    public static final String commonBase64Url(ByteString commonBase64Url) {
        j.e(commonBase64Url, "$this$commonBase64Url");
        return Base64.encodeBase64(commonBase64Url.getData$okio(), Base64.getBASE64_URL_SAFE());
    }

    public static final int commonCompareTo(ByteString commonCompareTo, ByteString other) {
        j.e(commonCompareTo, "$this$commonCompareTo");
        j.e(other, "other");
        int size = commonCompareTo.size();
        int size2 = other.size();
        int iMin = Math.min(size, size2);
        for (int i7 = 0; i7 < iMin; i7++) {
            int i8 = commonCompareTo.getByte(i7) & 255;
            int i9 = other.getByte(i7) & 255;
            if (i8 != i9) {
                return i8 < i9 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public static final ByteString commonDecodeBase64(String commonDecodeBase64) {
        j.e(commonDecodeBase64, "$this$commonDecodeBase64");
        byte[] bArrDecodeBase64ToArray = Base64.decodeBase64ToArray(commonDecodeBase64);
        if (bArrDecodeBase64ToArray != null) {
            return new ByteString(bArrDecodeBase64ToArray);
        }
        return null;
    }

    public static final ByteString commonDecodeHex(String commonDecodeHex) {
        j.e(commonDecodeHex, "$this$commonDecodeHex");
        if (!(commonDecodeHex.length() % 2 == 0)) {
            throw new IllegalArgumentException(("Unexpected hex string: " + commonDecodeHex).toString());
        }
        int length = commonDecodeHex.length() / 2;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 * 2;
            bArr[i7] = (byte) ((decodeHexDigit(commonDecodeHex.charAt(i8)) << 4) + decodeHexDigit(commonDecodeHex.charAt(i8 + 1)));
        }
        return new ByteString(bArr);
    }

    public static final ByteString commonEncodeUtf8(String commonEncodeUtf8) {
        j.e(commonEncodeUtf8, "$this$commonEncodeUtf8");
        ByteString byteString = new ByteString(Platform.asUtf8ToByteArray(commonEncodeUtf8));
        byteString.setUtf8$okio(commonEncodeUtf8);
        return byteString;
    }

    public static final boolean commonEndsWith(ByteString commonEndsWith, ByteString suffix) {
        j.e(commonEndsWith, "$this$commonEndsWith");
        j.e(suffix, "suffix");
        return commonEndsWith.rangeEquals(commonEndsWith.size() - suffix.size(), suffix, 0, suffix.size());
    }

    public static final boolean commonEquals(ByteString commonEquals, Object obj) {
        j.e(commonEquals, "$this$commonEquals");
        if (obj == commonEquals) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == commonEquals.getData$okio().length && byteString.rangeEquals(0, commonEquals.getData$okio(), 0, commonEquals.getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    public static final byte commonGetByte(ByteString commonGetByte, int i7) {
        j.e(commonGetByte, "$this$commonGetByte");
        return commonGetByte.getData$okio()[i7];
    }

    public static final int commonGetSize(ByteString commonGetSize) {
        j.e(commonGetSize, "$this$commonGetSize");
        return commonGetSize.getData$okio().length;
    }

    public static final int commonHashCode(ByteString commonHashCode) {
        j.e(commonHashCode, "$this$commonHashCode");
        int hashCode$okio = commonHashCode.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int iHashCode = Arrays.hashCode(commonHashCode.getData$okio());
        commonHashCode.setHashCode$okio(iHashCode);
        return iHashCode;
    }

    public static final String commonHex(ByteString commonHex) {
        j.e(commonHex, "$this$commonHex");
        char[] cArr = new char[commonHex.getData$okio().length * 2];
        int i7 = 0;
        for (byte b8 : commonHex.getData$okio()) {
            int i8 = i7 + 1;
            cArr[i7] = getHEX_DIGIT_CHARS()[(b8 >> 4) & 15];
            i7 += 2;
            cArr[i8] = getHEX_DIGIT_CHARS()[b8 & 15];
        }
        return new String(cArr);
    }

    public static final int commonIndexOf(ByteString commonIndexOf, byte[] other, int i7) {
        j.e(commonIndexOf, "$this$commonIndexOf");
        j.e(other, "other");
        int length = commonIndexOf.getData$okio().length - other.length;
        int iMax = Math.max(i7, 0);
        if (iMax > length) {
            return -1;
        }
        while (!Util.arrayRangeEquals(commonIndexOf.getData$okio(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public static final byte[] commonInternalArray(ByteString commonInternalArray) {
        j.e(commonInternalArray, "$this$commonInternalArray");
        return commonInternalArray.getData$okio();
    }

    public static final int commonLastIndexOf(ByteString commonLastIndexOf, ByteString other, int i7) {
        j.e(commonLastIndexOf, "$this$commonLastIndexOf");
        j.e(other, "other");
        return commonLastIndexOf.lastIndexOf(other.internalArray$okio(), i7);
    }

    public static final ByteString commonOf(byte[] data) {
        j.e(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        j.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return new ByteString(bArrCopyOf);
    }

    public static final boolean commonRangeEquals(ByteString commonRangeEquals, int i7, ByteString other, int i8, int i9) {
        j.e(commonRangeEquals, "$this$commonRangeEquals");
        j.e(other, "other");
        return other.rangeEquals(i8, commonRangeEquals.getData$okio(), i7, i9);
    }

    public static final boolean commonStartsWith(ByteString commonStartsWith, ByteString prefix) {
        j.e(commonStartsWith, "$this$commonStartsWith");
        j.e(prefix, "prefix");
        return commonStartsWith.rangeEquals(0, prefix, 0, prefix.size());
    }

    public static final ByteString commonSubstring(ByteString commonSubstring, int i7, int i8) {
        j.e(commonSubstring, "$this$commonSubstring");
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        if (i8 <= commonSubstring.getData$okio().length) {
            if (i8 - i7 >= 0) {
                return (i7 == 0 && i8 == commonSubstring.getData$okio().length) ? commonSubstring : new ByteString(g.e(commonSubstring.getData$okio(), i7, i8));
            }
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        throw new IllegalArgumentException(("endIndex > length(" + commonSubstring.getData$okio().length + ')').toString());
    }

    public static final ByteString commonToAsciiLowercase(ByteString commonToAsciiLowercase) {
        byte b8;
        j.e(commonToAsciiLowercase, "$this$commonToAsciiLowercase");
        for (int i7 = 0; i7 < commonToAsciiLowercase.getData$okio().length; i7++) {
            byte b9 = commonToAsciiLowercase.getData$okio()[i7];
            byte b10 = (byte) 65;
            if (b9 >= b10 && b9 <= (b8 = (byte) 90)) {
                byte[] data$okio = commonToAsciiLowercase.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                j.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i7] = (byte) (b9 + 32);
                for (int i8 = i7 + 1; i8 < bArrCopyOf.length; i8++) {
                    byte b11 = bArrCopyOf[i8];
                    if (b11 >= b10 && b11 <= b8) {
                        bArrCopyOf[i8] = (byte) (b11 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return commonToAsciiLowercase;
    }

    public static final ByteString commonToAsciiUppercase(ByteString commonToAsciiUppercase) {
        byte b8;
        j.e(commonToAsciiUppercase, "$this$commonToAsciiUppercase");
        for (int i7 = 0; i7 < commonToAsciiUppercase.getData$okio().length; i7++) {
            byte b9 = commonToAsciiUppercase.getData$okio()[i7];
            byte b10 = (byte) 97;
            if (b9 >= b10 && b9 <= (b8 = (byte) 122)) {
                byte[] data$okio = commonToAsciiUppercase.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                j.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i7] = (byte) (b9 - 32);
                for (int i8 = i7 + 1; i8 < bArrCopyOf.length; i8++) {
                    byte b11 = bArrCopyOf[i8];
                    if (b11 >= b10 && b11 <= b8) {
                        bArrCopyOf[i8] = (byte) (b11 - 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return commonToAsciiUppercase;
    }

    public static final byte[] commonToByteArray(ByteString commonToByteArray) {
        j.e(commonToByteArray, "$this$commonToByteArray");
        byte[] data$okio = commonToByteArray.getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        j.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return bArrCopyOf;
    }

    public static final ByteString commonToByteString(byte[] commonToByteString, int i7, int i8) {
        j.e(commonToByteString, "$this$commonToByteString");
        Util.checkOffsetAndCount(commonToByteString.length, i7, i8);
        return new ByteString(g.e(commonToByteString, i7, i8 + i7));
    }

    public static final String commonToString(ByteString byteString) {
        ByteString commonToString = byteString;
        j.e(commonToString, "$this$commonToString");
        if (byteString.getData$okio().length == 0) {
            return "[size=0]";
        }
        int iCodePointIndexToCharIndex = codePointIndexToCharIndex(byteString.getData$okio(), 64);
        if (iCodePointIndexToCharIndex != -1) {
            String strUtf8 = byteString.utf8();
            if (strUtf8 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = strUtf8.substring(0, iCodePointIndexToCharIndex);
            j.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strS = p.s(p.s(p.s(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iCodePointIndexToCharIndex >= strUtf8.length()) {
                return "[text=" + strS + ']';
            }
            return "[size=" + byteString.getData$okio().length + " text=" + strS + "…]";
        }
        if (byteString.getData$okio().length <= 64) {
            return "[hex=" + byteString.hex() + ']';
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[size=");
        sb.append(byteString.getData$okio().length);
        sb.append(" hex=");
        if (64 <= byteString.getData$okio().length) {
            if (64 != byteString.getData$okio().length) {
                commonToString = new ByteString(g.e(byteString.getData$okio(), 0, 64));
            }
            sb.append(commonToString.hex());
            sb.append("…]");
            return sb.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + byteString.getData$okio().length + ')').toString());
    }

    public static final String commonUtf8(ByteString commonUtf8) {
        j.e(commonUtf8, "$this$commonUtf8");
        String utf8$okio = commonUtf8.getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        String utf8String = Platform.toUtf8String(commonUtf8.internalArray$okio());
        commonUtf8.setUtf8$okio(utf8String);
        return utf8String;
    }

    public static final void commonWrite(ByteString commonWrite, Buffer buffer, int i7, int i8) {
        j.e(commonWrite, "$this$commonWrite");
        j.e(buffer, "buffer");
        buffer.write(commonWrite.getData$okio(), i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int decodeHexDigit(char c8) {
        if ('0' <= c8 && '9' >= c8) {
            return c8 - '0';
        }
        if ('a' <= c8 && 'f' >= c8) {
            return c8 - 'W';
        }
        if ('A' <= c8 && 'F' >= c8) {
            return c8 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c8);
    }

    public static final char[] getHEX_DIGIT_CHARS() {
        return HEX_DIGIT_CHARS;
    }

    public static final boolean commonEndsWith(ByteString commonEndsWith, byte[] suffix) {
        j.e(commonEndsWith, "$this$commonEndsWith");
        j.e(suffix, "suffix");
        return commonEndsWith.rangeEquals(commonEndsWith.size() - suffix.length, suffix, 0, suffix.length);
    }

    public static final int commonLastIndexOf(ByteString commonLastIndexOf, byte[] other, int i7) {
        j.e(commonLastIndexOf, "$this$commonLastIndexOf");
        j.e(other, "other");
        for (int iMin = Math.min(i7, commonLastIndexOf.getData$okio().length - other.length); iMin >= 0; iMin--) {
            if (Util.arrayRangeEquals(commonLastIndexOf.getData$okio(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public static final boolean commonRangeEquals(ByteString commonRangeEquals, int i7, byte[] other, int i8, int i9) {
        j.e(commonRangeEquals, "$this$commonRangeEquals");
        j.e(other, "other");
        return i7 >= 0 && i7 <= commonRangeEquals.getData$okio().length - i9 && i8 >= 0 && i8 <= other.length - i9 && Util.arrayRangeEquals(commonRangeEquals.getData$okio(), i7, other, i8, i9);
    }

    public static final boolean commonStartsWith(ByteString commonStartsWith, byte[] prefix) {
        j.e(commonStartsWith, "$this$commonStartsWith");
        j.e(prefix, "prefix");
        return commonStartsWith.rangeEquals(0, prefix, 0, prefix.length);
    }
}
