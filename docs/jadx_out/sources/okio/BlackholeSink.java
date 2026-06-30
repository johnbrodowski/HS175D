package okio;

import java.io.EOFException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
final class BlackholeSink implements Sink {
    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @Override // okio.Sink
    public void write(Buffer source, long j7) throws EOFException {
        j.e(source, "source");
        source.skip(j7);
    }
}
