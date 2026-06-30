package x;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class b implements f, Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n.a f12760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0.i f12761b = new a0.i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0.i f12762c = new a0.i();

    @Override // x.f
    public void a(n.a aVar, f0.a aVar2) {
        this.f12760a = aVar;
        aVar2.sort(this);
    }

    public int b(p.h hVar, p.h hVar2) {
        throw null;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        h.c.a(obj);
        h.c.a(obj2);
        return b(null, null);
    }
}
