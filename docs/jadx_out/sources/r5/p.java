package r5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AtomicReference implements i5.r, l5.b {
    private static final long serialVersionUID = -7251123623727029452L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final n5.f f10413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.f f10414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.a f10415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final n5.f f10416d;

    public p(n5.f fVar, n5.f fVar2, n5.a aVar, n5.f fVar3) {
        this.f10413a = fVar;
        this.f10414b = fVar2;
        this.f10415c = aVar;
        this.f10416d = fVar3;
    }

    public boolean a() {
        return get() == o5.d.DISPOSED;
    }

    @Override // l5.b
    public void dispose() {
        o5.d.a(this);
    }

    @Override // i5.r
    public void onComplete() {
        if (a()) {
            return;
        }
        lazySet(o5.d.DISPOSED);
        try {
            this.f10415c.run();
        } catch (Throwable th) {
            m5.b.b(th);
            c6.a.s(th);
        }
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (a()) {
            return;
        }
        lazySet(o5.d.DISPOSED);
        try {
            this.f10414b.accept(th);
        } catch (Throwable th2) {
            m5.b.b(th2);
            c6.a.s(new m5.a(th, th2));
        }
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (a()) {
            return;
        }
        try {
            this.f10413a.accept(obj);
        } catch (Throwable th) {
            m5.b.b(th);
            ((l5.b) get()).dispose();
            onError(th);
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        if (o5.d.f(this, bVar)) {
            try {
                this.f10416d.accept(this);
            } catch (Throwable th) {
                m5.b.b(th);
                bVar.dispose();
                onError(th);
            }
        }
    }
}
