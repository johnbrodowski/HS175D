package s6;

import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10609e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f10610f = new c(1, 0);

    public static final class a {
        private a() {
        }

        public final c a() {
            return c.f10610f;
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public c(int i7, int i8) {
        super(i7, i8, 1);
    }

    @Override // s6.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (a() != cVar.a() || b() != cVar.b()) {
                }
            }
            return true;
        }
        return false;
    }

    public Integer f() {
        return Integer.valueOf(b());
    }

    public Integer g() {
        return Integer.valueOf(a());
    }

    @Override // s6.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + b();
    }

    @Override // s6.a
    public boolean isEmpty() {
        return a() > b();
    }

    @Override // s6.a
    public String toString() {
        return a() + ".." + b();
    }
}
