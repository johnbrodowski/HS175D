package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class a implements Iterator, r6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f8828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8829b;

    public a(Object[] array) {
        j.e(array, "array");
        this.f8828a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8829b < this.f8828a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f8828a;
            int i7 = this.f8829b;
            this.f8829b = i7 + 1;
            return objArr[i7];
        } catch (ArrayIndexOutOfBoundsException e8) {
            this.f8829b--;
            throw new NoSuchElementException(e8.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
