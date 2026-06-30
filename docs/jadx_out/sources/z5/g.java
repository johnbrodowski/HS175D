package z5;

import i5.u;

/* JADX INFO: loaded from: classes.dex */
public enum g implements i5.g, i5.r, i5.i, u, i5.c, b7.c, l5.b {
    INSTANCE;

    public static i5.r c() {
        return INSTANCE;
    }

    @Override // b7.b
    public void b(b7.c cVar) {
        cVar.cancel();
    }

    @Override // b7.b
    public void onError(Throwable th) {
        c6.a.s(th);
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        bVar.dispose();
    }

    @Override // b7.c
    public void cancel() {
    }

    @Override // l5.b
    public void dispose() {
    }

    @Override // b7.b
    public void onComplete() {
    }

    @Override // i5.i, i5.u
    public void a(Object obj) {
    }

    @Override // b7.b
    public void onNext(Object obj) {
    }

    @Override // b7.c
    public void request(long j7) {
    }
}
