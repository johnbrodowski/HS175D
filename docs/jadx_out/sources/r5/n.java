package r5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AtomicReference implements i5.r, l5.b {
    private static final long serialVersionUID = -5417183359794346637L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final o f10408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f10409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    q5.f f10410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f10411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f10412e;

    public n(o oVar, int i7) {
        this.f10408a = oVar;
        this.f10409b = i7;
    }

    public boolean a() {
        return this.f10411d;
    }

    public q5.f b() {
        return this.f10410c;
    }

    public void c() {
        this.f10411d = true;
    }

    @Override // l5.b
    public void dispose() {
        o5.d.a(this);
    }

    @Override // i5.r
    public void onComplete() {
        this.f10408a.b(this);
    }

    @Override // i5.r
    public void onError(Throwable th) {
        this.f10408a.d(this, th);
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f10412e == 0) {
            this.f10408a.a(this, obj);
        } else {
            this.f10408a.c();
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        if (o5.d.f(this, bVar)) {
            if (bVar instanceof q5.b) {
                q5.b bVar2 = (q5.b) bVar;
                int iA = bVar2.a(3);
                if (iA == 1) {
                    this.f10412e = iA;
                    this.f10410c = bVar2;
                    this.f10411d = true;
                    this.f10408a.b(this);
                    return;
                }
                if (iA == 2) {
                    this.f10412e = iA;
                    this.f10410c = bVar2;
                    return;
                }
            }
            this.f10410c = z5.r.b(-this.f10409b);
        }
    }
}
