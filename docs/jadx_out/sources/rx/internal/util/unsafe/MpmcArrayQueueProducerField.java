package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class MpmcArrayQueueProducerField<E> extends MpmcArrayQueueL1Pad<E> {
    private static final long P_INDEX_OFFSET = UnsafeAccess.addressOf(MpmcArrayQueueProducerField.class, "producerIndex");
    private volatile long producerIndex;

    public MpmcArrayQueueProducerField(int i7) {
        super(i7);
    }

    protected final boolean casProducerIndex(long j7, long j8) {
        return UnsafeAccess.UNSAFE.compareAndSwapLong(this, P_INDEX_OFFSET, j7, j8);
    }

    protected final long lvProducerIndex() {
        return this.producerIndex;
    }
}
