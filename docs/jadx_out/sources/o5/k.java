package o5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AtomicReference implements l5.b {
    private static final long serialVersionUID = -754898800686245608L;

    public k() {
    }

    public boolean a() {
        return d.b((l5.b) get());
    }

    public boolean b(l5.b bVar) {
        return d.c(this, bVar);
    }

    public boolean c(l5.b bVar) {
        return d.e(this, bVar);
    }

    @Override // l5.b
    public void dispose() {
        d.a(this);
    }

    public k(l5.b bVar) {
        lazySet(bVar);
    }
}
