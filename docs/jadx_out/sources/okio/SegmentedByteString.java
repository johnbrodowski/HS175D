package okio;

import h6.g;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.j;
import okio.internal.SegmentedByteStringKt;

/* JADX INFO: loaded from: classes.dex */
public final class SegmentedByteString extends ByteString {
    private final transient int[] directory;
    private final transient byte[][] segments;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(byte[][] segments, int[] directory) {
        super(ByteString.EMPTY.getData$okio());
        j.e(segments, "segments");
        j.e(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    private final ByteString toByteString() {
        return new ByteString(toByteArray());
    }

    private final Object writeReplace() {
        ByteString byteString = toByteString();
        if (byteString != null) {
            return byteString;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        j.d(byteBufferAsReadOnlyBuffer, "ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer()");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // okio.ByteString
    public String base64() {
        return toByteString().base64();
    }

    @Override // okio.ByteString
    public String base64Url() {
        return toByteString().base64Url();
    }

    @Override // okio.ByteString
    public ByteString digest$okio(String algorithm) throws NoSuchAlgorithmException {
        j.e(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments$okio().length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int i9 = getDirectory$okio()[length + i7];
            int i10 = getDirectory$okio()[i7];
            messageDigest.update(getSegments$okio()[i7], i9, i10 - i8);
            i7++;
            i8 = i10;
        }
        byte[] bArrDigest = messageDigest.digest();
        j.d(bArrDigest, "digest.digest()");
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    public final int[] getDirectory$okio() {
        return this.directory;
    }

    public final byte[][] getSegments$okio() {
        return this.segments;
    }

    @Override // okio.ByteString
    public int getSize$okio() {
        return getDirectory$okio()[getSegments$okio().length - 1];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = getSegments$okio().length;
        int i7 = 0;
        int i8 = 1;
        int i9 = 0;
        while (i7 < length) {
            int i10 = getDirectory$okio()[length + i7];
            int i11 = getDirectory$okio()[i7];
            byte[] bArr = getSegments$okio()[i7];
            int i12 = (i11 - i9) + i10;
            while (i10 < i12) {
                i8 = (i8 * 31) + bArr[i10];
                i10++;
            }
            i7++;
            i9 = i11;
        }
        setHashCode$okio(i8);
        return i8;
    }

    @Override // okio.ByteString
    public String hex() {
        return toByteString().hex();
    }

    @Override // okio.ByteString
    public ByteString hmac$okio(String algorithm, ByteString key) throws NoSuchAlgorithmException {
        j.e(algorithm, "algorithm");
        j.e(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            int length = getSegments$okio().length;
            int i7 = 0;
            int i8 = 0;
            while (i7 < length) {
                int i9 = getDirectory$okio()[length + i7];
                int i10 = getDirectory$okio()[i7];
                mac.update(getSegments$okio()[i7], i9, i10 - i8);
                i7++;
                i8 = i10;
            }
            byte[] bArrDoFinal = mac.doFinal();
            j.d(bArrDoFinal, "mac.doFinal()");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e8) {
            throw new IllegalArgumentException(e8);
        }
    }

    @Override // okio.ByteString
    public int indexOf(byte[] other, int i7) {
        j.e(other, "other");
        return toByteString().indexOf(other, i7);
    }

    @Override // okio.ByteString
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public byte internalGet$okio(int i7) {
        Util.checkOffsetAndCount(getDirectory$okio()[getSegments$okio().length - 1], i7, 1L);
        int iSegment = SegmentedByteStringKt.segment(this, i7);
        return getSegments$okio()[iSegment][(i7 - (iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1])) + getDirectory$okio()[getSegments$okio().length + iSegment]];
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] other, int i7) {
        j.e(other, "other");
        return toByteString().lastIndexOf(other, i7);
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i7, ByteString other, int i8, int i9) {
        j.e(other, "other");
        if (i7 < 0 || i7 > size() - i9) {
            return false;
        }
        int i10 = i9 + i7;
        int iSegment = SegmentedByteStringKt.segment(this, i7);
        while (i7 < i10) {
            int i11 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i12 = getDirectory$okio()[iSegment] - i11;
            int i13 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i10, i12 + i11) - i7;
            if (!other.rangeEquals(i8, getSegments$okio()[iSegment], i13 + (i7 - i11), iMin)) {
                return false;
            }
            i8 += iMin;
            i7 += iMin;
            iSegment++;
        }
        return true;
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        j.e(charset, "charset");
        return toByteString().string(charset);
    }

    @Override // okio.ByteString
    public ByteString substring(int i7, int i8) {
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(("beginIndex=" + i7 + " < 0").toString());
        }
        if (!(i8 <= size())) {
            throw new IllegalArgumentException(("endIndex=" + i8 + " > length(" + size() + ')').toString());
        }
        int i9 = i8 - i7;
        if (!(i9 >= 0)) {
            throw new IllegalArgumentException(("endIndex=" + i8 + " < beginIndex=" + i7).toString());
        }
        if (i7 == 0 && i8 == size()) {
            return this;
        }
        if (i7 == i8) {
            return ByteString.EMPTY;
        }
        int iSegment = SegmentedByteStringKt.segment(this, i7);
        int iSegment2 = SegmentedByteStringKt.segment(this, i8 - 1);
        byte[][] bArr = (byte[][]) g.f(getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i10 = 0;
            int i11 = iSegment;
            while (true) {
                iArr[i10] = Math.min(getDirectory$okio()[i11] - i7, i9);
                int i12 = i10 + 1;
                iArr[i10 + bArr.length] = getDirectory$okio()[getSegments$okio().length + i11];
                if (i11 == iSegment2) {
                    break;
                }
                i11++;
                i10 = i12;
            }
        }
        int i13 = iSegment != 0 ? getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i7 - i13);
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return toByteString().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return toByteString().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments$okio().length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < length) {
            int i10 = getDirectory$okio()[length + i7];
            int i11 = getDirectory$okio()[i7];
            int i12 = i11 - i8;
            g.c(getSegments$okio()[i7], bArr, i9, i10, i10 + i12);
            i9 += i12;
            i7++;
            i8 = i11;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public String toString() {
        return toByteString().toString();
    }

    @Override // okio.ByteString
    public void write(OutputStream out) throws IOException {
        j.e(out, "out");
        int length = getSegments$okio().length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int i9 = getDirectory$okio()[length + i7];
            int i10 = getDirectory$okio()[i7];
            out.write(getSegments$okio()[i7], i9, i10 - i8);
            i7++;
            i8 = i10;
        }
    }

