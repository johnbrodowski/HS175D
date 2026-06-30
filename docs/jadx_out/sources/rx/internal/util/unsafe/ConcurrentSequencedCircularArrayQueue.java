package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ConcurrentSequencedCircularArrayQueue<E> extends ConcurrentCircularArrayQueue<E> {
    private static final long ARRAY_BASE;
    private static final int ELEMENT_SHIFT;
    protected final long[] sequenceBuffer;

    static {
        if (8 != UnsafeAccess.UNSAFE.arrayIndexScale(long[].class)) {
            throw new IllegalStateException("Unexpected long[] element size");
        }
        ELEMENT_SHIFT = ConcurrentCircularArrayQueue.SPARSE_SHIFT + 3;
        ARRAY_BASE = r0.arrayBaseOffset(long[].class) + (32 << (r3 - r2));
    }

    public ConcurrentSequencedCircularArrayQueue(int i7) {
        super(i7);
        int i8 = (int) (this.mask + 1);
        this.sequenceBuffer = new long[(i8 << ConcurrentCircularArrayQueue.SPARSE_SHIFT) + 64];
        for (long j7 = 0; j7 < i8; j7++) {
            soSequence(this.sequenceBuffer, calcSequenceOffset(j7), j7);
        }
    }

    protected final long calcSequenceOffset(long j7) {
        return ARRAY_BASE + ((j7 & this.mask) << ELEMENT_SHIFT);
    }

    protected final long lvSequence(long[] jArr, long j7) {
        return UnsafeAccess.UNSAFE.getLongVolatile(jArr, j7);
    }

    protected final void soSequence(long[] jArr, long j7, long j8) {
        UnsafeAccess.UNSAFE.putOrderedLong(jArr, j7, j8);
    }
}
