package okio;

import g6.q;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i7) {
        return (i7 >= 0 && 31 >= i7) || (127 <= i7 && 159 >= i7);
    }

    public static final boolean isUtf8Continuation(byte b8) {
        return (b8 & 192) == 128;
    }

    public static final int process2Utf8Bytes(byte[] process2Utf8Bytes, int i7, int i8, Function1 yield) {
        j.e(process2Utf8Bytes, "$this$process2Utf8Bytes");
        j.e(yield, "yield");
        int i9 = i7 + 1;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i8 <= i9) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b8 = process2Utf8Bytes[i7];
        byte b9 = process2Utf8Bytes[i9];
        if ((b9 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        int i10 = (b9 ^ 3968) ^ (b8 << 6);
        if (i10 < 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        yield.invoke(Integer.valueOf(i10));
        return 2;
    }

    public static final int process3Utf8Bytes(byte[] process3Utf8Bytes, int i7, int i8, Function1 yield) {
        j.e(process3Utf8Bytes, "$this$process3Utf8Bytes");
        j.e(yield, "yield");
        int i9 = i7 + 2;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i8 <= i9) {
            yield.invoke(numValueOf);
            int i10 = i7 + 1;
            return (i8 <= i10 || (process3Utf8Bytes[i10] & 192) != 128) ? 1 : 2;
        }
        byte b8 = process3Utf8Bytes[i7];
        byte b9 = process3Utf8Bytes[i7 + 1];
        if ((b9 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b10 = process3Utf8Bytes[i9];
        if ((b10 & 192) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        int i11 = ((b10 ^ (-123008)) ^ (b9 << 6)) ^ (b8 << 12);
        if (i11 < 2048) {
            yield.invoke(numValueOf);
            return 3;
        }
        if (55296 <= i11 && 57343 >= i11) {
            yield.invoke(numValueOf);
            return 3;
        }
        yield.invoke(Integer.valueOf(i11));
        return 3;
    }

    public static final int process4Utf8Bytes(byte[] process4Utf8Bytes, int i7, int i8, Function1 yield) {
        j.e(process4Utf8Bytes, "$this$process4Utf8Bytes");
        j.e(yield, "yield");
        int i9 = i7 + 3;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i8 <= i9) {
            yield.invoke(numValueOf);
            int i10 = i7 + 1;
            if (i8 <= i10 || (process4Utf8Bytes[i10] & 192) != 128) {
                return 1;
            }
            int i11 = i7 + 2;
            return (i8 <= i11 || (process4Utf8Bytes[i11] & 192) != 128) ? 2 : 3;
        }
        byte b8 = process4Utf8Bytes[i7];
        byte b9 = process4Utf8Bytes[i7 + 1];
        if ((b9 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b10 = process4Utf8Bytes[i7 + 2];
        if ((b10 & 192) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        byte b11 = process4Utf8Bytes[i9];
        if ((b11 & 192) != 128) {
            yield.invoke(numValueOf);
            return 3;
        }
        int i12 = (((b11 ^ 3678080) ^ (b10 << 6)) ^ (b9 << 12)) ^ (b8 << 18);
        if (i12 > 1114111) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i12 && 57343 >= i12) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (i12 < 65536) {
            yield.invoke(numValueOf);
            return 4;
        }
        yield.invoke(Integer.valueOf(i12));
        return 4;
    }

    public static final void processUtf16Chars(byte[] processUtf16Chars, int i7, int i8, Function1 yield) {
        int i9;
        int i10;
        j.e(processUtf16Chars, "$this$processUtf16Chars");
        j.e(yield, "yield");
        int i11 = i7;
        while (i11 < i8) {
            byte b8 = processUtf16Chars[i11];
            if (b8 >= 0) {
                yield.invoke(Character.valueOf((char) b8));
                i11++;
                while (i11 < i8) {
                    byte b9 = processUtf16Chars[i11];
                    if (b9 >= 0) {
                        i11++;
                        yield.invoke(Character.valueOf((char) b9));
                    }
                }
            } else {
                if ((b8 >> 5) == -2) {
                    int i12 = i11 + 1;
                    if (i8 > i12) {
                        byte b10 = processUtf16Chars[i12];
                        if ((b10 & 192) == 128) {
                            int i13 = (b8 << 6) ^ (b10 ^ 3968);
                            yield.invoke(Character.valueOf(i13 < 128 ? (char) REPLACEMENT_CODE_POINT : (char) i13));
                            q qVar = q.f8277a;
                        }
                    }
                    yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                    q qVar2 = q.f8277a;
                } else if ((b8 >> 4) == -2) {
                    int i14 = i11 + 2;
                    if (i8 <= i14) {
                        yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                        q qVar3 = q.f8277a;
                        int i15 = i11 + 1;
                        i10 = (i8 <= i15 || (processUtf16Chars[i15] & 192) != 128) ? 1 : 2;
                    } else {
                        byte b11 = processUtf16Chars[i11 + 1];
                        if ((b11 & 192) == 128) {
                            byte b12 = processUtf16Chars[i14];
                            if ((b12 & 192) == 128) {
                                int i16 = (b8 << 12) ^ ((b12 ^ (-123008)) ^ (b11 << 6));
                                yield.invoke(Character.valueOf((i16 >= 2048 && (55296 > i16 || 57343 < i16)) ? (char) i16 : (char) REPLACEMENT_CODE_POINT));
                                q qVar4 = q.f8277a;
                                i10 = 3;
                            } else {
                                yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                                q qVar5 = q.f8277a;
                            }
                        } else {
                            yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            q qVar6 = q.f8277a;
                        }
                    }
                } else if ((b8 >> 3) == -2) {
                    int i17 = i11 + 3;
                    if (i8 <= i17) {
                        yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                        q qVar7 = q.f8277a;
                        int i18 = i11 + 1;
                        if (i8 > i18 && (processUtf16Chars[i18] & 192) == 128) {
                            int i19 = i11 + 2;
                            i9 = (i8 <= i19 || (processUtf16Chars[i19] & 192) != 128) ? 2 : 3;
                        }
                        i9 = 1;
                    } else {
                        byte b13 = processUtf16Chars[i11 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = processUtf16Chars[i11 + 2];
                            if ((b14 & 192) == 128) {
                                byte b15 = processUtf16Chars[i17];
                                if ((b15 & 192) == 128) {
                                    int i20 = (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12)) ^ (b8 << 18);
                                    if (i20 <= 1114111 && ((55296 > i20 || 57343 < i20) && i20 >= 65536 && i20 != 65533)) {
                                        yield.invoke(Character.valueOf((char) ((i20 >>> 10) + HIGH_SURROGATE_HEADER)));
                                        yield.invoke(Character.valueOf((char) ((i20 & 1023) + LOG_SURROGATE_HEADER)));
                                    } else {
                                        yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                    }
                                    q qVar8 = q.f8277a;
                                    i9 = 4;
                                } else {
                                    yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                    q qVar9 = q.f8277a;
                                }
                            } else {
                                yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                q qVar10 = q.f8277a;
                            }
                        } else {
                            yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                            q qVar11 = q.f8277a;
                            i9 = 1;
                        }
                    }
                    i11 += i9;
                } else {
                    yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                    i11++;
                }
                i11 += i10;
            }
        }
    }

    public static final void processUtf8Bytes(String processUtf8Bytes, int i7, int i8, Function1 yield) {
        int i9;
        char cCharAt;
        j.e(processUtf8Bytes, "$this$processUtf8Bytes");
        j.e(yield, "yield");
        while (i7 < i8) {
            char cCharAt2 = processUtf8Bytes.charAt(i7);
            if (j.g(cCharAt2, 128) < 0) {
                yield.invoke(Byte.valueOf((byte) cCharAt2));
                i7++;
                while (i7 < i8 && j.g(processUtf8Bytes.charAt(i7), 128) < 0) {
                    yield.invoke(Byte.valueOf((byte) processUtf8Bytes.charAt(i7)));
                    i7++;
                }
            } else {
                if (j.g(cCharAt2, 2048) < 0) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || 57343 < cCharAt2) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    yield.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (j.g(cCharAt2, 56319) > 0 || i8 <= (i9 = i7 + 1) || 56320 > (cCharAt = processUtf8Bytes.charAt(i9)) || 57343 < cCharAt) {
                    yield.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                } else {
                    int iCharAt = ((cCharAt2 << '\n') + processUtf8Bytes.charAt(i9)) - 56613888;
                    yield.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i7 += 2;
                }
                i7++;
            }
        }
    }

    public static final void processUtf8CodePoints(byte[] processUtf8CodePoints, int i7, int i8, Function1 yield) {
        int i9;
        int i10;
        j.e(processUtf8CodePoints, "$this$processUtf8CodePoints");
        j.e(yield, "yield");
        int i11 = i7;
        while (i11 < i8) {
            byte b8 = processUtf8CodePoints[i11];
            if (b8 >= 0) {
                yield.invoke(Integer.valueOf(b8));
                i11++;
                while (i11 < i8) {
                    byte b9 = processUtf8CodePoints[i11];
                    if (b9 >= 0) {
                        i11++;
                        yield.invoke(Integer.valueOf(b9));
                    }
                }
            } else {
                if ((b8 >> 5) == -2) {
                    int i12 = i11 + 1;
                    if (i8 > i12) {
                        byte b10 = processUtf8CodePoints[i12];
                        if ((b10 & 192) == 128) {
                            int i13 = (b8 << 6) ^ (b10 ^ 3968);
                            yield.invoke(i13 < 128 ? Integer.valueOf(REPLACEMENT_CODE_POINT) : Integer.valueOf(i13));
                            q qVar = q.f8277a;
                        }
                    }
                    yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    q qVar2 = q.f8277a;
                } else if ((b8 >> 4) == -2) {
                    int i14 = i11 + 2;
                    if (i8 <= i14) {
                        yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        q qVar3 = q.f8277a;
                        int i15 = i11 + 1;
                        i10 = (i8 <= i15 || (processUtf8CodePoints[i15] & 192) != 128) ? 1 : 2;
                    } else {
                        byte b11 = processUtf8CodePoints[i11 + 1];
                        if ((b11 & 192) == 128) {
                            byte b12 = processUtf8CodePoints[i14];
                            if ((b12 & 192) == 128) {
                                int i16 = (b8 << 12) ^ ((b12 ^ (-123008)) ^ (b11 << 6));
                                yield.invoke((i16 >= 2048 && (55296 > i16 || 57343 < i16)) ? Integer.valueOf(i16) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                q qVar4 = q.f8277a;
                                i10 = 3;
                            } else {
                                yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                q qVar5 = q.f8277a;
                            }
                        } else {
                            yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            q qVar6 = q.f8277a;
                        }
                    }
                } else if ((b8 >> 3) == -2) {
                    int i17 = i11 + 3;
                    if (i8 <= i17) {
                        yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        q qVar7 = q.f8277a;
                        int i18 = i11 + 1;
                        if (i8 > i18 && (processUtf8CodePoints[i18] & 192) == 128) {
                            int i19 = i11 + 2;
                            i9 = (i8 <= i19 || (processUtf8CodePoints[i19] & 192) != 128) ? 2 : 3;
                        }
                        i9 = 1;
                    } else {
                        byte b13 = processUtf8CodePoints[i11 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = processUtf8CodePoints[i11 + 2];
                            if ((b14 & 192) == 128) {
                                byte b15 = processUtf8CodePoints[i17];
                                if ((b15 & 192) == 128) {
                                    int i20 = (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12)) ^ (b8 << 18);
                                    yield.invoke((i20 <= 1114111 && (55296 > i20 || 57343 < i20) && i20 >= 65536) ? Integer.valueOf(i20) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    q qVar8 = q.f8277a;
                                    i9 = 4;
                                } else {
                                    yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    q qVar9 = q.f8277a;
                                }
                            } else {
                                yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                q qVar10 = q.f8277a;
                            }
                        } else {
                            yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            q qVar11 = q.f8277a;
                            i9 = 1;
                        }
                    }
                    i11 += i9;
                } else {
                    yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    i11++;
                }
                i11 += i10;
            }
        }
    }

    public static final long size(String str) {
        return size$default(str, 0, 0, 3, null);
    }

    public static /* synthetic */ long size$default(String str, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = 0;
        }
        if ((i9 & 2) != 0) {
            i8 = str.length();
        }
        return size(str, i7, i8);
    }

    public static final long size(String str, int i7) {
        return size$default(str, i7, 0, 2, null);
    }

    public static final long size(String utf8Size, int i7, int i8) {
        int i9;
        j.e(utf8Size, "$this$utf8Size");
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i7).toString());
        }
        if (i8 >= i7) {
            if (!(i8 <= utf8Size.length())) {
                throw new IllegalArgumentException(("endIndex > string.length: " + i8 + " > " + utf8Size.length()).toString());
            }
            long j7 = 0;
            while (i7 < i8) {
                char cCharAt = utf8Size.charAt(i7);
                if (cCharAt < 128) {
                    j7++;
                } else {
                    if (cCharAt < 2048) {
                        i9 = 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i9 = 3;
                    } else {
                        int i10 = i7 + 1;
                        char cCharAt2 = i10 < i8 ? utf8Size.charAt(i10) : (char) 0;
                        if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                            j7++;
                            i7 = i10;
                        } else {
                            j7 += (long) 4;
                            i7 += 2;
                        }
                    }
                    j7 += (long) i9;
                }
                i7++;
            }
            return j7;
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i8 + " < " + i7).toString());
    }
}
