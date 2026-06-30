package rx.internal.util.unsafe;

import java.util.Iterator;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public class SpscUnboundedArrayQueue<E> extends SpscUnboundedArrayQueueConsumerField<E> implements QueueProgressIndicators {
    private static final long C_INDEX_OFFSET;
    private static final long P_INDEX_OFFSET;
    private static final long REF_ARRAY_BASE;
    private static final int REF_ELEMENT_SHIFT;
    static final int MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    private static final Object HAS_NEXT = new Object();

    static {
        Unsafe unsafe = UnsafeAccess.UNSAFE;
        int iArrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            REF_ELEMENT_SHIFT = 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            REF_ELEMENT_SHIFT = 3;
        }
        REF_ARRAY_BASE = unsafe.arrayBaseOffset(Object[].class);
        try {
            P_INDEX_OFFSET = unsafe.objectFieldOffset(SpscUnboundedArrayQueueProducerFields.class.getDeclaredField("producerIndex"));
            try {
                C_INDEX_OFFSET = unsafe.objectFieldOffset(SpscUnboundedArrayQueueConsumerField.class.getDeclaredField("consumerIndex"));
            } catch (NoSuchFieldException e8) {
                throw new RuntimeException(e8);
            }
        } catch (NoSuchFieldException e9) {
            throw new RuntimeException(e9);
        }
    }

    public SpscUnboundedArrayQueue(int i7) {
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i7);
        long j7 = iRoundToPowerOfTwo - 1;
        E[] eArr = (E[]) new Object[iRoundToPowerOfTwo + 1];
        this.producerBuffer = eArr;
        this.producerMask = j7;
        adjustLookAheadStep(iRoundToPowerOfTwo);
        this.consumerBuffer = eArr;
        this.consumerMask = j7;
        this.producerLookAhead = j7 - 1;
        soProducerIndex(0L);
    }

    private void adjustLookAheadStep(int i7) {
        this.producerLookAheadStep = Math.min(i7 / 4, MAX_LOOK_AHEAD_STEP);
    }

    private static long calcDirectOffset(long j7) {
        return REF_ARRAY_BASE + (j7 << REF_ELEMENT_SHIFT);
    }

    private static long calcWrappedOffset(long j7, long j8) {
        return calcDirectOffset(j7 & j8);
    }

    private long lvConsumerIndex() {
        return UnsafeAccess.UNSAFE.getLongVolatile(this, C_INDEX_OFFSET);
    }

    private static <E> Object lvElement(E[] eArr, long j7) {
        return UnsafeAccess.UNSAFE.getObjectVolatile(eArr, j7);
    }

    private E[] lvNext(E[] eArr) {
        return (E[]) ((Object[]) lvElement(eArr, calcDirectOffset(eArr.length - 1)));
    }

    private long lvProducerIndex() {
        return UnsafeAccess.UNSAFE.getLongVolatile(this, P_INDEX_OFFSET);
    }

    private E newBufferPeek(E[] eArr, long j7, long j8) {
        this.consumerBuffer = eArr;
        return (E) lvElement(eArr, calcWrappedOffset(j7, j8));
    }

    private E newBufferPoll(E[] eArr, long j7, long j8) {
        this.consumerBuffer = eArr;
        long jCalcWrappedOffset = calcWrappedOffset(j7, j8);
        E e8 = (E) lvElement(eArr, jCalcWrappedOffset);
        if (e8 == null) {
            return null;
        }
        soConsumerIndex(j7 + 1);
        soElement(eArr, jCalcWrappedOffset, null);
        return e8;
    }

    private void resize(E[] eArr, long j7, long j8, E e8, long j9) {
        E[] eArr2 = (E[]) new Object[eArr.length];
        this.producerBuffer = eArr2;
        this.producerLookAhead = (j9 + j7) - 1;
        soProducerIndex(j7 + 1);
        soElement(eArr2, j8, e8);
        soNext(eArr, eArr2);
        soElement(eArr, j8, HAS_NEXT);
    }

    private void soConsumerIndex(long j7) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, C_INDEX_OFFSET, j7);
    }

    private static void soElement(Object[] objArr, long j7, Object obj) {
        UnsafeAccess.UNSAFE.putOrderedObject(objArr, j7, obj);
    }

    private void soNext(E[] eArr, E[] eArr2) {
        soElement(eArr, calcDirectOffset(eArr.length - 1), eArr2);
    }

    private void soProducerIndex(long j7) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, P_INDEX_OFFSET, j7);
    }

    private boolean writeToQueue(E[] eArr, E e8, long j7, long j8) {
        soProducerIndex(j7 + 1);
        soElement(eArr, j8, e8);
        return true;
    }

    @Override // rx.internal.util.unsafe.QueueProgressIndicators
    public long currentConsumerIndex() {
        return lvConsumerIndex();
    }

    @Override // rx.internal.util.unsafe.QueueProgressIndicators
    public long currentProducerIndex() {
        return lvProducerIndex();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final boolean offer(E e8) {
        if (e8 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        E[] eArr = this.producerBuffer;
        long j7 = this.producerIndex;
        long j8 = this.producerMask;
        long jCalcWrappedOffset = calcWrappedOffset(j7, j8);
        if (j7 < this.producerLookAhead) {
            return writeToQueue(eArr, e8, j7, jCalcWrappedOffset);
        }
        long j9 = ((long) this.producerLookAheadStep) + j7;
        if (lvElement(eArr, calcWrappedOffset(j9, j8)) == null) {
            this.producerLookAhead = j9 - 1;
            return writeToQueue(eArr, e8, j7, jCalcWrappedOffset);
        }
        if (lvElement(eArr, calcWrappedOffset(1 + j7, j8)) != null) {
            return writeToQueue(eArr, e8, j7, jCalcWrappedOffset);
        }
        resize(eArr, j7, jCalcWrappedOffset, e8, j8);
        return true;
    }

    @Override // java.util.Queue
    public final E peek() {
        E[] eArr = this.consumerBuffer;
        long j7 = this.consumerIndex;
        long j8 = this.consumerMask;
        E e8 = (E) lvElement(eArr, calcWrappedOffset(j7, j8));
        return e8 == HAS_NEXT ? newBufferPeek(lvNext(eArr), j7, j8) : e8;
    }

    @Override // java.util.Queue
    public final E poll() {
        E[] eArr = this.consumerBuffer;
        long j7 = this.consumerIndex;
        long j8 = this.consumerMask;
        long jCalcWrappedOffset = calcWrappedOffset(j7, j8);
        E e8 = (E) lvElement(eArr, jCalcWrappedOffset);
        boolean z7 = e8 == HAS_NEXT;
        if (e8 == null || z7) {
            if (z7) {
                return newBufferPoll(lvNext(eArr), j7, j8);
            }
            return null;
        }
        soConsumerIndex(j7 + 1);
        soElement(eArr, jCalcWrappedOffset, null);
        return e8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        long jLvConsumerIndex = lvConsumerIndex();
        while (true) {
            long jLvProducerIndex = lvProducerIndex();
            long jLvConsumerIndex2 = lvConsumerIndex();
            if (jLvConsumerIndex == jLvConsumerIndex2) {
                return (int) (jLvProducerIndex - jLvConsumerIndex2);
            }
            jLvConsumerIndex = jLvConsumerIndex2;
        }
    }
}
