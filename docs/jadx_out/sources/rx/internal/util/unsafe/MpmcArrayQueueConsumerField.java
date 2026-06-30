package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class MpmcArrayQueueConsumerField<E> extends MpmcArrayQueueL2Pad<E> {
    private static final long C_INDEX_OFFSET = UnsafeAccess.addressOf(MpmcArrayQueueConsumerField.class, "consumerIndex");
    private volatile long consumerIndex;

    public MpmcArrayQueueConsumerField(int i7) {
        super(i7);
    }

    protected final boolean casConsumerIndex(long j7, long j8) {
        return UnsafeAccess.UNSAFE.compareAndSwapLong(this, C_INDEX_OFFSET, j7, j8);
    }

    protected final long lvConsumerIndex() {
        return this.consumerIndex;
    }
}
