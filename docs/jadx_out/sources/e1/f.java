package e1;

import java.util.ArrayList;
import java.util.List;
import l0.l;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f7725a = new ArrayList();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f7726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l f7727b;

        a(Class cls, l lVar) {
            this.f7726a = cls;
            this.f7727b = lVar;
        }

        boolean a(Class cls) {
            return this.f7726a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, l lVar) {
        this.f7725a.add(new a(cls, lVar));
    }

    public synchronized l b(Class cls) {
        int size = this.f7725a.size();
        for (int i7 = 0; i7 < size; i7++) {
            a aVar = (a) this.f7725a.get(i7);
            if (aVar.a(cls)) {
                return aVar.f7727b;
            }
        }
        return null;
    }
}
