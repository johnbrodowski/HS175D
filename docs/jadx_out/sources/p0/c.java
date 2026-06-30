package p0;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f9996a = j1.i.d(20);

    c() {
    }

    protected abstract k a();

    protected k b() {
        k kVar = (k) this.f9996a.poll();
        return kVar == null ? a() : kVar;
    }

    public void c(k kVar) {
        if (this.f9996a.size() < 20) {
            this.f9996a.offer(kVar);
        }
    }
}
