package okio;

import h6.g;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.v;
import okhttp3.internal.connection.RealConnection;
import okio.internal.BufferKt;
import v6.d;

/* JADX INFO: loaded from: classes.dex */
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    public Segment head;
    private long size;

    public static final class UnsafeCursor implements Closeable {
        public Buffer buffer;
        public byte[] data;
        public boolean readWrite;
        private Segment segment;
        public long offset = -1;
        public int start = -1;
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!(this.buffer != null)) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.buffer = null;
            this.segment = null;
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final long expandBuffer(int i7) {
            if (!(i7 > 0)) {
                throw new IllegalArgumentException(("minByteCount <= 0: " + i7).toString());
            }
            if (!(i7 <= 8192)) {
                throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i7).toString());
            }
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (!this.readWrite) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString());
            }
            long size = buffer.size();
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i7);
            int i8 = 8192 - segmentWritableSegment$okio.limit;
            segmentWritableSegment$okio.limit = 8192;
            long j7 = i8;
            buffer.setSize$okio(size + j7);
            this.segment = segmentWritableSegment$okio;
            this.offset = size;
            this.data = segmentWritableSegment$okio.data;
            this.start = 8192 - i8;
            this.end = 8192;
            return j7;
        }

        public final int next() {
            long j7 = this.offset;
            Buffer buffer = this.buffer;
            j.c(buffer);
            if (!(j7 != buffer.size())) {
                throw new IllegalStateException("no more bytes".toString());
            }
            long j8 = this.offset;
            return seek(j8 == -1 ? 0L : j8 + ((long) (this.end - this.start)));
        }

        public final long resizeBuffer(long j7) {
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
            long size = buffer.size();
            int i7 = 1;
            if (j7 <= size) {
                if (!(j7 >= 0)) {
                    throw new IllegalArgumentException(("newSize < 0: " + j7).toString());
                }
                long j8 = size - j7;
                while (true) {
                    if (j8 <= 0) {
                        break;
                    }
                    Segment segment = buffer.head;
                    j.c(segment);
                    Segment segment2 = segment.prev;
                    j.c(segment2);
                    int i8 = segment2.limit;
                    long j9 = i8 - segment2.pos;
                    if (j9 > j8) {
                        segment2.limit = i8 - ((int) j8);
                        break;
                    }
                    buffer.head = segment2.pop();
                    SegmentPool.recycle(segment2);
                    j8 -= j9;
                }
                this.segment = null;
                this.offset = j7;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (j7 > size) {
                long j10 = j7 - size;
                boolean z7 = true;
                while (j10 > 0) {
                    Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i7);
                    int iMin = (int) Math.min(j10, 8192 - segmentWritableSegment$okio.limit);
                    int i9 = segmentWritableSegment$okio.limit + iMin;
                    segmentWritableSegment$okio.limit = i9;
                    j10 -= (long) iMin;
                    if (z7) {
                        this.segment = segmentWritableSegment$okio;
                        this.offset = size;
                        this.data = segmentWritableSegment$okio.data;
                        this.start = i9 - iMin;
                        this.end = i9;
                        z7 = false;
                    }
                    i7 = 1;
                }
            }
            buffer.setSize$okio(j7);
            return size;
        }

        public final int seek(long j7) {
            Segment segmentPush;
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (j7 < -1 || j7 > buffer.size()) {
                v vVar = v.f8846a;
                String str = String.format("offset=%s > size=%s", Arrays.copyOf(new Object[]{Long.valueOf(j7), Long.valueOf(buffer.size())}, 2));
                j.d(str, "java.lang.String.format(format, *args)");
                throw new ArrayIndexOutOfBoundsException(str);
            }
            if (j7 == -1 || j7 == buffer.size()) {
                this.segment = null;
                this.offset = j7;
                this.data = null;
                this.start = -1;
                this.end = -1;
                return -1;
            }
            long size = buffer.size();
            Segment segment = buffer.head;
            Segment segment2 = this.segment;
            long j8 = 0;
            if (segment2 != null) {
                long j9 = this.offset;
                int i7 = this.start;
                j.c(segment2);
                long j10 = j9 - ((long) (i7 - segment2.pos));
                if (j10 > j7) {
                    segmentPush = segment;
                    segment = this.segment;
                    size = j10;
                } else {
                    segmentPush = this.segment;
                    j8 = j10;
                }
            } else {
                segmentPush = segment;
            }
            if (size - j7 > j7 - j8) {
                while (true) {
                    j.c(segmentPush);
                    int i8 = segmentPush.limit;
                    int i9 = segmentPush.pos;
                    if (j7 < ((long) (i8 - i9)) + j8) {
                        break;
                    }
                    j8 += (long) (i8 - i9);
                    segmentPush = segmentPush.next;
                }
            } else {
                while (size > j7) {
                    j.c(segment);
                    segment = segment.prev;
                    j.c(segment);
                    size -= (long) (segment.limit - segment.pos);
                }
                j8 = size;
                segmentPush = segment;
            }
            if (this.readWrite) {
                j.c(segmentPush);
                if (segmentPush.shared) {
                    Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                    if (buffer.head == segmentPush) {
                        buffer.head = segmentUnsharedCopy;
                    }
                    segmentPush = segmentPush.push(segmentUnsharedCopy);
                    Segment segment3 = segmentPush.prev;
                    j.c(segment3);
                    segment3.pop();
                }
            }
            this.segment = segmentPush;
            this.offset = j7;
            j.c(segmentPush);
            this.data = segmentPush.data;
            int i10 = segmentPush.pos + ((int) (j7 - j8));
            this.start = i10;
            int i11 = segmentPush.limit;
            this.end = i11;
            return i11 - i10;
        }
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j7 = 0;
        }
        return buffer.copyTo(buffer2, j7);
    }

    private final ByteString digest(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        Segment segment = this.head;
        if (segment != null) {
            byte[] bArr = segment.data;
            int i7 = segment.pos;
            messageDigest.update(bArr, i7, segment.limit - i7);
            Segment segment2 = segment.next;
            j.c(segment2);
            while (segment2 != segment) {
                byte[] bArr2 = segment2.data;
                int i8 = segment2.pos;
                messageDigest.update(bArr2, i8, segment2.limit - i8);
                segment2 = segment2.next;
                j.c(segment2);
            }
        }
        byte[] bArrDigest = messageDigest.digest();
        j.d(bArrDigest, "messageDigest.digest()");
        return new ByteString(bArrDigest);
    }

    private final ByteString hmac(String str, ByteString byteString) throws NoSuchAlgorithmException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.internalArray$okio(), str));
            Segment segment = this.head;
            if (segment != null) {
                byte[] bArr = segment.data;
                int i7 = segment.pos;
                mac.update(bArr, i7, segment.limit - i7);
                Segment segment2 = segment.next;
                j.c(segment2);
                while (segment2 != segment) {
                    byte[] bArr2 = segment2.data;
                    int i8 = segment2.pos;
                    mac.update(bArr2, i8, segment2.limit - i8);
                    segment2 = segment2.next;
                    j.c(segment2);
                }
            }
            byte[] bArrDoFinal = mac.doFinal();
            j.d(bArrDoFinal, "mac.doFinal()");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e8) {
            throw new IllegalArgumentException(e8);
        }
    }

    public static /* synthetic */ UnsafeCursor readAndWriteUnsafe$default(Buffer buffer, UnsafeCursor unsafeCursor, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            unsafeCursor = new UnsafeCursor();
        }
        return buffer.readAndWriteUnsafe(unsafeCursor);
    }

    public static /* synthetic */ UnsafeCursor readUnsafe$default(Buffer buffer, UnsafeCursor unsafeCursor, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            unsafeCursor = new UnsafeCursor();
        }
        return buffer.readUnsafe(unsafeCursor);
    }

    public static /* synthetic */ Buffer writeTo$default(Buffer buffer, OutputStream outputStream, long j7, int i7, Object obj) throws IOException {
        if ((i7 & 2) != 0) {
            j7 = buffer.size;
        }
        return buffer.writeTo(outputStream, j7);
    }

    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m146deprecated_getByte(long j7) {
        return getByte(j7);
    }

    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final long m147deprecated_size() {
        return this.size;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer buffer() {
        return this;
    }

    public final void clear() throws EOFException {
        skip(size());
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final long completeSegmentByteCount() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = this.head;
        j.c(segment);
        Segment segment2 = segment.prev;
        j.c(segment2);
        int i7 = segment2.limit;
        if (i7 < 8192 && segment2.owner) {
            size -= (long) (i7 - segment2.pos);
        }
        return size;
    }

    public final Buffer copy() {
        Buffer buffer = new Buffer();
        if (size() != 0) {
            Segment segment = this.head;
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
            buffer.setSize$okio(size());
        }
        return buffer;
    }

    public final Buffer copyTo(OutputStream outputStream) throws IOException {
        return copyTo$default(this, outputStream, 0L, 0L, 6, (Object) null);
    }

    @Override // okio.BufferedSink
    public Buffer emit() {
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer emitCompleteSegments() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Buffer) {
            Buffer buffer = (Buffer) obj;
            if (size() == buffer.size()) {
                if (size() == 0) {
                    return true;
                }
                Segment segment = this.head;
                j.c(segment);
                Segment segment2 = buffer.head;
                j.c(segment2);
                int i7 = segment.pos;
                int i8 = segment2.pos;
                long j7 = 0;
                while (j7 < size()) {
                    long jMin = Math.min(segment.limit - i7, segment2.limit - i8);
                    long j8 = 0;
                    while (j8 < jMin) {
                        int i9 = i7 + 1;
                        int i10 = i8 + 1;
                        if (segment.data[i7] == segment2.data[i8]) {
                            j8++;
                            i7 = i9;
                            i8 = i10;
                        }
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
        }
        return false;
    }

    @Override // okio.BufferedSource
    public boolean exhausted() {
        return this.size == 0;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer getBuffer() {
        return this;
    }

    public final byte getByte(long j7) {
        Util.checkOffsetAndCount(size(), j7, 1L);
        Segment segment = this.head;
        if (segment == null) {
            j.c(null);
            throw null;
        }
        if (size() - j7 < j7) {
            long size = size();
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

    public int hashCode() {
        Segment segment = this.head;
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
        } while (segment != this.head);
        return i7;
    }

    public final ByteString hmacSha1(ByteString key) {
        j.e(key, "key");
        return hmac("HmacSHA1", key);
    }

    public final ByteString hmacSha256(ByteString key) {
        j.e(key, "key");
        return hmac("HmacSHA256", key);
    }

    public final ByteString hmacSha512(ByteString key) {
        j.e(key, "key");
        return hmac("HmacSHA512", key);
    }

    @Override // okio.BufferedSource
    public long indexOf(byte b8) {
        return indexOf(b8, 0L, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long indexOfElement(ByteString targetBytes) {
        j.e(targetBytes, "targetBytes");
        return indexOfElement(targetBytes, 0L);
    }

    @Override // okio.BufferedSource
    public InputStream inputStream() {
        return new InputStream() { // from class: okio.Buffer.inputStream.1
            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(Buffer.this.size(), Integer.MAX_VALUE);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                if (Buffer.this.size() > 0) {
                    return Buffer.this.readByte() & 255;
                }
                return -1;
            }

            public String toString() {
                return Buffer.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public int read(byte[] sink, int i7, int i8) {
                j.e(sink, "sink");
                return Buffer.this.read(sink, i7, i8);
            }
        };
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final ByteString md5() {
        return digest("MD5");
    }

    @Override // okio.BufferedSink
    public OutputStream outputStream() {
        return new OutputStream() { // from class: okio.Buffer.outputStream.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            public String toString() {
                return Buffer.this + ".outputStream()";
            }

            @Override // java.io.OutputStream
            public void write(int i7) {
                Buffer.this.writeByte(i7);
            }

            @Override // java.io.OutputStream
            public void write(byte[] data, int i7, int i8) {
                j.e(data, "data");
                Buffer.this.write(data, i7, i8);
            }
        };
    }

    @Override // okio.BufferedSource
    public BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public boolean rangeEquals(long j7, ByteString bytes) {
        j.e(bytes, "bytes");
        return rangeEquals(j7, bytes, 0, bytes.size());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) throws IOException {
        j.e(sink, "sink");
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), segment.limit - segment.pos);
        sink.put(segment.data, segment.pos, iMin);
        int i7 = segment.pos + iMin;
        segment.pos = i7;
        this.size -= (long) iMin;
        if (i7 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public long readAll(Sink sink) throws IOException {
        j.e(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    public final UnsafeCursor readAndWriteUnsafe() {
        return readAndWriteUnsafe$default(this, null, 1, null);
    }

    @Override // okio.BufferedSource
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        Segment segment = this.head;
        j.c(segment);
        int i7 = segment.pos;
        int i8 = segment.limit;
        int i9 = i7 + 1;
        byte b8 = segment.data[i7];
        setSize$okio(size() - 1);
        if (i9 == i8) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i9;
        }
        return b8;
    }

    @Override // okio.BufferedSource
    public byte[] readByteArray() {
        return readByteArray(size());
    }

    @Override // okio.BufferedSource
    public ByteString readByteString() {
        return readByteString(size());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3 A[EDGE_INSN: B:48:0x00b3->B:38:0x00b3 BREAK  A[LOOP:0: B:5:0x0011->B:50:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readDecimalLong() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lc1
            r0 = 0
            r4 = -7
            r1 = r0
            r5 = r4
            r3 = r2
            r2 = r1
        L11:
            okio.Segment r7 = r15.head
            kotlin.jvm.internal.j.c(r7)
            byte[] r8 = r7.data
            int r9 = r7.pos
            int r10 = r7.limit
        L1c:
            if (r9 >= r10) goto L9f
            r11 = r8[r9]
            r12 = 48
            byte r12 = (byte) r12
            if (r11 < r12) goto L6f
            r13 = 57
            byte r13 = (byte) r13
            if (r11 > r13) goto L6f
            int r12 = r12 - r11
            r13 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r13 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r13 < 0) goto L42
            if (r13 != 0) goto L3c
            long r13 = (long) r12
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 >= 0) goto L3c
            goto L42
        L3c:
            r13 = 10
            long r3 = r3 * r13
            long r11 = (long) r12
            long r3 = r3 + r11
            goto L7b
        L42:
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            okio.Buffer r0 = r0.writeDecimalLong(r3)
            okio.Buffer r0 = r0.writeByte(r11)
            if (r1 != 0) goto L54
            r0.readByte()
        L54:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.readUtf8()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6f:
            r12 = 45
            byte r12 = (byte) r12
            r13 = 1
            if (r11 != r12) goto L80
            if (r0 != 0) goto L80
            r11 = 1
            long r5 = r5 - r11
            r1 = r13
        L7b:
            int r9 = r9 + 1
            int r0 = r0 + 1
            goto L1c
        L80:
            if (r0 == 0) goto L84
            r2 = r13
            goto L9f
        L84:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9] or '-' character but was 0x"
            r1.append(r2)
            java.lang.String r2 = okio.Util.toHexString(r11)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L9f:
            if (r9 != r10) goto Lab
            okio.Segment r8 = r7.pop()
            r15.head = r8
            okio.SegmentPool.recycle(r7)
            goto Lad
        Lab:
            r7.pos = r9
        Lad:
            if (r2 != 0) goto Lb3
            okio.Segment r7 = r15.head
            if (r7 != 0) goto L11
        Lb3:
            long r5 = r15.size()
            long r7 = (long) r0
            long r5 = r5 - r7
            r15.setSize$okio(r5)
            if (r1 == 0) goto Lbf
            goto Lc0
        Lbf:
            long r3 = -r3
        Lc0:
            return r3
        Lc1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.readDecimalLong():long");
    }

    public final Buffer readFrom(InputStream input) throws IOException {
        j.e(input, "input");
        readFrom(input, Long.MAX_VALUE, true);
        return this;
    }

    @Override // okio.BufferedSource
    public void readFully(Buffer sink, long j7) throws EOFException {
        j.e(sink, "sink");
        if (size() >= j7) {
            sink.write(this, j7);
        } else {
            sink.write(this, size());
            throw new EOFException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae A[EDGE_INSN: B:43:0x00ae->B:37:0x00ae BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readHexadecimalUnsignedLong() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb8
            r0 = 0
            r1 = r0
            r4 = r2
        Ld:
            okio.Segment r6 = r14.head
            kotlin.jvm.internal.j.c(r6)
            byte[] r7 = r6.data
            int r8 = r6.pos
            int r9 = r6.limit
        L18:
            if (r8 >= r9) goto L9a
            r10 = r7[r8]
            r11 = 48
            byte r11 = (byte) r11
            if (r10 < r11) goto L29
            r12 = 57
            byte r12 = (byte) r12
            if (r10 > r12) goto L29
            int r11 = r10 - r11
            goto L43
        L29:
            r11 = 97
            byte r11 = (byte) r11
            if (r10 < r11) goto L38
            r12 = 102(0x66, float:1.43E-43)
            byte r12 = (byte) r12
            if (r10 > r12) goto L38
        L33:
            int r11 = r10 - r11
            int r11 = r11 + 10
            goto L43
        L38:
            r11 = 65
            byte r11 = (byte) r11
            if (r10 < r11) goto L7b
            r12 = 70
            byte r12 = (byte) r12
            if (r10 > r12) goto L7b
            goto L33
        L43:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L53
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L53:
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            okio.Buffer r0 = r0.writeHexadecimalUnsignedLong(r4)
            okio.Buffer r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.readUtf8()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L7b:
            if (r0 == 0) goto L7f
            r1 = 1
            goto L9a
        L7f:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = okio.Util.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L9a:
            if (r8 != r9) goto La6
            okio.Segment r7 = r6.pop()
            r14.head = r7
            okio.SegmentPool.recycle(r6)
            goto La8
        La6:
            r6.pos = r8
        La8:
            if (r1 != 0) goto Lae
            okio.Segment r6 = r14.head
            if (r6 != 0) goto Ld
        Lae:
            long r1 = r14.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.setSize$okio(r1)
            return r4
        Lb8:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.readHexadecimalUnsignedLong():long");
    }

    @Override // okio.BufferedSource
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        Segment segment = this.head;
        j.c(segment);
        int i7 = segment.pos;
        int i8 = segment.limit;
        if (i8 - i7 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = segment.data;
        int i9 = i7 + 3;
        int i10 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 2] & 255) << 8);
        int i11 = i7 + 4;
        int i12 = (bArr[i9] & 255) | i10;
        setSize$okio(size() - 4);
        if (i11 == i8) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i11;
        }
        return i12;
    }

    @Override // okio.BufferedSource
    public int readIntLe() throws EOFException {
        return Util.reverseBytes(readInt());
    }

    @Override // okio.BufferedSource
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        Segment segment = this.head;
        j.c(segment);
        int i7 = segment.pos;
        int i8 = segment.limit;
        if (i8 - i7 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = segment.data;
        int i9 = i7 + 7;
        long j7 = ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
        int i10 = i7 + 8;
        long j8 = j7 | (((long) bArr[i9]) & 255);
        setSize$okio(size() - 8);
        if (i10 == i8) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i10;
        }
        return j8;
    }

    @Override // okio.BufferedSource
    public long readLongLe() throws EOFException {
        return Util.reverseBytes(readLong());
    }

    @Override // okio.BufferedSource
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        Segment segment = this.head;
        j.c(segment);
        int i7 = segment.pos;
        int i8 = segment.limit;
        if (i8 - i7 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = segment.data;
        int i9 = i7 + 1;
        int i10 = (bArr[i7] & 255) << 8;
        int i11 = i7 + 2;
        int i12 = (bArr[i9] & 255) | i10;
        setSize$okio(size() - 2);
        if (i11 == i8) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i11;
        }
        return (short) i12;
    }

    @Override // okio.BufferedSource
    public short readShortLe() throws EOFException {
        return Util.reverseBytes(readShort());
    }

    @Override // okio.BufferedSource
    public String readString(Charset charset) {
        j.e(charset, "charset");
        return readString(this.size, charset);
    }

    public final UnsafeCursor readUnsafe() {
        return readUnsafe$default(this, null, 1, null);
    }

    @Override // okio.BufferedSource
    public String readUtf8() {
        return readString(this.size, d.f12503b);
    }

    @Override // okio.BufferedSource
    public int readUtf8CodePoint() throws EOFException {
        int i7;
        int i8;
        int i9;
        if (size() == 0) {
            throw new EOFException();
        }
        byte b8 = getByte(0L);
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
                skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i7 = b8 & 7;
            i8 = 4;
            i9 = 65536;
        }
        long j7 = i8;
        if (size() < j7) {
            throw new EOFException("size < " + i8 + ": " + size() + " (to read code point prefixed 0x" + Util.toHexString(b8) + ')');
        }
        for (int i10 = 1; i10 < i8; i10++) {
            long j8 = i10;
            byte b9 = getByte(j8);
            if ((b9 & 192) != 128) {
                skip(j8);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i7 = (i7 << 6) | (b9 & Utf8.REPLACEMENT_BYTE);
        }
        skip(j7);
        return i7 > 1114111 ? Utf8.REPLACEMENT_CODE_POINT : ((55296 <= i7 && 57343 >= i7) || i7 < i9) ? Utf8.REPLACEMENT_CODE_POINT : i7;
    }

    @Override // okio.BufferedSource
    public String readUtf8Line() throws EOFException {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return BufferKt.readUtf8Line(this, jIndexOf);
        }
        if (size() != 0) {
            return readUtf8(size());
        }
        return null;
    }

    @Override // okio.BufferedSource
    public String readUtf8LineStrict() throws EOFException {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public boolean request(long j7) {
        return this.size >= j7;
    }

    @Override // okio.BufferedSource
    public void require(long j7) throws EOFException {
        if (this.size < j7) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public int select(Options options) throws EOFException {
        j.e(options, "options");
        int iSelectPrefix$default = BufferKt.selectPrefix$default(this, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public final void setSize$okio(long j7) {
        this.size = j7;
    }

    public final ByteString sha1() {
        return digest("SHA-1");
    }

    public final ByteString sha256() {
        return digest("SHA-256");
    }

    public final ByteString sha512() {
        return digest("SHA-512");
    }

    public final long size() {
        return this.size;
    }

    @Override // okio.BufferedSource
    public void skip(long j7) throws EOFException {
        while (j7 > 0) {
            Segment segment = this.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j7, segment.limit - segment.pos);
            long j8 = iMin;
            setSize$okio(size() - j8);
            j7 -= j8;
            int i7 = segment.pos + iMin;
            segment.pos = i7;
            if (i7 == segment.limit) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public final ByteString snapshot() {
        if (size() <= ((long) Integer.MAX_VALUE)) {
            return snapshot((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // okio.Source
    public Timeout timeout() {
        return Timeout.NONE;
    }

    public String toString() {
        return snapshot().toString();
    }

    public final Segment writableSegment$okio(int i7) {
        if (!(i7 >= 1 && i7 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        Segment segment = this.head;
        if (segment != null) {
            j.c(segment);
            Segment segment2 = segment.prev;
            j.c(segment2);
            return (segment2.limit + i7 > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        this.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    @Override // okio.BufferedSink
    public long writeAll(Source source) throws IOException {
        j.e(source, "source");
        long j7 = 0;
        while (true) {
            long j8 = source.read(this, 8192);
            if (j8 == -1) {
                return j7;
            }
            j7 += j8;
        }
    }

    public final Buffer writeTo(OutputStream outputStream) throws IOException {
        return writeTo$default(this, outputStream, 0L, 2, null);
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j7, long j8, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j7 = 0;
        }
        return buffer.copyTo(buffer2, j7, j8);
    }

    public Buffer clone() {
        return copy();
    }

    public final Buffer copyTo(OutputStream outputStream, long j7) throws IOException {
        return copyTo$default(this, outputStream, j7, 0L, 4, (Object) null);
    }

    @Override // okio.BufferedSource
    public long indexOf(byte b8, long j7) {
        return indexOf(b8, j7, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long indexOfElement(ByteString targetBytes, long j7) {
        int i7;
        int i8;
        j.e(targetBytes, "targetBytes");
        long size = 0;
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j7).toString());
        }
        Segment segment = this.head;
        if (segment == null) {
            return -1L;
        }
        if (size() - j7 < j7) {
            size = size();
            while (size > j7) {
                segment = segment.prev;
                j.c(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            if (targetBytes.size() == 2) {
                byte b8 = targetBytes.getByte(0);
                byte b9 = targetBytes.getByte(1);
                while (size < size()) {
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
                return -1L;
            }
            byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
            while (size < size()) {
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
            while (size < size()) {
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
            return -1L;
        }
        byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
        while (size < size()) {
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
        return -1L;
        return ((long) (i7 - i8)) + size;
    }

    @Override // okio.BufferedSource
    public boolean rangeEquals(long j7, ByteString bytes, int i7, int i8) {
        j.e(bytes, "bytes");
        if (j7 < 0 || i7 < 0 || i8 < 0 || size() - j7 < i8 || bytes.size() - i7 < i8) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (getByte(((long) i9) + j7) != bytes.getByte(i7 + i9)) {
                return false;
            }
        }
        return true;
    }

    public final UnsafeCursor readAndWriteUnsafe(UnsafeCursor unsafeCursor) {
        j.e(unsafeCursor, "unsafeCursor");
        if (!(unsafeCursor.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor.buffer = this;
        unsafeCursor.readWrite = true;
        return unsafeCursor;
    }

    @Override // okio.BufferedSource
    public byte[] readByteArray(long j7) throws EOFException {
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (size() < j7) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j7];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.BufferedSource
    public ByteString readByteString(long j7) throws EOFException {
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (size() < j7) {
            throw new EOFException();
        }
        if (j7 < 4096) {
            return new ByteString(readByteArray(j7));
        }
        ByteString byteStringSnapshot = snapshot((int) j7);
        skip(j7);
        return byteStringSnapshot;
    }

    public final Buffer readFrom(InputStream input, long j7) throws IOException {
        j.e(input, "input");
        if (j7 >= 0) {
            readFrom(input, j7, false);
            return this;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
    }

    @Override // okio.BufferedSource
    public String readString(long j7, Charset charset) throws EOFException {
        j.e(charset, "charset");
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (this.size < j7) {
            throw new EOFException();
        }
        if (j7 == 0) {
            return "";
        }
        Segment segment = this.head;
        j.c(segment);
        int i7 = segment.pos;
        if (((long) i7) + j7 > segment.limit) {
            return new String(readByteArray(j7), charset);
        }
        int i8 = (int) j7;
        String str = new String(segment.data, i7, i8, charset);
        int i9 = segment.pos + i8;
        segment.pos = i9;
        this.size -= j7;
        if (i9 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return str;
    }

    public final UnsafeCursor readUnsafe(UnsafeCursor unsafeCursor) {
        j.e(unsafeCursor, "unsafeCursor");
        if (!(unsafeCursor.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor.buffer = this;
        unsafeCursor.readWrite = false;
        return unsafeCursor;
    }

    @Override // okio.BufferedSource
    public String readUtf8(long j7) throws EOFException {
        return readString(j7, d.f12503b);
    }

    @Override // okio.BufferedSource
    public String readUtf8LineStrict(long j7) throws EOFException {
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j7).toString());
        }
        long j8 = j7 != Long.MAX_VALUE ? j7 + 1 : Long.MAX_VALUE;
        byte b8 = (byte) 10;
        long jIndexOf = indexOf(b8, 0L, j8);
        if (jIndexOf != -1) {
            return BufferKt.readUtf8Line(this, jIndexOf);
        }
        if (j8 < size() && getByte(j8 - 1) == ((byte) 13) && getByte(j8) == b8) {
            return BufferKt.readUtf8Line(this, j8);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j7) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // okio.BufferedSink
    public Buffer writeByte(int i7) {
        Segment segmentWritableSegment$okio = writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i8 + 1;
        bArr[i8] = (byte) i7;
        setSize$okio(size() + 1);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeDecimalLong(long j7) {
        boolean z7;
        if (j7 == 0) {
            return writeByte(48);
        }
        int i7 = 1;
        if (j7 < 0) {
            j7 = -j7;
            if (j7 < 0) {
                return writeUtf8("-9223372036854775808");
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
        Segment segmentWritableSegment$okio = writableSegment$okio(i7);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit + i7;
        while (j7 != 0) {
            long j8 = 10;
            i8--;
            bArr[i8] = BufferKt.getHEX_DIGIT_BYTES()[(int) (j7 % j8)];
            j7 /= j8;
        }
        if (z7) {
            bArr[i8 - 1] = (byte) 45;
        }
        segmentWritableSegment$okio.limit += i7;
        setSize$okio(size() + ((long) i7));
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeHexadecimalUnsignedLong(long j7) {
        if (j7 == 0) {
            return writeByte(48);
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
        Segment segmentWritableSegment$okio = writableSegment$okio(i7);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit;
        for (int i9 = (i8 + i7) - 1; i9 >= i8; i9--) {
            bArr[i9] = BufferKt.getHEX_DIGIT_BYTES()[(int) (15 & j7)];
            j7 >>>= 4;
        }
        segmentWritableSegment$okio.limit += i7;
        setSize$okio(size() + ((long) i7));
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeInt(int i7) {
        Segment segmentWritableSegment$okio = writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit;
        bArr[i8] = (byte) ((i7 >>> 24) & 255);
        bArr[i8 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i8 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 3] = (byte) (i7 & 255);
        segmentWritableSegment$okio.limit = i8 + 4;
        setSize$okio(size() + 4);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeIntLe(int i7) {
        return writeInt(Util.reverseBytes(i7));
    }

    @Override // okio.BufferedSink
    public Buffer writeLong(long j7) {
        Segment segmentWritableSegment$okio = writableSegment$okio(8);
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
        setSize$okio(size() + 8);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeLongLe(long j7) {
        return writeLong(Util.reverseBytes(j7));
    }

    @Override // okio.BufferedSink
    public Buffer writeShort(int i7) {
        Segment segmentWritableSegment$okio = writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i8 = segmentWritableSegment$okio.limit;
        bArr[i8] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 1] = (byte) (i7 & 255);
        segmentWritableSegment$okio.limit = i8 + 2;
        setSize$okio(size() + 2);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeShortLe(int i7) {
        return writeShort((int) Util.reverseBytes((short) i7));
    }

    public final Buffer writeTo(OutputStream out, long j7) throws IOException {
        j.e(out, "out");
        Util.checkOffsetAndCount(this.size, 0L, j7);
        Segment segment = this.head;
        while (j7 > 0) {
            j.c(segment);
            int iMin = (int) Math.min(j7, segment.limit - segment.pos);
            out.write(segment.data, segment.pos, iMin);
            int i7 = segment.pos + iMin;
            segment.pos = i7;
            long j8 = iMin;
            this.size -= j8;
            j7 -= j8;
            if (i7 == segment.limit) {
                Segment segmentPop = segment.pop();
                this.head = segmentPop;
                SegmentPool.recycle(segment);
                segment = segmentPop;
            }
        }
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeUtf8CodePoint(int i7) {
        if (i7 < 128) {
            writeByte(i7);
        } else if (i7 < 2048) {
            Segment segmentWritableSegment$okio = writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i8 = segmentWritableSegment$okio.limit;
            bArr[i8] = (byte) ((i7 >> 6) | 192);
            bArr[i8 + 1] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio.limit = i8 + 2;
            setSize$okio(size() + 2);
        } else if (55296 <= i7 && 57343 >= i7) {
            writeByte(63);
        } else if (i7 < 65536) {
            Segment segmentWritableSegment$okio2 = writableSegment$okio(3);
            byte[] bArr2 = segmentWritableSegment$okio2.data;
            int i9 = segmentWritableSegment$okio2.limit;
            bArr2[i9] = (byte) ((i7 >> 12) | 224);
            bArr2[i9 + 1] = (byte) (((i7 >> 6) & 63) | 128);
            bArr2[i9 + 2] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio2.limit = i9 + 3;
            setSize$okio(size() + 3);
        } else {
            if (i7 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + Util.toHexString(i7));
            }
            Segment segmentWritableSegment$okio3 = writableSegment$okio(4);
            byte[] bArr3 = segmentWritableSegment$okio3.data;
            int i10 = segmentWritableSegment$okio3.limit;
            bArr3[i10] = (byte) ((i7 >> 18) | 240);
            bArr3[i10 + 1] = (byte) (((i7 >> 12) & 63) | 128);
            bArr3[i10 + 2] = (byte) (((i7 >> 6) & 63) | 128);
            bArr3[i10 + 3] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio3.limit = i10 + 4;
            setSize$okio(size() + 4);
        }
        return this;
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, OutputStream outputStream, long j7, long j8, int i7, Object obj) throws IOException {
        if ((i7 & 2) != 0) {
            j7 = 0;
        }
        long j9 = j7;
        if ((i7 & 4) != 0) {
            j8 = buffer.size - j9;
        }
        return buffer.copyTo(outputStream, j9, j8);
    }

    public final Buffer copyTo(OutputStream out, long j7, long j8) throws IOException {
        j.e(out, "out");
        Util.checkOffsetAndCount(this.size, j7, j8);
        if (j8 == 0) {
            return this;
        }
        Segment segment = this.head;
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
            int i9 = (int) (((long) segment.pos) + j7);
            int iMin = (int) Math.min(segment.limit - i9, j8);
            out.write(segment.data, i9, iMin);
            j8 -= (long) iMin;
            segment = segment.next;
            j7 = 0;
        }
        return this;
    }

    @Override // okio.BufferedSource
    public long indexOf(ByteString bytes) throws IOException {
        j.e(bytes, "bytes");
        return indexOf(bytes, 0L);
    }

    @Override // okio.BufferedSink
    public Buffer writeString(String string, Charset charset) {
        j.e(string, "string");
        j.e(charset, "charset");
        return writeString(string, 0, string.length(), charset);
    }

    @Override // okio.BufferedSink
    public Buffer writeUtf8(String string) {
        j.e(string, "string");
        return writeUtf8(string, 0, string.length());
    }

    private final void readFrom(InputStream inputStream, long j7, boolean z7) throws IOException {
        while (true) {
            if (j7 <= 0 && !z7) {
                return;
            }
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int i7 = inputStream.read(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, (int) Math.min(j7, 8192 - segmentWritableSegment$okio.limit));
            if (i7 == -1) {
                if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
                    this.head = segmentWritableSegment$okio.pop();
                    SegmentPool.recycle(segmentWritableSegment$okio);
                }
                if (!z7) {
                    throw new EOFException();
                }
                return;
            }
            segmentWritableSegment$okio.limit += i7;
            long j8 = i7;
            this.size += j8;
            j7 -= j8;
        }
    }

    @Override // okio.BufferedSource
    public long indexOf(byte b8, long j7, long j8) {
        Segment segment;
        int i7;
        long size = 0;
        if (!(0 <= j7 && j8 >= j7)) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j7 + " toIndex=" + j8).toString());
        }
        if (j8 > size()) {
            j8 = size();
        }
        if (j7 == j8 || (segment = this.head) == null) {
            return -1L;
        }
        if (size() - j7 < j7) {
            size = size();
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

    public final ByteString snapshot(int i7) {
        if (i7 == 0) {
            return ByteString.EMPTY;
        }
        Util.checkOffsetAndCount(size(), 0L, i7);
        Segment segment = this.head;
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
        Segment segment2 = this.head;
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

    @Override // okio.BufferedSink
    public Buffer writeString(String string, int i7, int i8, Charset charset) {
        j.e(string, "string");
        j.e(charset, "charset");
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i7).toString());
        }
        if (i8 >= i7) {
            if (i8 <= string.length()) {
                if (j.a(charset, d.f12503b)) {
                    return writeUtf8(string, i7, i8);
                }
                String strSubstring = string.substring(i7, i8);
                j.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (strSubstring != null) {
                    byte[] bytes = strSubstring.getBytes(charset);
                    j.d(bytes, "(this as java.lang.String).getBytes(charset)");
                    return write(bytes, 0, bytes.length);
                }
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            throw new IllegalArgumentException(("endIndex > string.length: " + i8 + " > " + string.length()).toString());
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i8 + " < " + i7).toString());
    }

    @Override // okio.BufferedSink
    public Buffer writeUtf8(String string, int i7, int i8) {
        j.e(string, "string");
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i7).toString());
        }
        if (i8 >= i7) {
            if (!(i8 <= string.length())) {
                throw new IllegalArgumentException(("endIndex > string.length: " + i8 + " > " + string.length()).toString());
            }
            while (i7 < i8) {
                char cCharAt = string.charAt(i7);
                if (cCharAt < 128) {
                    Segment segmentWritableSegment$okio = writableSegment$okio(1);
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
                    setSize$okio(size() + ((long) i12));
                    i7 = i10;
                } else {
                    if (cCharAt < 2048) {
                        Segment segmentWritableSegment$okio2 = writableSegment$okio(2);
                        byte[] bArr2 = segmentWritableSegment$okio2.data;
                        int i13 = segmentWritableSegment$okio2.limit;
                        bArr2[i13] = (byte) ((cCharAt >> 6) | 192);
                        bArr2[i13 + 1] = (byte) ((cCharAt & '?') | 128);
                        segmentWritableSegment$okio2.limit = i13 + 2;
                        setSize$okio(size() + 2);
                    } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                        int i14 = i7 + 1;
                        char cCharAt3 = i14 < i8 ? string.charAt(i14) : (char) 0;
                        if (cCharAt <= 56319 && 56320 <= cCharAt3 && 57343 >= cCharAt3) {
                            int i15 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                            Segment segmentWritableSegment$okio3 = writableSegment$okio(4);
                            byte[] bArr3 = segmentWritableSegment$okio3.data;
                            int i16 = segmentWritableSegment$okio3.limit;
                            bArr3[i16] = (byte) ((i15 >> 18) | 240);
                            bArr3[i16 + 1] = (byte) (((i15 >> 12) & 63) | 128);
                            bArr3[i16 + 2] = (byte) (((i15 >> 6) & 63) | 128);
                            bArr3[i16 + 3] = (byte) ((i15 & 63) | 128);
                            segmentWritableSegment$okio3.limit = i16 + 4;
                            setSize$okio(size() + 4);
                            i7 += 2;
                        } else {
                            writeByte(63);
                            i7 = i14;
                        }
                    } else {
                        Segment segmentWritableSegment$okio4 = writableSegment$okio(3);
                        byte[] bArr4 = segmentWritableSegment$okio4.data;
                        int i17 = segmentWritableSegment$okio4.limit;
                        bArr4[i17] = (byte) ((cCharAt >> '\f') | 224);
                        bArr4[i17 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                        bArr4[i17 + 2] = (byte) ((cCharAt & '?') | 128);
                        segmentWritableSegment$okio4.limit = i17 + 3;
                        setSize$okio(size() + 3);
                    }
                    i7++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i8 + " < " + i7).toString());
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] sink) throws EOFException {
        j.e(sink, "sink");
        int i7 = 0;
        while (i7 < sink.length) {
            int i8 = read(sink, i7, sink.length - i7);
            if (i8 == -1) {
                throw new EOFException();
            }
            i7 += i8;
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) throws IOException {
        j.e(source, "source");
        int iRemaining = source.remaining();
        int i7 = iRemaining;
        while (i7 > 0) {
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i7, 8192 - segmentWritableSegment$okio.limit);
            source.get(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, iMin);
            i7 -= iMin;
            segmentWritableSegment$okio.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.BufferedSource
    public int read(byte[] sink) {
        j.e(sink, "sink");
        return read(sink, 0, sink.length);
    }

    @Override // okio.BufferedSource
    public int read(byte[] sink, int i7, int i8) {
        j.e(sink, "sink");
        Util.checkOffsetAndCount(sink.length, i7, i8);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i8, segment.limit - segment.pos);
        byte[] bArr = segment.data;
        int i9 = segment.pos;
        g.c(bArr, sink, i7, i9, i9 + iMin);
        segment.pos += iMin;
        setSize$okio(size() - ((long) iMin));
        if (segment.pos != segment.limit) {
            return iMin;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return iMin;
    }

    public final Buffer copyTo(Buffer out, long j7) {
        j.e(out, "out");
        return copyTo(out, j7, this.size - j7);
    }

    @Override // okio.BufferedSink
    public Buffer write(ByteString byteString) {
        j.e(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    public final Buffer copyTo(Buffer out, long j7, long j8) {
        j.e(out, "out");
        Util.checkOffsetAndCount(size(), j7, j8);
        if (j8 != 0) {
            out.setSize$okio(out.size() + j8);
            Segment segment = this.head;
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
        }
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer write(ByteString byteString, int i7, int i8) {
        j.e(byteString, "byteString");
        byteString.write$okio(this, i7, i8);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer write(byte[] source) {
        j.e(source, "source");
        return write(source, 0, source.length);
    }

    @Override // okio.BufferedSink
    public Buffer write(byte[] source, int i7, int i8) {
        j.e(source, "source");
        long j7 = i8;
        Util.checkOffsetAndCount(source.length, i7, j7);
        int i9 = i8 + i7;
        while (i7 < i9) {
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i9 - i7, 8192 - segmentWritableSegment$okio.limit);
            int i10 = i7 + iMin;
            g.c(source, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i7, i10);
            segmentWritableSegment$okio.limit += iMin;
            i7 = i10;
        }
        setSize$okio(size() + j7);
        return this;
    }

    @Override // okio.Source
    public long read(Buffer sink, long j7) {
        j.e(sink, "sink");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j7 > size()) {
            j7 = size();
        }
        sink.write(this, j7);
        return j7;
    }

    @Override // okio.BufferedSink
    public Buffer write(Source source, long j7) throws IOException {
        j.e(source, "source");
        while (j7 > 0) {
            long j8 = source.read(this, j7);
            if (j8 == -1) {
                throw new EOFException();
            }
            j7 -= j8;
        }
        return this;
    }

    @Override // okio.BufferedSource
    public long indexOf(ByteString bytes, long j7) throws IOException {
        long j8 = j7;
        j.e(bytes, "bytes");
        if (!(bytes.size() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        long j9 = 0;
        if (j8 >= 0) {
            Segment segment = this.head;
            if (segment != null) {
                if (size() - j8 < j8) {
                    long size = size();
                    while (size > j8) {
                        segment = segment.prev;
                        j.c(segment);
                        size -= (long) (segment.limit - segment.pos);
                    }
                    byte[] bArrInternalArray$okio = bytes.internalArray$okio();
                    byte b8 = bArrInternalArray$okio[0];
                    int size2 = bytes.size();
                    long size3 = (size() - ((long) size2)) + 1;
                    while (size < size3) {
                        byte[] bArr = segment.data;
                        long j10 = size;
                        int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + size3) - size);
                        for (int i7 = (int) ((((long) segment.pos) + j8) - j10); i7 < iMin; i7++) {
                            if (bArr[i7] == b8 && BufferKt.rangeEquals(segment, i7 + 1, bArrInternalArray$okio, 1, size2)) {
                                return ((long) (i7 - segment.pos)) + j10;
                            }
                        }
                        size = j10 + ((long) (segment.limit - segment.pos));
                        segment = segment.next;
                        j.c(segment);
                        j8 = size;
                    }
                } else {
                    while (true) {
                        long j11 = ((long) (segment.limit - segment.pos)) + j9;
                        if (j11 > j8) {
                            break;
                        }
                        segment = segment.next;
                        j.c(segment);
                        j9 = j11;
                    }
                    byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
                    byte b9 = bArrInternalArray$okio2[0];
                    int size4 = bytes.size();
                    long size5 = (size() - ((long) size4)) + 1;
                    while (j9 < size5) {
                        byte[] bArr2 = segment.data;
                        long j12 = size5;
                        int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + size5) - j9);
                        for (int i8 = (int) ((((long) segment.pos) + j8) - j9); i8 < iMin2; i8++) {
                            if (bArr2[i8] == b9 && BufferKt.rangeEquals(segment, i8 + 1, bArrInternalArray$okio2, 1, size4)) {
                                return ((long) (i8 - segment.pos)) + j9;
                            }
                        }
                        j9 += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        j.c(segment);
                        j8 = j9;
                        size5 = j12;
                    }
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j8).toString());
    }

    @Override // okio.Sink
    public void write(Buffer source, long j7) {
        Segment segment;
        j.e(source, "source");
        if (source != this) {
            Util.checkOffsetAndCount(source.size(), 0L, j7);
            while (j7 > 0) {
                Segment segment2 = source.head;
                j.c(segment2);
                int i7 = segment2.limit;
                j.c(source.head);
                if (j7 < i7 - r2.pos) {
                    Segment segment3 = this.head;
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
                            setSize$okio(size() + j7);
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
                Segment segment7 = this.head;
                if (segment7 == null) {
                    this.head = segment6;
                    segment6.prev = segment6;
                    segment6.next = segment6;
                } else {
                    j.c(segment7);
                    Segment segment8 = segment7.prev;
                    j.c(segment8);
                    segment8.push(segment6).compact();
                }
                source.setSize$okio(source.size() - j8);
                setSize$okio(size() + j8);
                j7 -= j8;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }
}
