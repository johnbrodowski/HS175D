package rx.internal.util.unsafe;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ConcurrentCircularArrayQueue<E> extends ConcurrentCircularArrayQueueL0Pad<E> {
    protected static final int BUFFER_PAD = 32;
    private static final long REF_ARRAY_BASE;
    private static final int REF_ELEMENT_SHIFT;
    protected static final int SPARSE_SHIFT;
    protected final E[] buffer;
    protected final long mask;

    static {
        int iIntValue = Integer.getInteger("sparse.shift", 0).intValue();
        SPARSE_SHIFT = iIntValue;
        int iArrayIndexScale = UnsafeAccess.UNSAFE.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            REF_ELEMENT_SHIFT = iIntValue + 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            REF_ELEMENT_SHIFT = iIntValue + 3;
        }
        REF_ARRAY_BASE = r1.arrayBaseOffset(Object[].class) + (32 << (REF_ELEMENT_SHIFT - iIntValue));
    }

    public ConcurrentCircularArrayQueue(int i7) {
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i7);
        this.mask = iRoundToPowerOfTwo - 1;
        this.buffer = (E[]) new Object[(iRoundToPowerOfTwo << SPARSE_SHIFT) + 64];
    }

    protected final long calcElementOffset(long j7) {
        return calcElementOffset(j7, this.mask);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    protected final E lpElement(long j7) {
        return lpElement(this.buffer, j7);
    }

    protected final E lvElement(long j7) {
        return lvElement(this.buffer, j7);
    }

    protected final void soElement(long j7, E e8) {
        soElement(this.buffer, j7, e8);
    }

    protected final void spElement(long j7, E e8) {
        spElement(this.buffer, j7, e8);
    }

    protected final long calcElementOffset(long j7, long j8) {
        return REF_ARRAY_BASE + ((j7 & j8) << REF_ELEMENT_SHIFT);
    }

    protected final E lpElement(E[] eArr, long j7) {
        return (E) UnsafeAccess.UNSAFE.getObject(eArr, j7);
    }

    protected final E lvElement(E[] eArr, long j7) {
        return (E) UnsafeAccess.UNSAFE.getObjectVolatile(eArr, j7);
    }

    protected final void soElement(E[] eArr, long j7, E e8) {
        UnsafeAccess.UNSAFE.putOrderedObject(eArr, j7, e8);
    }

    protected final void spElement(E[] eArr, long j7, E e8) {
        UnsafeAccess.UNSAFE.putObject(eArr, j7, e8);
    }
}
