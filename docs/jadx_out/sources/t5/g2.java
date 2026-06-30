package t5;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class g2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a6.a f11325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile l5.a f11326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicInteger f11327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final ReentrantLock f11328e;

    final class a extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = 3813126992133394324L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l5.a f11330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final l5.b f11331c;

        a(i5.r rVar, l5.a aVar, l5.b bVar) {
            this.f11329a = rVar;
            this.f11330b = aVar;
            this.f11331c = bVar;
        }

        void a() {
            g2.this.f11328e.lock();
            try {
                if (g2.this.f11326c == this.f11330b) {
                    Object obj = g2.this.f11325b;
                    if (obj instanceof l5.b) {
                        ((l5.b) obj).dispose();
                    }
                    g2.this.f11326c.dispose();
                    g2.this.f11326c = new l5.a();
                    g2.this.f11327d.set(0);
                }
                g2.this.f11328e.unlock();
            } catch (Throwable th) {
                g2.this.f11328e.unlock();
                throw th;
            }
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this);
            this.f11331c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            a();
            this.f11329a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            a();
            this.f11329a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11329a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this, bVar);
        }
    }

    final class b implements n5.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i5.r f11333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f11334b;

        b(i5.r rVar, AtomicBoolean atomicBoolean) {
            this.f11333a = rVar;
            this.f11334b = atomicBoolean;
        }

        @Override // n5.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(l5.b bVar) {
            try {
                g2.this.f11326c.c(bVar);
                g2 g2Var = g2.this;
                g2Var.e(this.f11333a, g2Var.f11326c);
            } finally {
                g2.this.f11328e.unlock();
                this.f11334b.set(false);
            }
        }
    }

    final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l5.a f11336a;

        c(l5.a aVar) {
            this.f11336a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g2.this.f11328e.lock();
            try {
                if (g2.this.f11326c == this.f11336a && g2.this.f11327d.decrementAndGet() == 0) {
                    Object obj = g2.this.f11325b;
                    if (obj instanceof l5.b) {
                        ((l5.b) obj).dispose();
                    }
                    g2.this.f11326c.dispose();
                    g2.this.f11326c = new l5.a();
                }
                g2.this.f11328e.unlock();
            } catch (Throwable th) {
                g2.this.f11328e.unlock();
                throw th;
            }
        }
    }

    public g2(a6.a aVar) {
        super(aVar);
        this.f11326c = new l5.a();
        this.f11327d = new AtomicInteger();
        this.f11328e = new ReentrantLock();
        this.f11325b = aVar;
    }

    private l5.b d(l5.a aVar) {
        return l5.c.b(new c(aVar));
    }

    private n5.f f(i5.r rVar, AtomicBoolean atomicBoolean) {
        return new b(rVar, atomicBoolean);
    }

    void e(i5.r rVar, l5.a aVar) {
        a aVar2 = new a(rVar, aVar, d(aVar));
        rVar.onSubscribe(aVar2);
        this.f11325b.subscribe(aVar2);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f11328e.lock();
        if (this.f11327d.incrementAndGet() != 1) {
            try {
                e(rVar, this.f11326c);
            } finally {
                this.f11328e.unlock();
            }
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            try {
                this.f11325b.d(f(rVar, atomicBoolean));
            } finally {
                if (atomicBoolean.get()) {
                }
            }
        }
    }
}
