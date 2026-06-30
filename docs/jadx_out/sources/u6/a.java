package u6;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12328b;

    /* JADX INFO: renamed from: u6.a$a, reason: collision with other inner class name */
    public static final class C0158a implements Iterator, r6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f12329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12330b;

        C0158a() {
            this.f12329a = a.this.f12327a.iterator();
            this.f12330b = a.this.f12328b;
        }

        private final void a() {
            while (this.f12330b > 0 && this.f12329a.hasNext()) {
                this.f12329a.next();
                this.f12330b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f12329a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.f12329a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public a(c sequence, int i7) {
        kotlin.jvm.internal.j.e(sequence, "sequence");
        this.f12327a = sequence;
        this.f12328b = i7;
        if (i7 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i7 + '.').toString());
    }

    @Override // u6.b
    public c a(int i7) {
        int i8 = this.f12328b + i7;
        return i8 < 0 ? new a(this, i7) : new a(this.f12327a, i8);
    }

    @Override // u6.c
    public Iterator iterator() {
        return new C0158a();
    }
}
