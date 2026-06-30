package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class SpmcArrayQueueProducerIndexCacheField<E> extends SpmcArrayQueueMidPad<E> {
    private volatile long producerIndexCache;

    public SpmcArrayQueueProducerIndexCacheField(int i7) {
        super(i7);
    }

    protected final long lvProducerIndexCache() {
        return this.producerIndexCache;
    }

    protected final void svProducerIndexCache(long j7) {
        this.producerIndexCache = j7;
    }
}
