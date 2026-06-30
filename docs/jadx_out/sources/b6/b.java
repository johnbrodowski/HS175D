package b6;

import i5.r;
import z5.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l5.b f373a;

    @Override // i5.r
    public final void onSubscribe(l5.b bVar) {
        if (h.d(this.f373a, bVar, getClass())) {
            this.f373a = bVar;
            a();
        }
    }

    protected void a() {
    }
}
