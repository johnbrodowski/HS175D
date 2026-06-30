package z6;

import java.util.EventListener;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a7.a f13308a = new a7.a();

    @Override // z6.d
    public void a(long j7, int i7, long j8) {
        Iterator it = this.f13308a.iterator();
        while (it.hasNext()) {
            ((d) ((EventListener) it.next())).a(j7, i7, j8);
        }
    }

    public void b(d dVar) {
        this.f13308a.a(dVar);
    }
}
