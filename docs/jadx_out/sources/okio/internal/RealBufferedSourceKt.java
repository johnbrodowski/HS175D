package okio.internal;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.j;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Options;
import okio.PeekSource;
import okio.RealBufferedSource;
import okio.Sink;
import okio.Timeout;
import okio.Util;
import v6.b;

/* JADX INFO: loaded from: classes.dex */
public final class RealBufferedSourceKt {
    public static final void commonClose(RealBufferedSource commonClose) throws IOException {
        j.e(commonClose, "$this$commonClose");
        if (commonClose.closed) {
            return;
        }
        commonClose.closed = true;
        commonClose.source.close();
        commonClose.bufferField.clear();
    }

    public static final boolean commonExhausted(RealBufferedSource commonExhausted) {
        j.e(commonExhausted, "$this$commonExhausted");
        if (!commonExhausted.closed) {
            return commonExhausted.bufferField.exhausted() && commonExhausted.source.read(commonExhausted.bufferField, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    public static final long commonIndexOf(RealBufferedSource commonIndexOf, byte b8, long j7, long j8) {
        j.e(commonIndexOf, "$this$commonIndexOf");
        if (!(!commonIndexOf.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j7 && j8 >= j7)) {
            throw new IllegalArgumentException(("fromIndex=" + j7 + " toIndex=" + j8).toString());
        }
        while (j7 < j8) {
            long jIndexOf = commonIndexOf.bufferField.indexOf(b8, j7, j8);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            long size = commonIndexOf.bufferField.size();
            if (size >= j8 || commonIndexOf.source.read(commonIndexOf.bufferField, 8192) == -1) {
                break;
            }
            j7 = Math.max(j7, size);
        }
        return -1L;
    }

    public static final long commonIndexOfElement(RealBufferedSource commonIndexOfElement, ByteString targetBytes, long j7) {
        j.e(commonIndexOfElement, "$this$commonIndexOfElement");
        j.e(targetBytes, "targetBytes");
        if (!(!commonIndexOfElement.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jIndexOfElement = commonIndexOfElement.bufferField.indexOfElement(targetBytes, j7);
            if (jIndexOfElement != -1) {
                return jIndexOfElement;
            }
            long size = commonIndexOfElement.bufferField.size();
            if (commonIndexOfElement.source.read(commonIndexOfElement.bufferField, 8192) == -1) {
                return -1L;
            }
            j7 = Math.max(j7, size);
        }
    }

    public static final BufferedSource commonPeek(RealBufferedSource commonPeek) {
        j.e(commonPeek, "$this$commonPeek");
        return Okio.buffer(new PeekSource(commonPeek));
    }

    public static final boolean commonRangeEquals(RealBufferedSource commonRangeEquals, long j7, ByteString bytes, int i7, int i8) {
        j.e(commonRangeEquals, "$this$commonRangeEquals");
        j.e(bytes, "bytes");
        if (!(!commonRangeEquals.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j7 < 0 || i7 < 0 || i8 < 0 || bytes.size() - i7 < i8) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            long j8 = ((long) i9) + j7;
            if (!commonRangeEquals.request(1 + j8) || commonRangeEquals.bufferField.getByte(j8) != bytes.getByte(i7 + i9)) {
                return false;
            }
        }
        return true;
    }

    public static final long commonRead(RealBufferedSource commonRead, Buffer sink, long j7) {
        j.e(commonRead, "$this$commonRead");
        j.e(sink, "sink");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (!(!commonRead.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (commonRead.bufferField.size() == 0 && commonRead.source.read(commonRead.bufferField, 8192) == -1) {
            return -1L;
        }
        return commonRead.bufferField.read(sink, Math.min(j7, commonRead.bufferField.size()));
    }

    public static final long commonReadAll(RealBufferedSource commonReadAll, Sink sink) throws IOException {
        j.e(commonReadAll, "$this$commonReadAll");
        j.e(sink, "sink");
        long j7 = 0;
        while (commonReadAll.source.read(commonReadAll.bufferField, 8192) != -1) {
            long jCompleteSegmentByteCount = commonReadAll.bufferField.completeSegmentByteCount();
            if (jCompleteSegmentByteCount > 0) {
                j7 += jCompleteSegmentByteCount;
                sink.write(commonReadAll.bufferField, jCompleteSegmentByteCount);
            }
        }
        if (commonReadAll.bufferField.size() <= 0) {
            return j7;
        }
        long size = j7 + commonReadAll.bufferField.size();
        Buffer buffer = commonReadAll.bufferField;
        sink.write(buffer, buffer.size());
        return size;
    }

    public static final byte commonReadByte(RealBufferedSource commonReadByte) throws EOFException {
        j.e(commonReadByte, "$this$commonReadByte");
        commonReadByte.require(1L);
        return commonReadByte.bufferField.readByte();
    }

    public static final byte[] commonReadByteArray(RealBufferedSource commonReadByteArray, long j7) throws EOFException {
        j.e(commonReadByteArray, "$this$commonReadByteArray");
        commonReadByteArray.require(j7);
        return commonReadByteArray.bufferField.readByteArray(j7);
    }

    public static final ByteString commonReadByteString(RealBufferedSource commonReadByteString, long j7) throws EOFException {
        j.e(commonReadByteString, "$this$commonReadByteString");
        commonReadByteString.require(j7);
        return commonReadByteString.bufferField.readByteString(j7);
    }

    public static final long commonReadDecimalLong(RealBufferedSource commonReadDecimalLong) throws EOFException {
        byte b8;
        j.e(commonReadDecimalLong, "$this$commonReadDecimalLong");
        commonReadDecimalLong.require(1L);
        long j7 = 0;
        while (true) {
            long j8 = j7 + 1;
            if (!commonReadDecimalLong.request(j8)) {
                break;
            }
            b8 = commonReadDecimalLong.bufferField.getByte(j7);
            if ((b8 < ((byte) 48) || b8 > ((byte) 57)) && !(j7 == 0 && b8 == ((byte) 45))) {
                break;
            }
            j7 = j8;
        }
        if (j7 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9] or '-' character but was 0x");
            String string = Integer.toString(b8, b.a(b.a(16)));
            j.d(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return commonReadDecimalLong.bufferField.readDecimalLong();
    }

    public static final void commonReadFully(RealBufferedSource commonReadFully, byte[] sink) throws EOFException {
        j.e(commonReadFully, "$this$commonReadFully");
        j.e(sink, "sink");
        try {
            commonReadFully.require(sink.length);
            commonReadFully.bufferField.readFully(sink);
        } catch (EOFException e8) {
            int i7 = 0;
            while (commonReadFully.bufferField.size() > 0) {
                Buffer buffer = commonReadFully.bufferField;
                int i8 = buffer.read(sink, i7, (int) buffer.size());
                if (i8 == -1) {
                    throw new AssertionError();
                }
                i7 += i8;
            }
            throw e8;
        }
    }

    public static final long commonReadHexadecimalUnsignedLong(RealBufferedSource commonReadHexadecimalUnsignedLong) throws EOFException {
        byte b8;
        j.e(commonReadHexadecimalUnsignedLong, "$this$commonReadHexadecimalUnsignedLong");
        commonReadHexadecimalUnsignedLong.require(1L);
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            if (!commonReadHexadecimalUnsignedLong.request(i8)) {
                break;
            }
            b8 = commonReadHexadecimalUnsignedLong.bufferField.getByte(i7);
            if ((b8 < ((byte) 48) || b8 > ((byte) 57)) && ((b8 < ((byte) 97) || b8 > ((byte) 102)) && (b8 < ((byte) 65) || b8 > ((byte) 70)))) {
                break;
            }
            i7 = i8;
        }
        if (i7 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(b8, b.a(b.a(16)));
            j.d(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return commonReadHexadecimalUnsignedLong.bufferField.readHexadecimalUnsignedLong();
    }

    public static final int commonReadInt(RealBufferedSource commonReadInt) throws EOFException {
        j.e(commonReadInt, "$this$commonReadInt");
        commonReadInt.require(4L);
        return commonReadInt.bufferField.readInt();
    }

    public static final int commonReadIntLe(RealBufferedSource commonReadIntLe) throws EOFException {
        j.e(commonReadIntLe, "$this$commonReadIntLe");
        commonReadIntLe.require(4L);
        return commonReadIntLe.bufferField.readIntLe();
    }

    public static final long commonReadLong(RealBufferedSource commonReadLong) throws EOFException {
        j.e(commonReadLong, "$this$commonReadLong");
        commonReadLong.require(8L);
        return commonReadLong.bufferField.readLong();
    }

    public static final long commonReadLongLe(RealBufferedSource commonReadLongLe) throws EOFException {
        j.e(commonReadLongLe, "$this$commonReadLongLe");
        commonReadLongLe.require(8L);
        return commonReadLongLe.bufferField.readLongLe();
    }

    public static final short commonReadShort(RealBufferedSource commonReadShort) throws EOFException {
        j.e(commonReadShort, "$this$commonReadShort");
        commonReadShort.require(2L);
        return commonReadShort.bufferField.readShort();
    }

    public static final short commonReadShortLe(RealBufferedSource commonReadShortLe) throws EOFException {
        j.e(commonReadShortLe, "$this$commonReadShortLe");
        commonReadShortLe.require(2L);
        return commonReadShortLe.bufferField.readShortLe();
    }

    public static final String commonReadUtf8(RealBufferedSource commonReadUtf8, long j7) throws EOFException {
        j.e(commonReadUtf8, "$this$commonReadUtf8");
        commonReadUtf8.require(j7);
        return commonReadUtf8.bufferField.readUtf8(j7);
    }

    public static final int commonReadUtf8CodePoint(RealBufferedSource commonReadUtf8CodePoint) throws EOFException {
        j.e(commonReadUtf8CodePoint, "$this$commonReadUtf8CodePoint");
        commonReadUtf8CodePoint.require(1L);
        byte b8 = commonReadUtf8CodePoint.bufferField.getByte(0L);
        if ((b8 & 224) == 192) {
            commonReadUtf8CodePoint.require(2L);
        } else if ((b8 & 240) == 224) {
            commonReadUtf8CodePoint.require(3L);
        } else if ((b8 & 248) == 240) {
            commonReadUtf8CodePoint.require(4L);
        }
        return commonReadUtf8CodePoint.bufferField.readUtf8CodePoint();
    }

    public static final String commonReadUtf8Line(RealBufferedSource commonReadUtf8Line) {
        j.e(commonReadUtf8Line, "$this$commonReadUtf8Line");
        long jIndexOf = commonReadUtf8Line.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return BufferKt.readUtf8Line(commonReadUtf8Line.bufferField, jIndexOf);
        }
        if (commonReadUtf8Line.bufferField.size() != 0) {
            return commonReadUtf8Line.readUtf8(commonReadUtf8Line.bufferField.size());
        }
        return null;
    }

    public static final String commonReadUtf8LineStrict(RealBufferedSource commonReadUtf8LineStrict, long j7) throws EOFException {
        j.e(commonReadUtf8LineStrict, "$this$commonReadUtf8LineStrict");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j7).toString());
        }
        long j8 = j7 == Long.MAX_VALUE ? Long.MAX_VALUE : j7 + 1;
        byte b8 = (byte) 10;
        long jIndexOf = commonReadUtf8LineStrict.indexOf(b8, 0L, j8);
        if (jIndexOf != -1) {
            return BufferKt.readUtf8Line(commonReadUtf8LineStrict.bufferField, jIndexOf);
        }
        if (j8 < Long.MAX_VALUE && commonReadUtf8LineStrict.request(j8) && commonReadUtf8LineStrict.bufferField.getByte(j8 - 1) == ((byte) 13) && commonReadUtf8LineStrict.request(1 + j8) && commonReadUtf8LineStrict.bufferField.getByte(j8) == b8) {
            return BufferKt.readUtf8Line(commonReadUtf8LineStrict.bufferField, j8);
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = commonReadUtf8LineStrict.bufferField;
        buffer2.copyTo(buffer, 0L, Math.min(32, buffer2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(commonReadUtf8LineStrict.bufferField.size(), j7) + " content=" + buffer.readByteString().hex() + "…");
    }

    public static final boolean commonRequest(RealBufferedSource commonRequest, long j7) {
        j.e(commonRequest, "$this$commonRequest");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (!(!commonRequest.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (commonRequest.bufferField.size() < j7) {
            if (commonRequest.source.read(commonRequest.bufferField, 8192) == -1) {
                return false;
            }
        }
        return true;
    }

    public static final void commonRequire(RealBufferedSource commonRequire, long j7) throws EOFException {
        j.e(commonRequire, "$this$commonRequire");
        if (!commonRequire.request(j7)) {
            throw new EOFException();
        }
    }

    public static final int commonSelect(RealBufferedSource commonSelect, Options options) throws EOFException {
        j.e(commonSelect, "$this$commonSelect");
        j.e(options, "options");
        if (!(!commonSelect.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            int iSelectPrefix = BufferKt.selectPrefix(commonSelect.bufferField, options, true);
            if (iSelectPrefix != -2) {
                if (iSelectPrefix == -1) {
                    return -1;
                }
                commonSelect.bufferField.skip(options.getByteStrings$okio()[iSelectPrefix].size());
                return iSelectPrefix;
            }
        } while (commonSelect.source.read(commonSelect.bufferField, 8192) != -1);
        return -1;
    }

    public static final void commonSkip(RealBufferedSource commonSkip, long j7) throws EOFException {
        j.e(commonSkip, "$this$commonSkip");
        if (!(!commonSkip.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j7 > 0) {
            if (commonSkip.bufferField.size() == 0 && commonSkip.source.read(commonSkip.bufferField, 8192) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j7, commonSkip.bufferField.size());
            commonSkip.bufferField.skip(jMin);
            j7 -= jMin;
        }
    }

    public static final Timeout commonTimeout(RealBufferedSource commonTimeout) {
        j.e(commonTimeout, "$this$commonTimeout");
        return commonTimeout.source.timeout();
    }

    public static final String commonToString(RealBufferedSource commonToString) {
        j.e(commonToString, "$this$commonToString");
        return "buffer(" + commonToString.source + ')';
    }

    public static final byte[] commonReadByteArray(RealBufferedSource commonReadByteArray) throws IOException {
        j.e(commonReadByteArray, "$this$commonReadByteArray");
        commonReadByteArray.bufferField.writeAll(commonReadByteArray.source);
        return commonReadByteArray.bufferField.readByteArray();
    }

    public static final ByteString commonReadByteString(RealBufferedSource commonReadByteString) throws IOException {
        j.e(commonReadByteString, "$this$commonReadByteString");
        commonReadByteString.bufferField.writeAll(commonReadByteString.source);
        return commonReadByteString.bufferField.readByteString();
    }

    public static final String commonReadUtf8(RealBufferedSource commonReadUtf8) throws IOException {
        j.e(commonReadUtf8, "$this$commonReadUtf8");
        commonReadUtf8.bufferField.writeAll(commonReadUtf8.source);
        return commonReadUtf8.bufferField.readUtf8();
    }

    public static final void commonReadFully(RealBufferedSource commonReadFully, Buffer sink, long j7) throws IOException {
        j.e(commonReadFully, "$this$commonReadFully");
        j.e(sink, "sink");
        try {
            commonReadFully.require(j7);
            commonReadFully.bufferField.readFully(sink, j7);
        } catch (EOFException e8) {
            sink.writeAll(commonReadFully.bufferField);
            throw e8;
        }
    }

    public static final long commonIndexOf(RealBufferedSource commonIndexOf, ByteString bytes, long j7) throws IOException {
        j.e(commonIndexOf, "$this$commonIndexOf");
        j.e(bytes, "bytes");
        if (!(!commonIndexOf.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jIndexOf = commonIndexOf.bufferField.indexOf(bytes, j7);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            long size = commonIndexOf.bufferField.size();
            if (commonIndexOf.source.read(commonIndexOf.bufferField, 8192) == -1) {
                return -1L;
            }
            j7 = Math.max(j7, (size - ((long) bytes.size())) + 1);
        }
    }

    public static final int commonRead(RealBufferedSource commonRead, byte[] sink, int i7, int i8) {
        j.e(commonRead, "$this$commonRead");
        j.e(sink, "sink");
        long j7 = i8;
        Util.checkOffsetAndCount(sink.length, i7, j7);
        if (commonRead.bufferField.size() == 0 && commonRead.source.read(commonRead.bufferField, 8192) == -1) {
            return -1;
        }
        return commonRead.bufferField.read(sink, i7, (int) Math.min(j7, commonRead.bufferField.size()));
    }
}
