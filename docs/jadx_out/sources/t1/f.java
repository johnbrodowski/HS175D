package t1;

import t1.a;

/* JADX INFO: loaded from: classes.dex */
final class f implements a.InterfaceC0138a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ b f10759a;

    f(b bVar) {
        this.f10759a = bVar;
    }

    @Override // t1.a.InterfaceC0138a
    public final void a(boolean z7) {
        this.f10759a.f10753l.sendMessage(this.f10759a.f10753l.obtainMessage(1, Boolean.valueOf(z7)));
    }
}
