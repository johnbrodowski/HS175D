package e1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7716a = new ArrayList();

    public synchronized void a(l0.f fVar) {
        this.f7716a.add(fVar);
    }

    public synchronized List b() {
        return this.f7716a;
    }
}
