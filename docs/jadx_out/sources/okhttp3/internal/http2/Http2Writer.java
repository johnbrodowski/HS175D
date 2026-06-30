package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Writer implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private boolean closed;
    private final Buffer hpackBuffer;
    private final Hpack.Writer hpackWriter;
    private int maxFrameSize;
    private final BufferedSink sink;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    public Http2Writer(BufferedSink sink, boolean z7) {
        j.e(sink, "sink");
        this.sink = sink;
        this.client = z7;
        Buffer buffer = new Buffer();
        this.hpackBuffer = buffer;
        this.maxFrameSize = 16384;
        this.hpackWriter = new Hpack.Writer(0, false, buffer, 3, null);
    }

    private final void writeContinuationFrames(int i7, long j7) throws IOException {
        while (j7 > 0) {
            long jMin = Math.min(this.maxFrameSize, j7);
            j7 -= jMin;
            frameHeader(i7, (int) jMin, 9, j7 == 0 ? 4 : 0);
            this.sink.write(this.hpackBuffer, jMin);
        }
    }

    public final synchronized void applyAndAckSettings(Settings peerSettings) throws IOException {
        try {
            j.e(peerSettings, "peerSettings");
            if (this.closed) {
                throw new IOException("closed");
            }
            this.maxFrameSize = peerSettings.getMaxFrameSize(this.maxFrameSize);
            if (peerSettings.getHeaderTableSize() != -1) {
                this.hpackWriter.resizeHeaderTable(peerSettings.getHeaderTableSize());
            }
            frameHeader(0, 0, 4, 1);
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void connectionPreface() throws IOException {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            if (this.client) {
                Logger logger2 = logger;
                if (logger2.isLoggable(Level.FINE)) {
                    logger2.fine(Util.format(">> CONNECTION " + Http2.CONNECTION_PREFACE.hex(), new Object[0]));
                }
                this.sink.write(Http2.CONNECTION_PREFACE);
                this.sink.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void data(boolean z7, int i7, Buffer buffer, int i8) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        dataFrame(i7, z7 ? 1 : 0, buffer, i8);
    }

    public final void dataFrame(int i7, int i8, Buffer buffer, int i9) throws IOException {
        frameHeader(i7, i9, 0, i8);
        if (i9 > 0) {
            BufferedSink bufferedSink = this.sink;
            j.c(buffer);
            bufferedSink.write(buffer, i9);
        }
    }

    public final synchronized void flush() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.sink.flush();
    }

    public final void frameHeader(int i7, int i8, int i9, int i10) throws IOException {
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Http2.INSTANCE.frameLog(false, i7, i8, i9, i10));
        }
        if (!(i8 <= this.maxFrameSize)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i8).toString());
        }
        if (!((((int) 2147483648L) & i7) == 0)) {
            throw new IllegalArgumentException(("reserved bit set: " + i7).toString());
        }
        Util.writeMedium(this.sink, i8);
        this.sink.writeByte(i9 & 255);
        this.sink.writeByte(i10 & 255);
        this.sink.writeInt(i7 & Integer.MAX_VALUE);
    }

    public final Hpack.Writer getHpackWriter() {
        return this.hpackWriter;
    }

    public final synchronized void goAway(int i7, ErrorCode errorCode, byte[] debugData) throws IOException {
        try {
            j.e(errorCode, "errorCode");
            j.e(debugData, "debugData");
            if (this.closed) {
                throw new IOException("closed");
            }
            if (!(errorCode.getHttpCode() != -1)) {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
            frameHeader(0, debugData.length + 8, 7, 0);
            this.sink.writeInt(i7);
            this.sink.writeInt(errorCode.getHttpCode());
            if (!(debugData.length == 0)) {
                this.sink.write(debugData);
            }
            this.sink.flush();
        } finally {
        }
    }

    public final synchronized void headers(boolean z7, int i7, List<Header> headerBlock) throws IOException {
        j.e(headerBlock, "headerBlock");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(headerBlock);
        long size = this.hpackBuffer.size();
        long jMin = Math.min(this.maxFrameSize, size);
        int i8 = size == jMin ? 4 : 0;
        if (z7) {
            i8 |= 1;
        }
        frameHeader(i7, (int) jMin, 1, i8);
        this.sink.write(this.hpackBuffer, jMin);
        if (size > jMin) {
            writeContinuationFrames(i7, size - jMin);
        }
    }

    public final int maxDataLength() {
        return this.maxFrameSize;
    }

    public final synchronized void ping(boolean z7, int i7, int i8) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        frameHeader(0, 8, 6, z7 ? 1 : 0);
        this.sink.writeInt(i7);
        this.sink.writeInt(i8);
        this.sink.flush();
    }

    public final synchronized void pushPromise(int i7, int i8, List<Header> requestHeaders) throws IOException {
        j.e(requestHeaders, "requestHeaders");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(requestHeaders);
        long size = this.hpackBuffer.size();
        int iMin = (int) Math.min(((long) this.maxFrameSize) - 4, size);
        long j7 = iMin;
        frameHeader(i7, iMin + 4, 5, size == j7 ? 4 : 0);
        this.sink.writeInt(i8 & Integer.MAX_VALUE);
        this.sink.write(this.hpackBuffer, j7);
        if (size > j7) {
            writeContinuationFrames(i7, size - j7);
        }
    }

    public final synchronized void rstStream(int i7, ErrorCode errorCode) throws IOException {
        j.e(errorCode, "errorCode");
        if (this.closed) {
            throw new IOException("closed");
        }
        if (!(errorCode.getHttpCode() != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        frameHeader(i7, 4, 3, 0);
        this.sink.writeInt(errorCode.getHttpCode());
        this.sink.flush();
    }

    public final synchronized void settings(Settings settings) throws IOException {
        try {
            j.e(settings, "settings");
            if (this.closed) {
                throw new IOException("closed");
            }
            int i7 = 0;
            frameHeader(0, settings.size() * 6, 4, 0);
            while (i7 < 10) {
                if (settings.isSet(i7)) {
                    this.sink.writeShort(i7 != 4 ? i7 != 7 ? i7 : 4 : 3);
                    this.sink.writeInt(settings.get(i7));
                }
                i7++;
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void windowUpdate(int i7, long j7) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (!(j7 != 0 && j7 <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j7).toString());
        }
        frameHeader(i7, 4, 8, 0);
        this.sink.writeInt((int) j7);
        this.sink.flush();
    }
}
