package e1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7713a = new ArrayList();

    /* JADX INFO: renamed from: e1.a$a, reason: collision with other inner class name */
    private static final class C0065a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f7714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l0.d f7715b;

        public C0065a(Class cls, l0.d dVar) {
            this.f7714a = cls;
            this.f7715b = dVar;
        }

        public boolean a(Class cls) {
            return this.f7714a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, l0.d dVar) {
        this.f7713a.add(new C0065a(cls, dVar));
    }

    public synchronized l0.d b(Class cls) {
        for (C0065a c0065a : this.f7713a) {
            if (c0065a.a(cls)) {
                return c0065a.f7715b;
            }
        }
        return null;
    }
}
