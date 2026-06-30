package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
final class OutputStreamSink implements Sink {
    private final OutputStream out;
    private final Timeout timeout;

    public OutputStreamSink(OutputStream out, Timeout timeout) {
        j.e(out, "out");
        j.e(timeout, "timeout");
        this.out = out;
        this.timeout = timeout;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return this.timeout;
    }

    public String toString() {
        return "sink(" + this.out + ')';
    }

    @Override // okio.Sink
    public void write(Buffer source, long j7) throws IOException {
        j.e(source, "source");
        Util.checkOffsetAndCount(source.size(), 0L, j7);
        while (j7 > 0) {
            this.timeout.throwIfReached();
            Segment segment = source.head;
            j.c(segment);
            int iMin = (int) Math.min(j7, segment.limit - segment.pos);
            this.out.write(segment.data, segment.pos, iMin);
            segment.pos += iMin;
            long j8 = iMin;
            j7 -= j8;
            source.setSize$okio(source.size() - j8);
            if (segment.pos == segment.limit) {
                source.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }
}
