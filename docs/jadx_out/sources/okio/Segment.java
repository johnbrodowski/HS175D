package okio;

import java.util.Arrays;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class Segment {
    public static final Companion Companion = new Companion(null);
    public static final int SHARE_MINIMUM = 1024;
    public static final int SIZE = 8192;
    public final byte[] data;
    public int limit;
    public Segment next;
    public boolean owner;
    public int pos;
    public Segment prev;
    public boolean shared;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    public Segment() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    public final void compact() {
        Segment segment = this.prev;
        int i7 = 0;
        if (!(segment != this)) {
            throw new IllegalStateException("cannot compact".toString());
        }
        j.c(segment);
        if (segment.owner) {
            int i8 = this.limit - this.pos;
            Segment segment2 = this.prev;
            j.c(segment2);
            int i9 = 8192 - segment2.limit;
            Segment segment3 = this.prev;
            j.c(segment3);
            if (!segment3.shared) {
                Segment segment4 = this.prev;
                j.c(segment4);
                i7 = segment4.pos;
            }
            if (i8 > i9 + i7) {
                return;
            }
            Segment segment5 = this.prev;
            j.c(segment5);
            writeTo(segment5, i8);
            pop();
            SegmentPool.recycle(this);
        }
    }

    public final Segment pop() {
        Segment segment = this.next;
        if (segment == this) {
            segment = null;
        }
        Segment segment2 = this.prev;
        j.c(segment2);
        segment2.next = this.next;
        Segment segment3 = this.next;
        j.c(segment3);
        segment3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return segment;
    }

    public final Segment push(Segment segment) {
        j.e(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        Segment segment2 = this.next;
        j.c(segment2);
        segment2.prev = segment;
        this.next = segment;
        return segment;
    }

    public final Segment sharedCopy() {
        this.shared = true;
        return new Segment(this.data, this.pos, this.limit, true, false);
    }

    public final Segment split(int i7) {
        Segment segmentTake;
        if (!(i7 > 0 && i7 <= this.limit - this.pos)) {
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        if (i7 >= 1024) {
            segmentTake = sharedCopy();
        } else {
            segmentTake = SegmentPool.take();
            byte[] bArr = this.data;
            byte[] bArr2 = segmentTake.data;
            int i8 = this.pos;
            h6.g.d(bArr, bArr2, 0, i8, i8 + i7, 2, null);
        }
        segmentTake.limit = segmentTake.pos + i7;
        this.pos += i7;
        Segment segment = this.prev;
        j.c(segment);
        segment.push(segmentTake);
        return segmentTake;
    }

    public final Segment unsharedCopy() {
        byte[] bArr = this.data;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        j.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return new Segment(bArrCopyOf, this.pos, this.limit, false, true);
    }

    public final void writeTo(Segment sink, int i7) {
        j.e(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i8 = sink.limit;
        if (i8 + i7 > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i9 = sink.pos;
            if ((i8 + i7) - i9 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            h6.g.d(bArr, bArr, 0, i9, i8, 2, null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i10 = sink.limit;
        int i11 = this.pos;
        h6.g.c(bArr2, bArr3, i10, i11, i11 + i7);
        sink.limit += i7;
        this.pos += i7;
    }

    public Segment(byte[] data, int i7, int i8, boolean z7, boolean z8) {
        j.e(data, "data");
        this.data = data;
        this.pos = i7;
        this.limit = i8;
        this.shared = z7;
        this.owner = z8;
    }
}
