package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class SpmcArrayQueueConsumerField<E> extends SpmcArrayQueueL2Pad<E> {
    protected static final long C_INDEX_OFFSET = UnsafeAccess.addressOf(SpmcArrayQueueConsumerField.class, "consumerIndex");
    private volatile long consumerIndex;

    public SpmcArrayQueueConsumerField(int i7) {
        super(i7);
    }

    protected final boolean casHead(long j7, long j8) {
        return UnsafeAccess.UNSAFE.compareAndSwapLong(this, C_INDEX_OFFSET, j7, j8);
    }

    protected final long lvConsumerIndex() {
        return this.consumerIndex;
    }
}
