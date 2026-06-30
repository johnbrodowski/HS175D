package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected f0.a f12759a = new f0.a();

    @Override // x.g
    public void dispose() {
        Iterator it = this.f12759a.iterator();
        while (it.hasNext()) {
            ((p.i) it.next()).dispose();
        }
        this.f12759a.clear();
    }
}
