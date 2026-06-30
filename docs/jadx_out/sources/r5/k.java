package r5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AtomicReference implements i5.r, l5.b {
    private static final long serialVersionUID = -4403180040475402120L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final n5.p f10399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.f f10400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.a f10401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f10402d;

    public k(n5.p pVar, n5.f fVar, n5.a aVar) {
        this.f10399a = pVar;
        this.f10400b = fVar;
        this.f10401c = aVar;
    }

    @Override // l5.b
    public void dispose() {
        o5.d.a(this);
    }

    @Override // i5.r
    public void onComplete() {
        if (this.f10402d) {
            return;
        }
        this.f10402d = true;
        try {
            this.f10401c.run();
        } catch (Throwable th) {
            m5.b.b(th);
            c6.a.s(th);
        }
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (this.f10402d) {
            c6.a.s(th);
            return;
        }
        this.f10402d = true;
        try {
            this.f10400b.accept(th);
        } catch (Throwable th2) {
            m5.b.b(th2);
            c6.a.s(new m5.a(th, th2));
        }
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f10402d) {
            return;
        }
        try {
            if (this.f10399a.test(obj)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            m5.b.b(th);
            dispose();
            onError(th);
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        o5.d.f(this, bVar);
    }
}
