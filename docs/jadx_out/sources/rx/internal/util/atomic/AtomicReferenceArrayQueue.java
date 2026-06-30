package rx.internal.util.atomic;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;
import rx.internal.util.unsafe.Pow2;

/* JADX INFO: loaded from: classes2.dex */
abstract class AtomicReferenceArrayQueue<E> extends AbstractQueue<E> {
    protected final AtomicReferenceArray<E> buffer;
    protected final int mask;

    public AtomicReferenceArrayQueue(int i7) {
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i7);
        this.mask = iRoundToPowerOfTwo - 1;
        this.buffer = new AtomicReferenceArray<>(iRoundToPowerOfTwo);
    }

    protected final int calcElementOffset(long j7, int i7) {
        return ((int) j7) & i7;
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

    protected final E lpElement(AtomicReferenceArray<E> atomicReferenceArray, int i7) {
        return atomicReferenceArray.get(i7);
    }

    protected final E lvElement(AtomicReferenceArray<E> atomicReferenceArray, int i7) {
        return atomicReferenceArray.get(i7);
    }

    protected final void soElement(AtomicReferenceArray<E> atomicReferenceArray, int i7, E e8) {
        atomicReferenceArray.lazySet(i7, e8);
    }

    protected final void spElement(AtomicReferenceArray<E> atomicReferenceArray, int i7, E e8) {
        atomicReferenceArray.lazySet(i7, e8);
    }

    protected final void svElement(AtomicReferenceArray<E> atomicReferenceArray, int i7, E e8) {
        atomicReferenceArray.set(i7, e8);
    }

    protected final int calcElementOffset(long j7) {
        return ((int) j7) & this.mask;
    }

    protected final E lpElement(int i7) {
        return this.buffer.get(i7);
    }

    protected final E lvElement(int i7) {
        return lvElement(this.buffer, i7);
    }

    protected final void soElement(int i7, E e8) {
        this.buffer.lazySet(i7, e8);
    }

    protected final void spElement(int i7, E e8) {
        this.buffer.lazySet(i7, e8);
    }
}
