package t0;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface m {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l0.h f10696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f10697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m0.b f10698c;

        public a(l0.h hVar, m0.b bVar) {
            this(hVar, Collections.emptyList(), bVar);
        }

        public a(l0.h hVar, List list, m0.b bVar) {
            this.f10696a = (l0.h) j1.h.d(hVar);
            this.f10697b = (List) j1.h.d(list);
            this.f10698c = (m0.b) j1.h.d(bVar);
        }
    }

    a a(Object obj, int i7, int i8, l0.j jVar);

    boolean b(Object obj);
}
