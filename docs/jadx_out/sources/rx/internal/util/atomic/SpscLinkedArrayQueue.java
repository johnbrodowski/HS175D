package rx.internal.util.atomic;

import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import rx.internal.util.unsafe.Pow2;

/* JADX INFO: loaded from: classes2.dex */
public final class SpscLinkedArrayQueue<T> implements Queue<T> {
    protected AtomicReferenceArray<Object> consumerBuffer;
    protected final AtomicLong consumerIndex;
    protected int consumerMask;
    protected AtomicReferenceArray<Object> producerBuffer;
    protected final AtomicLong producerIndex;
    protected long producerLookAhead;
    protected int producerLookAheadStep;
    protected int producerMask;
    static final int MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    private static final Object HAS_NEXT = new Object();

    public SpscLinkedArrayQueue(int i7) {
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i7);
        int i8 = iRoundToPowerOfTwo - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iRoundToPowerOfTwo + 1);
        this.producerBuffer = atomicReferenceArray;
        this.producerMask = i8;
        adjustLookAheadStep(iRoundToPowerOfTwo);
        this.consumerBuffer = atomicReferenceArray;
        this.consumerMask = i8;
        this.producerLookAhead = iRoundToPowerOfTwo - 2;
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
    }

    private void adjustLookAheadStep(int i7) {
        this.producerLookAheadStep = Math.min(i7 / 4, MAX_LOOK_AHEAD_STEP);
    }

    private static int calcDirectOffset(int i7) {
        return i7;
    }

    private static int calcWrappedOffset(long j7, int i7) {
        return calcDirectOffset(((int) j7) & i7);
    }

    private long lpConsumerIndex() {
        return this.consumerIndex.get();
    }

    private long lpProducerIndex() {
        return this.producerIndex.get();
    }

    private long lvConsumerIndex() {
        return this.consumerIndex.get();
    }

    private static <E> Object lvElement(AtomicReferenceArray<Object> atomicReferenceArray, int i7) {
        return atomicReferenceArray.get(i7);
    }

    private AtomicReferenceArray<Object> lvNext(AtomicReferenceArray<Object> atomicReferenceArray) {
        return (AtomicReferenceArray) lvElement(atomicReferenceArray, calcDirectOffset(atomicReferenceArray.length() - 1));
    }

    private long lvProducerIndex() {
        return this.producerIndex.get();
    }

    private T newBufferPeek(AtomicReferenceArray<Object> atomicReferenceArray, long j7, int i7) {
        this.consumerBuffer = atomicReferenceArray;
        return (T) lvElement(atomicReferenceArray, calcWrappedOffset(j7, i7));
    }

    private T newBufferPoll(AtomicReferenceArray<Object> atomicReferenceArray, long j7, int i7) {
        this.consumerBuffer = atomicReferenceArray;
        int iCalcWrappedOffset = calcWrappedOffset(j7, i7);
        T t7 = (T) lvElement(atomicReferenceArray, iCalcWrappedOffset);
        if (t7 == null) {
            return null;
        }
        soConsumerIndex(j7 + 1);
        soElement(atomicReferenceArray, iCalcWrappedOffset, null);
        return t7;
    }

    private void resize(AtomicReferenceArray<Object> atomicReferenceArray, long j7, int i7, T t7, long j8) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.producerBuffer = atomicReferenceArray2;
        this.producerLookAhead = (j8 + j7) - 1;
        soProducerIndex(j7 + 1);
        soElement(atomicReferenceArray2, i7, t7);
        soNext(atomicReferenceArray, atomicReferenceArray2);
        soElement(atomicReferenceArray, i7, HAS_NEXT);
    }

    private void soConsumerIndex(long j7) {
        this.consumerIndex.lazySet(j7);
    }

    private static void soElement(AtomicReferenceArray<Object> atomicReferenceArray, int i7, Object obj) {
        atomicReferenceArray.lazySet(i7, obj);
    }

    private void soNext(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        soElement(atomicReferenceArray, calcDirectOffset(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private void soProducerIndex(long j7) {
        this.producerIndex.lazySet(j7);
    }

    private boolean writeToQueue(AtomicReferenceArray<Object> atomicReferenceArray, T t7, long j7, int i7) {
        soProducerIndex(j7 + 1);
        soElement(atomicReferenceArray, i7, t7);
        return true;
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(T t7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public T element() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return lvProducerIndex() == lvConsumerIndex();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final boolean offer(T t7) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.producerBuffer;
        long jLpProducerIndex = lpProducerIndex();
        int i7 = this.producerMask;
        int iCalcWrappedOffset = calcWrappedOffset(jLpProducerIndex, i7);
        if (jLpProducerIndex < this.producerLookAhead) {
            return writeToQueue(atomicReferenceArray, t7, jLpProducerIndex, iCalcWrappedOffset);
        }
        long j7 = ((long) this.producerLookAheadStep) + jLpProducerIndex;
        if (lvElement(atomicReferenceArray, calcWrappedOffset(j7, i7)) == null) {
            this.producerLookAhead = j7 - 1;
            return writeToQueue(atomicReferenceArray, t7, jLpProducerIndex, iCalcWrappedOffset);
        }
        if (lvElement(atomicReferenceArray, calcWrappedOffset(1 + jLpProducerIndex, i7)) == null) {
            return writeToQueue(atomicReferenceArray, t7, jLpProducerIndex, iCalcWrappedOffset);
        }
        resize(atomicReferenceArray, jLpProducerIndex, iCalcWrappedOffset, t7, i7);
        return true;
    }

    @Override // java.util.Queue
    public final T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.consumerBuffer;
        long jLpConsumerIndex = lpConsumerIndex();
        int i7 = this.consumerMask;
        T t7 = (T) lvElement(atomicReferenceArray, calcWrappedOffset(jLpConsumerIndex, i7));
        return t7 == HAS_NEXT ? newBufferPeek(lvNext(atomicReferenceArray), jLpConsumerIndex, i7) : t7;
    }

    @Override // java.util.Queue
    public final T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.consumerBuffer;
        long jLpConsumerIndex = lpConsumerIndex();
        int i7 = this.consumerMask;
        int iCalcWrappedOffset = calcWrappedOffset(jLpConsumerIndex, i7);
        T t7 = (T) lvElement(atomicReferenceArray, iCalcWrappedOffset);
        boolean z7 = t7 == HAS_NEXT;
        if (t7 == null || z7) {
            if (z7) {
                return newBufferPoll(lvNext(atomicReferenceArray), jLpConsumerIndex, i7);
            }
            return null;
        }
        soConsumerIndex(jLpConsumerIndex + 1);
        soElement(atomicReferenceArray, iCalcWrappedOffset, null);
        return t7;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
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

    @Override // java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public T remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    public boolean offer(T t7, T t8) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.producerBuffer;
        long jLvProducerIndex = lvProducerIndex();
        int i7 = this.producerMask;
        long j7 = 2 + jLvProducerIndex;
        if (lvElement(atomicReferenceArray, calcWrappedOffset(j7, i7)) == null) {
            int iCalcWrappedOffset = calcWrappedOffset(jLvProducerIndex, i7);
            soElement(atomicReferenceArray, iCalcWrappedOffset + 1, t8);
            soProducerIndex(j7);
            soElement(atomicReferenceArray, iCalcWrappedOffset, t7);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.producerBuffer = atomicReferenceArray2;
        int iCalcWrappedOffset2 = calcWrappedOffset(jLvProducerIndex, i7);
        soElement(atomicReferenceArray2, iCalcWrappedOffset2 + 1, t8);
        soElement(atomicReferenceArray2, iCalcWrappedOffset2, t7);
        soNext(atomicReferenceArray, atomicReferenceArray2);
        soProducerIndex(j7);
        soElement(atomicReferenceArray, iCalcWrappedOffset2, HAS_NEXT);
        return true;
    }
}
