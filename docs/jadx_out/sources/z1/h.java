package z1;

import android.os.Bundle;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
final class h implements a.InterfaceC0169a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Bundle f13255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ a f13256b;

    h(a aVar, Bundle bundle) {
        this.f13256b = aVar;
        this.f13255a = bundle;
    }

    @Override // z1.a.InterfaceC0169a
    public final void a(c cVar) {
        this.f13256b.f13247a.d(this.f13255a);
    }

    @Override // z1.a.InterfaceC0169a
    public final int getState() {
        return 1;
    }
}
