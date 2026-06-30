package r5;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {
    @Override // i5.r
    public void onError(Throwable th) {
        this.f10383a = null;
        this.f10384b = th;
        countDown();
    }

    @Override // i5.r
    public void onNext(Object obj) {
        this.f10383a = obj;
    }
}
