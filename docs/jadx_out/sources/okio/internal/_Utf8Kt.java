package okio.internal;

import g6.q;
import java.util.Arrays;
import kotlin.jvm.internal.j;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class _Utf8Kt {
    public static final byte[] commonAsUtf8ToByteArray(String commonAsUtf8ToByteArray) {
        int i7;
        char cCharAt;
        j.e(commonAsUtf8ToByteArray, "$this$commonAsUtf8ToByteArray");
        byte[] bArr = new byte[commonAsUtf8ToByteArray.length() * 4];
        int length = commonAsUtf8ToByteArray.length();
        int i8 = 0;
        while (i8 < length) {
            char cCharAt2 = commonAsUtf8ToByteArray.charAt(i8);
            if (j.g(cCharAt2, 128) >= 0) {
                int length2 = commonAsUtf8ToByteArray.length();
                int i9 = i8;
                while (i8 < length2) {
                    char cCharAt3 = commonAsUtf8ToByteArray.charAt(i8);
                    if (j.g(cCharAt3, 128) < 0) {
                        int i10 = i9 + 1;
                        bArr[i9] = (byte) cCharAt3;
                        i8++;
                        while (i8 < length2 && j.g(commonAsUtf8ToByteArray.charAt(i8), 128) < 0) {
                            bArr[i10] = (byte) commonAsUtf8ToByteArray.charAt(i8);
                            i8++;
                            i10++;
                        }
                        i9 = i10;
                    } else {
                        if (j.g(cCharAt3, 2048) < 0) {
                            bArr[i9] = (byte) ((cCharAt3 >> 6) | 192);
                            i9 += 2;
                            bArr[i9 + 1] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (55296 > cCharAt3 || 57343 < cCharAt3) {
                            bArr[i9] = (byte) ((cCharAt3 >> '\f') | 224);
                            bArr[i9 + 1] = (byte) (((cCharAt3 >> 6) & 63) | 128);
                            i9 += 3;
                            bArr[i9 + 2] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (j.g(cCharAt3, 56319) > 0 || length2 <= (i7 = i8 + 1) || 56320 > (cCharAt = commonAsUtf8ToByteArray.charAt(i7)) || 57343 < cCharAt) {
                            bArr[i9] = Utf8.REPLACEMENT_BYTE;
                            i8++;
                            i9++;
                        } else {
                            int iCharAt = ((cCharAt3 << '\n') + commonAsUtf8ToByteArray.charAt(i7)) - 56613888;
                            bArr[i9] = (byte) ((iCharAt >> 18) | 240);
                            bArr[i9 + 1] = (byte) (((iCharAt >> 12) & 63) | 128);
                            bArr[i9 + 2] = (byte) (((iCharAt >> 6) & 63) | 128);
                            i9 += 4;
                            bArr[i9 + 3] = (byte) ((iCharAt & 63) | 128);
                            i8 += 2;
                        }
                        i8++;
                    }
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i9);
                j.d(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
                return bArrCopyOf;
            }
            bArr[i8] = (byte) cCharAt2;
            i8++;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, commonAsUtf8ToByteArray.length());
        j.d(bArrCopyOf2, "java.util.Arrays.copyOf(this, newSize)");
        return bArrCopyOf2;
    }

    public static final String commonToUtf8String(byte[] commonToUtf8String, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = i7;
        int i17 = 3;
        j.e(commonToUtf8String, "$this$commonToUtf8String");
        if (i16 < 0 || i8 > commonToUtf8String.length || i16 > i8) {
            throw new ArrayIndexOutOfBoundsException("size=" + commonToUtf8String.length + " beginIndex=" + i16 + " endIndex=" + i8);
        }
        char[] cArr = new char[i8 - i16];
        int i18 = 0;
        while (i16 < i8) {
            byte b8 = commonToUtf8String[i16];
            if (b8 >= 0) {
                i14 = i18 + 1;
                cArr[i18] = (char) b8;
                i16++;
                while (i16 < i8) {
                    byte b9 = commonToUtf8String[i16];
                    if (b9 < 0) {
                        break;
                    }
                    i16++;
                    cArr[i14] = (char) b9;
                    i14++;
                }
            } else if ((b8 >> 5) == -2) {
                int i19 = i16 + 1;
                if (i8 <= i19) {
                    i14 = i18 + 1;
                    cArr[i18] = (char) Utf8.REPLACEMENT_CODE_POINT;
                } else {
                    byte b10 = commonToUtf8String[i19];
                    if ((b10 & 192) == 128) {
                        int i20 = (b8 << 6) ^ (b10 ^ 3968);
                        if (i20 < 128) {
                            i14 = i18 + 1;
                            cArr[i18] = (char) Utf8.REPLACEMENT_CODE_POINT;
                        } else {
                            i14 = i18 + 1;
                            cArr[i18] = (char) i20;
                        }
                        q qVar = q.f8277a;
                        i15 = 2;
                        i16 += i15;
                    } else {
                        i14 = i18 + 1;
                        cArr[i18] = (char) Utf8.REPLACEMENT_CODE_POINT;
                    }
                }
                q qVar2 = q.f8277a;
                i15 = 1;
                i16 += i15;
            } else {
                if ((b8 >> 4) == -2) {
                    int i21 = i16 + 2;
                    if (i8 <= i21) {
                        i11 = i18 + 1;
                        cArr[i18] = (char) Utf8.REPLACEMENT_CODE_POINT;
                        q qVar3 = q.f8277a;
                        int i22 = i16 + 1;
                        i13 = (i8 <= i22 || (commonToUtf8String[i22] & 192) != 128) ? 1 : 2;
                    } else {
                        byte b11 = commonToUtf8String[i16 + 1];
                        if ((b11 & 192) == 128) {
                            byte b12 = commonToUtf8String[i21];
                            if ((b12 & 192) == 128) {
                                int i23 = ((b12 ^ (-123008)) ^ (b11 << 6)) ^ (b8 << 12);
                                if (i23 < 2048) {
                                    i12 = i18 + 1;
                                    cArr[i18] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                } else if (55296 <= i23 && 57343 >= i23) {
                                    i12 = i18 + 1;
                                    cArr[i18] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                } else {
                                    char c8 = (char) i23;
                                    i12 = i18 + 1;
                                    cArr[i18] = c8;
                                }
                                q qVar4 = q.f8277a;
                                i11 = i12;
                                i13 = i17;
                            } else {
                                i11 = i18 + 1;
                                cArr[i18] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                q qVar5 = q.f8277a;
                            }
                        } else {
                            i11 = i18 + 1;
                            cArr[i18] = (char) Utf8.REPLACEMENT_CODE_POINT;
                            q qVar6 = q.f8277a;
                        }
                    }
                    i16 += i13;
                    i18 = i11;
                } else {
                    if ((b8 >> 3) == -2) {
                        int i24 = i16 + 3;
                        if (i8 <= i24) {
                            i9 = i18 + 1;
                            cArr[i18] = Utf8.REPLACEMENT_CHARACTER;
                            q qVar7 = q.f8277a;
                            int i25 = i16 + 1;
                            if (i8 <= i25 || (commonToUtf8String[i25] & 192) != 128) {
                                i17 = 1;
                            } else {
                                int i26 = i16 + 2;
                                if (i8 <= i26 || (commonToUtf8String[i26] & 192) != 128) {
                                    i17 = 2;
                                }
                            }
                            i16 += i17;
                        } else {
                            byte b13 = commonToUtf8String[i16 + 1];
                            if ((b13 & 192) == 128) {
                                byte b14 = commonToUtf8String[i16 + 2];
                                if ((b14 & 192) == 128) {
                                    byte b15 = commonToUtf8String[i24];
                                    if ((b15 & 192) == 128) {
                                        int i27 = (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12)) ^ (b8 << 18);
                                        if (i27 > 1114111) {
                                            i9 = i18 + 1;
                                            cArr[i18] = Utf8.REPLACEMENT_CHARACTER;
                                        } else if ((55296 <= i27 && 57343 >= i27) || i27 < 65536) {
                                            i9 = i18 + 1;
                                            cArr[i18] = Utf8.REPLACEMENT_CHARACTER;
                                        } else {
                                            if (i27 != 65533) {
                                                cArr[i18] = (char) ((i27 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                                                i10 = i18 + 2;
                                                cArr[i18 + 1] = (char) ((i27 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                                            } else {
                                                cArr[i18] = Utf8.REPLACEMENT_CHARACTER;
                                                i10 = i18 + 1;
                                            }
                                            q qVar8 = q.f8277a;
                                            i9 = i10;
                                            i17 = 4;
                                        }
                                        q qVar9 = q.f8277a;
                                        i17 = 4;
                                    } else {
                                        i9 = i18 + 1;
                                        cArr[i18] = Utf8.REPLACEMENT_CHARACTER;
                                        q qVar10 = q.f8277a;
                                        i17 = 3;
                                    }
                                    i16 += i17;
                                } else {
                                    i9 = i18 + 1;
                                    cArr[i18] = Utf8.REPLACEMENT_CHARACTER;
                                    q qVar11 = q.f8277a;
                                    i17 = 2;
                                    i16 += i17;
                                }
                            } else {
                                i9 = i18 + 1;
                                cArr[i18] = Utf8.REPLACEMENT_CHARACTER;
                                q qVar12 = q.f8277a;
                                i17 = 1;
                                i16 += i17;
                            }
                        }
                    } else {
                        i9 = i18 + 1;
                        cArr[i18] = Utf8.REPLACEMENT_CHARACTER;
                        i16++;
                    }
                    i18 = i9;
                }
                i17 = 3;
            }
            i18 = i14;
            i17 = 3;
        }
        return new String(cArr, 0, i18);
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = 0;
        }
        if ((i9 & 2) != 0) {
            i8 = bArr.length;
        }
        return commonToUtf8String(bArr, i7, i8);
    }
}
