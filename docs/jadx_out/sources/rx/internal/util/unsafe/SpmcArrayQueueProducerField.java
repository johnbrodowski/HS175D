package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class SpmcArrayQueueProducerField<E> extends SpmcArrayQueueL1Pad<E> {
    protected static final long P_INDEX_OFFSET = UnsafeAccess.addressOf(SpmcArrayQueueProducerField.class, "producerIndex");
    private volatile long producerIndex;

    public SpmcArrayQueueProducerField(int i7) {
        super(i7);
    }

    protected final long lvProducerIndex() {
        return this.producerIndex;
    }

    protected final void soTail(long j7) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, P_INDEX_OFFSET, j7);
    }
}
