package z1;

import java.util.Iterator;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ a f13254a;

    g(a aVar) {
        this.f13254a = aVar;
    }

    @Override // z1.e
    public final void a(c cVar) {
        this.f13254a.f13247a = cVar;
        Iterator it = this.f13254a.f13249c.iterator();
        while (it.hasNext()) {
            ((a.InterfaceC0169a) it.next()).a(this.f13254a.f13247a);
        }
        this.f13254a.f13249c.clear();
        a.i(this.f13254a, null);
    }
}
