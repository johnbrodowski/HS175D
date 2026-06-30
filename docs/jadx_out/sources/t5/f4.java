package t5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f4 extends AtomicReference implements i5.r, l5.b {
    private static final long serialVersionUID = -8612022020200669122L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.r f11287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference f11288b = new AtomicReference();

    public f4(i5.r rVar) {
        this.f11287a = rVar;
    }

    public void a(l5.b bVar) {
        o5.d.e(this, bVar);
    }

    @Override // l5.b
    public void dispose() {
        o5.d.a(this.f11288b);
        o5.d.a(this);
    }

    @Override // i5.r
    public void onComplete() {
        dispose();
        this.f11287a.onComplete();
    }

    @Override // i5.r
    public void onError(Throwable th) {
        dispose();
        this.f11287a.onError(th);
    }

    @Override // i5.r
    public void onNext(Object obj) {
        this.f11287a.onNext(obj);
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        if (o5.d.f(this.f11288b, bVar)) {
            this.f11287a.onSubscribe(this);
        }
    }
}
