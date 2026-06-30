package v5;

import java.util.concurrent.atomic.AtomicReference;
import q5.e;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f12483a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f12484b = new AtomicReference();

    /* JADX INFO: renamed from: v5.a$a, reason: collision with other inner class name */
    static final class C0160a extends AtomicReference {
        private static final long serialVersionUID = 2404266111789071508L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f12485a;

        C0160a() {
        }

        public Object a() {
            Object objB = b();
            e(null);
            return objB;
        }

        public Object b() {
            return this.f12485a;
        }

        public C0160a c() {
            return (C0160a) get();
        }

        public void d(C0160a c0160a) {
            lazySet(c0160a);
        }

        public void e(Object obj) {
            this.f12485a = obj;
        }

        C0160a(Object obj) {
            e(obj);
        }
    }

    public a() {
        C0160a c0160a = new C0160a();
        e(c0160a);
        f(c0160a);
    }

    C0160a b() {
        return (C0160a) this.f12484b.get();
    }

    C0160a c() {
        return (C0160a) this.f12484b.get();
    }

    @Override // q5.f
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    C0160a d() {
        return (C0160a) this.f12483a.get();
    }

    void e(C0160a c0160a) {
        this.f12484b.lazySet(c0160a);
    }

    C0160a f(C0160a c0160a) {
        return (C0160a) this.f12483a.getAndSet(c0160a);
    }

    @Override // q5.f
    public boolean isEmpty() {
        return c() == d();
    }

    @Override // q5.f
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        C0160a c0160a = new C0160a(obj);
        f(c0160a).d(c0160a);
        return true;
    }

    @Override // q5.e, q5.f
    public Object poll() {
        C0160a c0160aC;
        C0160a c0160aB = b();
        C0160a c0160aC2 = c0160aB.c();
        if (c0160aC2 != null) {
            Object objA = c0160aC2.a();
            e(c0160aC2);
            return objA;
        }
        if (c0160aB == d()) {
            return null;
        }
        do {
            c0160aC = c0160aB.c();
        } while (c0160aC == null);
        Object objA2 = c0160aC.a();
        e(c0160aC);
        return objA2;
    }
}
