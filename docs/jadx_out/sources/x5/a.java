package x5;

import b7.b;
import b7.c;
import i5.g;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import z5.k;

/* JADX INFO: loaded from: classes.dex */
public class a extends AtomicInteger implements g, c {
    private static final long serialVersionUID = -4945028590049415624L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f13007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final z5.c f13008b = new z5.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicLong f13009c = new AtomicLong();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference f13010d = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicBoolean f13011e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f13012f;

    public a(b bVar) {
        this.f13007a = bVar;
    }

    @Override // b7.b
    public void b(c cVar) {
        if (this.f13011e.compareAndSet(false, true)) {
            this.f13007a.b(this);
            y5.b.c(this.f13010d, this.f13009c, cVar);
        } else {
            cVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // b7.c
    public void cancel() {
        if (this.f13012f) {
            return;
        }
        y5.b.a(this.f13010d);
    }

    @Override // b7.b
    public void onComplete() {
        this.f13012f = true;
        k.a(this.f13007a, this, this.f13008b);
    }

    @Override // b7.b
    public void onError(Throwable th) {
        this.f13012f = true;
        k.c(this.f13007a, th, this, this.f13008b);
    }

    @Override // b7.b
    public void onNext(Object obj) {
        k.e(this.f13007a, obj, this, this.f13008b);
    }

    @Override // b7.c
    public void request(long j7) {
        if (j7 > 0) {
            y5.b.b(this.f13010d, this.f13009c, j7);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j7));
    }
}
