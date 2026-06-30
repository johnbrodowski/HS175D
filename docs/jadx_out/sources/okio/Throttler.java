package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import g6.q;
import java.io.IOException;
import java.io.InterruptedIOException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class Throttler {
    private long allocatedUntil;
    private long bytesPerSecond;
    private long maxByteCount;
    private long waitByteCount;

    public Throttler(long j7) {
        this.allocatedUntil = j7;
        this.waitByteCount = PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        this.maxByteCount = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    public static /* synthetic */ void bytesPerSecond$default(Throttler throttler, long j7, long j8, long j9, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j8 = throttler.waitByteCount;
        }
        long j10 = j8;
        if ((i7 & 4) != 0) {
            j9 = throttler.maxByteCount;
        }
        throttler.bytesPerSecond(j7, j10, j9);
    }

    private final long bytesToNanos(long j7) {
        return (j7 * 1000000000) / this.bytesPerSecond;
    }

    private final long nanosToBytes(long j7) {
        return (j7 * this.bytesPerSecond) / 1000000000;
    }

    private final void waitNanos(long j7) throws InterruptedException {
        long j8 = j7 / 1000000;
        wait(j8, (int) (j7 - (1000000 * j8)));
    }

    public final long byteCountOrWaitNanos$okio(long j7, long j8) {
        if (this.bytesPerSecond == 0) {
            return j8;
        }
        long jMax = Math.max(this.allocatedUntil - j7, 0L);
        long jNanosToBytes = this.maxByteCount - nanosToBytes(jMax);
        if (jNanosToBytes >= j8) {
            this.allocatedUntil = j7 + jMax + bytesToNanos(j8);
            return j8;
        }
        long j9 = this.waitByteCount;
        if (jNanosToBytes >= j9) {
            this.allocatedUntil = j7 + bytesToNanos(this.maxByteCount);
            return jNanosToBytes;
        }
        long jMin = Math.min(j9, j8);
        long jBytesToNanos = jMax + bytesToNanos(jMin - this.maxByteCount);
        if (jBytesToNanos != 0) {
            return -jBytesToNanos;
        }
        this.allocatedUntil = j7 + bytesToNanos(this.maxByteCount);
        return jMin;
    }

    public final void bytesPerSecond(long j7) {
        bytesPerSecond$default(this, j7, 0L, 0L, 6, null);
    }

    public final Sink sink(final Sink sink) {
        j.e(sink, "sink");
        return new ForwardingSink(sink) { // from class: okio.Throttler.sink.1
            @Override // okio.ForwardingSink, okio.Sink
            public void write(Buffer source, long j7) throws IOException {
                j.e(source, "source");
                while (j7 > 0) {
                    try {
                        long jTake$okio = Throttler.this.take$okio(j7);
                        super.write(source, jTake$okio);
                        j7 -= jTake$okio;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException("interrupted");
                    }
                }
            }
        };
    }

    public final Source source(final Source source) {
        j.e(source, "source");
        return new ForwardingSource(source) { // from class: okio.Throttler.source.1
            @Override // okio.ForwardingSource, okio.Source
            public long read(Buffer sink, long j7) throws InterruptedIOException {
                j.e(sink, "sink");
                try {
                    return super.read(sink, Throttler.this.take$okio(j7));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException("interrupted");
                }
            }
        };
    }

    public final long take$okio(long j7) {
        long jByteCountOrWaitNanos$okio;
        if (!(j7 > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        synchronized (this) {
            while (true) {
                jByteCountOrWaitNanos$okio = byteCountOrWaitNanos$okio(System.nanoTime(), j7);
                if (jByteCountOrWaitNanos$okio < 0) {
                    waitNanos(-jByteCountOrWaitNanos$okio);
                }
            }
        }
        return jByteCountOrWaitNanos$okio;
    }

    public final void bytesPerSecond(long j7, long j8) {
        bytesPerSecond$default(this, j7, j8, 0L, 4, null);
    }

    public final void bytesPerSecond(long j7, long j8, long j9) {
        synchronized (this) {
            if (!(j7 >= 0)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(j8 > 0)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (j9 >= j8) {
                this.bytesPerSecond = j7;
                this.waitByteCount = j8;
                this.maxByteCount = j9;
                notifyAll();
                q qVar = q.f8277a;
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
    }

    public Throttler() {
        this(System.nanoTime());
    }
}
