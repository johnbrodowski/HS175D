package r5;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {
    @Override // i5.r
    public void onError(Throwable th) {
        if (this.f10383a == null) {
            this.f10384b = th;
        }
        countDown();
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f10383a == null) {
            this.f10383a = obj;
            this.f10385c.dispose();
            countDown();
        }
    }
}
