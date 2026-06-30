package b6;

import i5.r;
import java.util.concurrent.atomic.AtomicReference;
import z5.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements r, l5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference f374a = new AtomicReference();

    @Override // l5.b
    public final void dispose() {
        o5.d.a(this.f374a);
    }

    @Override // i5.r
    public final void onSubscribe(l5.b bVar) {
        if (h.c(this.f374a, bVar, getClass())) {
            a();
        }
    }

    protected void a() {
    }
}
