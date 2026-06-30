package u6;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f12334b;

    public static final class a implements Iterator, r6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f12335a;

        a() {
            this.f12335a = j.this.f12333a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12335a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return j.this.f12334b.invoke(this.f12335a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public j(c sequence, Function1 transformer) {
        kotlin.jvm.internal.j.e(sequence, "sequence");
        kotlin.jvm.internal.j.e(transformer, "transformer");
        this.f12333a = sequence;
        this.f12334b = transformer;
    }

    @Override // u6.c
    public Iterator iterator() {
        return new a();
    }
}
