package r5;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AtomicReference implements i5.r, l5.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f10391b = new Object();
    private static final long serialVersionUID = -4875965440900746268L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Queue f10392a;

    public h(Queue queue) {
        this.f10392a = queue;
    }

    public boolean a() {
        return get() == o5.d.DISPOSED;
    }

    @Override // l5.b
    public void dispose() {
        if (o5.d.a(this)) {
            this.f10392a.offer(f10391b);
        }
    }

    @Override // i5.r
    public void onComplete() {
        this.f10392a.offer(z5.n.c());
    }

    @Override // i5.r
    public void onError(Throwable th) {
        this.f10392a.offer(z5.n.e(th));
    }

    @Override // i5.r
    public void onNext(Object obj) {
        this.f10392a.offer(z5.n.l(obj));
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        o5.d.f(this, bVar);
    }
}
