package r5;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class m extends CountDownLatch implements i5.r, Future, l5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f10405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f10406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference f10407c;

    public m() {
        super(1);
        this.f10407c = new AtomicReference();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z7) {
        l5.b bVar;
        o5.d dVar;
        do {
            bVar = (l5.b) this.f10407c.get();
            if (bVar == this || bVar == (dVar = o5.d.DISPOSED)) {
                return false;
            }
        } while (!o5.c.a(this.f10407c, bVar, dVar));
        if (bVar != null) {
            bVar.dispose();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            z5.e.b();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.f10406b;
        if (th == null) {
            return this.f10405a;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return o5.d.b((l5.b) this.f10407c.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // i5.r
    public void onComplete() {
        l5.b bVar;
        if (this.f10405a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            bVar = (l5.b) this.f10407c.get();
            if (bVar == this || bVar == o5.d.DISPOSED) {
                return;
            }
        } while (!o5.c.a(this.f10407c, bVar, this));
        countDown();
    }

    @Override // i5.r
    public void onError(Throwable th) {
        l5.b bVar;
        if (this.f10406b != null) {
            c6.a.s(th);
            return;
        }
        this.f10406b = th;
        do {
            bVar = (l5.b) this.f10407c.get();
            if (bVar == this || bVar == o5.d.DISPOSED) {
                c6.a.s(th);
                return;
            }
        } while (!o5.c.a(this.f10407c, bVar, this));
        countDown();
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f10405a == null) {
            this.f10405a = obj;
        } else {
            ((l5.b) this.f10407c.get()).dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        o5.d.f(this.f10407c, bVar);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j7, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (getCount() != 0) {
            z5.e.b();
            if (!await(j7, timeUnit)) {
                throw new TimeoutException();
            }
        }
        if (!isCancelled()) {
            Throwable th = this.f10406b;
            if (th == null) {
                return this.f10405a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // l5.b
    public void dispose() {
    }
}
