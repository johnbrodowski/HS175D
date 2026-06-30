package z5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class s extends AtomicInteger implements List {
    private static final long serialVersionUID = 3972397474470203923L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList f13307a = new ArrayList();

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        boolean zAdd = this.f13307a.add(obj);
        lazySet(this.f13307a.size());
        return zAdd;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        boolean zAddAll = this.f13307a.addAll(collection);
        lazySet(this.f13307a.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f13307a.clear();
        lazySet(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f13307a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f13307a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return obj instanceof s ? this.f13307a.equals(((s) obj).f13307a) : this.f13307a.equals(obj);
    }

    @Override // java.util.List
    public Object get(int i7) {
        return this.f13307a.get(i7);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f13307a.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f13307a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return get() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f13307a.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f13307a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return this.f13307a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = this.f13307a.remove(obj);
        lazySet(this.f13307a.size());
        return zRemove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        boolean zRemoveAll = this.f13307a.removeAll(collection);
        lazySet(this.f13307a.size());
        return zRemoveAll;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        boolean zRetainAll = this.f13307a.retainAll(collection);
        lazySet(this.f13307a.size());
        return zRetainAll;
    }

    @Override // java.util.List
    public Object set(int i7, Object obj) {
        return this.f13307a.set(i7, obj);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return get();
    }

    @Override // java.util.List
    public List subList(int i7, int i8) {
        return this.f13307a.subList(i7, i8);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f13307a.toArray();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public String toString() {
        return this.f13307a.toString();
    }

    @Override // java.util.List
    public ListIterator listIterator(int i7) {
        return this.f13307a.listIterator(i7);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f13307a.toArray(objArr);
    }

    @Override // java.util.List
    public void add(int i7, Object obj) {
        this.f13307a.add(i7, obj);
        lazySet(this.f13307a.size());
    }

    @Override // java.util.List
    public boolean addAll(int i7, Collection collection) {
        boolean zAddAll = this.f13307a.addAll(i7, collection);
        lazySet(this.f13307a.size());
        return zAddAll;
    }

    @Override // java.util.List
    public Object remove(int i7) {
        Object objRemove = this.f13307a.remove(i7);
        lazySet(this.f13307a.size());
        return objRemove;
    }
}
