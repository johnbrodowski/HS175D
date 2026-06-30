package h6;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends h6.a implements List, r6.a {
    public static final a Companion = new a(null);

    public static final class a {
        private a() {
        }

        public final void a(int i7, int i8) {
            if (i7 < 0 || i7 >= i8) {
                throw new IndexOutOfBoundsException("index: " + i7 + ", size: " + i8);
            }
        }

        public final void b(int i7, int i8) {
            if (i7 < 0 || i7 > i8) {
                throw new IndexOutOfBoundsException("index: " + i7 + ", size: " + i8);
            }
        }

        public final void c(int i7, int i8, int i9) {
            if (i7 < 0 || i8 > i9) {
                throw new IndexOutOfBoundsException("fromIndex: " + i7 + ", toIndex: " + i8 + ", size: " + i9);
            }
            if (i7 <= i8) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i7 + " > toIndex: " + i8);
        }

        public final boolean d(Collection c8, Collection other) {
            kotlin.jvm.internal.j.e(c8, "c");
            kotlin.jvm.internal.j.e(other, "other");
            if (c8.size() != other.size()) {
                return false;
            }
            Iterator it = other.iterator();
            Iterator it2 = c8.iterator();
            while (it2.hasNext()) {
                if (!kotlin.jvm.internal.j.a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int e(Collection c8) {
            kotlin.jvm.internal.j.e(c8, "c");
            Iterator it = c8.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next == null ? 0 : next.hashCode());
            }
            return iHashCode;
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: h6.b$b, reason: collision with other inner class name */
    private class C0075b implements Iterator, r6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f8359b;

        public C0075b(b this$0) {
            kotlin.jvm.internal.j.e(this$0, "this$0");
            this.f8359b = this$0;
        }

        protected final int a() {
            return this.f8358a;
        }

        protected final void b(int i7) {
            this.f8358a = i7;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8358a < this.f8359b.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            b bVar = this.f8359b;
            int i7 = this.f8358a;
            this.f8358a = i7 + 1;
            return bVar.get(i7);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private class c extends C0075b implements ListIterator, r6.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f8360c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b this$0, int i7) {
            super(this$0);
            kotlin.jvm.internal.j.e(this$0, "this$0");
            this.f8360c = this$0;
            b.Companion.b(i7, this$0.size());
            b(i7);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            b bVar = this.f8360c;
            b(a() - 1);
            return bVar.get(a());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private static final class d extends b implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f8361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8363c;

        public d(b list, int i7, int i8) {
            kotlin.jvm.internal.j.e(list, "list");
            this.f8361a = list;
            this.f8362b = i7;
            b.Companion.c(i7, i8, list.size());
            this.f8363c = i8 - i7;
        }

        @Override // h6.b, java.util.List
        public Object get(int i7) {
            b.Companion.a(i7, this.f8363c);
            return this.f8361a.get(this.f8362b + i7);
        }

        @Override // h6.a
        public int getSize() {
            return this.f8363c;
        }
    }

    protected b() {
    }

    @Override // java.util.List
    public void add(int i7, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i7, Collection<Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return Companion.d(this, (Collection) obj);
        }
        return false;
    }

    @Override // java.util.List
    public abstract Object get(int i7);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return Companion.e(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i7 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.j.a(it.next(), obj)) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<Object> iterator() {
        return new C0075b(this);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (kotlin.jvm.internal.j.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator() {
        return new c(this, 0);
    }

    @Override // java.util.List
    public Object remove(int i7) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i7, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<Object> subList(int i7, int i8) {
        return new d(this, i7, i8);
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator(int i7) {
        return new c(this, i7);
    }
}
