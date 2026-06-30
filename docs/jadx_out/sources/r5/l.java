package r5;

/* JADX INFO: loaded from: classes.dex */
public final class l implements i5.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final o5.j f10403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l5.b f10404b;

    public l(o5.j jVar) {
        this.f10403a = jVar;
    }

    @Override // i5.r
    public void onComplete() {
        this.f10403a.c(this.f10404b);
    }

    @Override // i5.r
    public void onError(Throwable th) {
        this.f10403a.d(th, this.f10404b);
    }

    @Override // i5.r
    public void onNext(Object obj) {
        this.f10403a.e(obj, this.f10404b);
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        if (o5.d.h(this.f10404b, bVar)) {
            this.f10404b = bVar;
            this.f10403a.f(bVar);
        }
    }
}