    @Override // okio.ByteString
    public void write$okio(Buffer buffer, int i7, int i8) {
        j.e(buffer, "buffer");
        int i9 = i8 + i7;
        int iSegment = SegmentedByteStringKt.segment(this, i7);
        while (i7 < i9) {
            int i10 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i11 = getDirectory$okio()[iSegment] - i10;
            int i12 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i9, i11 + i10) - i7;
            int i13 = i12 + (i7 - i10);
            Segment segment = new Segment(getSegments$okio()[iSegment], i13, i13 + iMin, true, false);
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
        buffer.setSize$okio(buffer.size() + ((long) size()));
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i7, byte[] other, int i8, int i9) {
        j.e(other, "other");
        if (i7 < 0 || i7 > size() - i9 || i8 < 0 || i8 > other.length - i9) {
            return false;
        }
        int i10 = i9 + i7;
        int iSegment = SegmentedByteStringKt.segment(this, i7);
        while (i7 < i10) {
            int i11 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i12 = getDirectory$okio()[iSegment] - i11;
            int i13 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i10, i12 + i11) - i7;
            if (!Util.arrayRangeEquals(getSegments$okio()[iSegment], i13 + (i7 - i11), other, i8, iMin)) {
                return false;
            }
            i8 += iMin;
            i7 += iMin;
            iSegment++;
        }
        return true;
    }
}
