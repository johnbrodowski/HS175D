package rx.internal.util;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import o5.c;
import rx.Subscription;
import rx.functions.Func1;

/* JADX INFO: loaded from: classes2.dex */
public final class IndexedRingBuffer<E> implements Subscription {
    private static final ObjectPool<IndexedRingBuffer<?>> POOL = new ObjectPool<IndexedRingBuffer<?>>() { // from class: rx.internal.util.IndexedRingBuffer.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // rx.internal.util.ObjectPool
        public IndexedRingBuffer<?> createObject() {
            return new IndexedRingBuffer<>();
        }
    };
    static final int SIZE;
    static int _size;
    private final ElementSection<E> elements = new ElementSection<>();
    private final IndexSection removed = new IndexSection();
    final AtomicInteger index = new AtomicInteger();
    final AtomicInteger removedIndex = new AtomicInteger();

    private static class ElementSection<E> {
        final AtomicReferenceArray<E> array = new AtomicReferenceArray<>(IndexedRingBuffer.SIZE);
        final AtomicReference<ElementSection<E>> next = new AtomicReference<>();

        ElementSection() {
        }

        ElementSection<E> getNext() {
            if (this.next.get() != null) {
                return this.next.get();
            }
            ElementSection<E> elementSection = new ElementSection<>();
            return c.a(this.next, null, elementSection) ? elementSection : this.next.get();
        }
    }

    private static class IndexSection {
        private final AtomicIntegerArray unsafeArray = new AtomicIntegerArray(IndexedRingBuffer.SIZE);
        private final AtomicReference<IndexSection> _next = new AtomicReference<>();

        IndexSection() {
        }

        public int getAndSet(int i7, int i8) {
            return this.unsafeArray.getAndSet(i7, i8);
        }

        IndexSection getNext() {
            if (this._next.get() != null) {
                return this._next.get();
            }
            IndexSection indexSection = new IndexSection();
            return c.a(this._next, null, indexSection) ? indexSection : this._next.get();
        }

        public void set(int i7, int i8) {
            this.unsafeArray.set(i7, i8);
        }
    }

    static {
        _size = 256;
        if (PlatformDependent.isAndroid()) {
            _size = 8;
        }
        String property = System.getProperty("rx.indexed-ring-buffer.size");
        if (property != null) {
            try {
                _size = Integer.parseInt(property);
            } catch (Exception e8) {
                System.err.println("Failed to set 'rx.indexed-ring-buffer.size' with value " + property + " => " + e8.getMessage());
            }
        }
        SIZE = _size;
    }

    IndexedRingBuffer() {
    }

    private ElementSection<E> getElementSection(int i7) {
        int i8 = SIZE;
        if (i7 < i8) {
            return this.elements;
        }
        int i9 = i7 / i8;
        ElementSection<E> next = this.elements;
        for (int i10 = 0; i10 < i9; i10++) {
            next = next.getNext();
        }
        return next;
    }

    private synchronized int getIndexForAdd() {
        int andIncrement;
        try {
            int indexFromPreviouslyRemoved = getIndexFromPreviouslyRemoved();
            if (indexFromPreviouslyRemoved >= 0) {
                int i7 = SIZE;
                if (indexFromPreviouslyRemoved < i7) {
                    andIncrement = this.removed.getAndSet(indexFromPreviouslyRemoved, -1);
                } else {
                    andIncrement = getIndexSection(indexFromPreviouslyRemoved).getAndSet(indexFromPreviouslyRemoved % i7, -1);
                }
                if (andIncrement == this.index.get()) {
                    this.index.getAndIncrement();
                }
            } else {
                andIncrement = this.index.getAndIncrement();
            }
        } catch (Throwable th) {
            throw th;
        }
        return andIncrement;
    }

    private synchronized int getIndexFromPreviouslyRemoved() {
        int i7;
        int i8;
        do {
            i7 = this.removedIndex.get();
            if (i7 <= 0) {
                return -1;
            }
            i8 = i7 - 1;
        } while (!this.removedIndex.compareAndSet(i7, i8));
        return i8;
    }

    private IndexSection getIndexSection(int i7) {
        int i8 = SIZE;
        if (i7 < i8) {
            return this.removed;
        }
        int i9 = i7 / i8;
        IndexSection next = this.removed;
        for (int i10 = 0; i10 < i9; i10++) {
            next = next.getNext();
        }
        return next;
    }

    public static <T> IndexedRingBuffer<T> getInstance() {
        return (IndexedRingBuffer) POOL.borrowObject();
    }

    private synchronized void pushRemovedIndex(int i7) {
        try {
            int andIncrement = this.removedIndex.getAndIncrement();
            int i8 = SIZE;
            if (andIncrement < i8) {
                this.removed.set(andIncrement, i7);
            } else {
                getIndexSection(andIncrement).set(andIncrement % i8, i7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public int add(E e8) {
        int indexForAdd = getIndexForAdd();
        int i7 = SIZE;
        if (indexForAdd < i7) {
            this.elements.array.set(indexForAdd, e8);
            return indexForAdd;
        }
        getElementSection(indexForAdd).array.set(indexForAdd % i7, e8);
        return indexForAdd;
    }

    public int forEach(Func1<? super E, Boolean> func1) {
        return forEach(func1, 0);
    }

    @Override // rx.Subscription
    public boolean isUnsubscribed() {
        return false;
    }

    public void releaseToPool() {
        int i7 = this.index.get();
        int i8 = 0;
        loop0: for (ElementSection<E> elementSection = this.elements; elementSection != null; elementSection = elementSection.next.get()) {
            int i9 = 0;
            while (i9 < SIZE) {
                if (i8 >= i7) {
                    break loop0;
                }
                elementSection.array.set(i9, null);
                i9++;
                i8++;
            }
        }
        this.index.set(0);
        this.removedIndex.set(0);
        POOL.returnObject(this);
    }

    public E remove(int i7) {
        E andSet;
        int i8 = SIZE;
        if (i7 < i8) {
            andSet = this.elements.array.getAndSet(i7, null);
        } else {
            andSet = getElementSection(i7).array.getAndSet(i7 % i8, null);
        }
        pushRemovedIndex(i7);
        return andSet;
    }

    @Override // rx.Subscription
    public void unsubscribe() {
        releaseToPool();
    }

    public int forEach(Func1<? super E, Boolean> func1, int i7) {
        int iForEach = forEach(func1, i7, this.index.get());
        if (i7 > 0 && iForEach == this.index.get()) {
            return forEach(func1, 0, i7);
        }
        if (iForEach == this.index.get()) {
            return 0;
        }
        return iForEach;
    }

    private int forEach(Func1<? super E, Boolean> func1, int i7, int i8) {
        ElementSection<E> elementSection;
        int i9;
        int i10 = this.index.get();
        ElementSection<E> elementSection2 = this.elements;
        int i11 = SIZE;
        if (i7 >= i11) {
            ElementSection<E> elementSection3 = getElementSection(i7);
            i9 = i7;
            i7 %= i11;
            elementSection = elementSection3;
        } else {
            elementSection = elementSection2;
            i9 = i7;
        }
        loop0: while (elementSection != null) {
            while (i7 < SIZE) {
                if (i9 >= i10 || i9 >= i8) {
                    break loop0;
                }
                E e8 = elementSection.array.get(i7);
                if (e8 != null && !func1.call(e8).booleanValue()) {
                    return i9;
                }
                i7++;
                i9++;
            }
            elementSection = elementSection.next.get();
            i7 = 0;
        }
        return i9;
    }
}
