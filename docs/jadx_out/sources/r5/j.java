package r5;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i5.r, l5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.r f10395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.f f10396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.a f10397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    l5.b f10398d;

    public j(i5.r rVar, n5.f fVar, n5.a aVar) {
        this.f10395a = rVar;
        this.f10396b = fVar;
        this.f10397c = aVar;
    }

    @Override // l5.b
    public void dispose() {
        try {
            this.f10397c.run();
        } catch (Throwable th) {
            m5.b.b(th);
            c6.a.s(th);
        }
        this.f10398d.dispose();
    }

    @Override // i5.r
    public void onComplete() {
        if (this.f10398d != o5.d.DISPOSED) {
            this.f10395a.onComplete();
        }
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (this.f10398d != o5.d.DISPOSED) {
            this.f10395a.onError(th);
        } else {
            c6.a.s(th);
        }
    }

    @Override // i5.r
    public void onNext(Object obj) {
        this.f10395a.onNext(obj);
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        try {
            this.f10396b.accept(bVar);
            if (o5.d.h(this.f10398d, bVar)) {
                this.f10398d = bVar;
                this.f10395a.onSubscribe(this);
            }
        } catch (Throwable th) {
            m5.b.b(th);
            bVar.dispose();
            this.f10398d = o5.d.DISPOSED;
            o5.e.c(th, this.f10395a);
        }
    }
}
