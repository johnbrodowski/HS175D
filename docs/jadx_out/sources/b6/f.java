package b6;

import i5.i;
import i5.r;
import i5.u;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class f extends b6.a implements r, l5.b, i, u, i5.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r f384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicReference f385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private q5.b f386k;

    public f() {
        this(a.INSTANCE);
    }

    @Override // i5.i, i5.u
    public void a(Object obj) {
        onNext(obj);
        onComplete();
    }

    @Override // l5.b
    public final void dispose() {
        o5.d.a(this.f385j);
    }

    @Override // i5.r
    public void onComplete() {
        if (!this.f370f) {
            this.f370f = true;
            if (this.f385j.get() == null) {
                this.f367c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f369e = Thread.currentThread();
            this.f368d++;
            this.f384i.onComplete();
        } finally {
            this.f365a.countDown();
        }
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (!this.f370f) {
            this.f370f = true;
            if (this.f385j.get() == null) {
                this.f367c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f369e = Thread.currentThread();
            if (th == null) {
                this.f367c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.f367c.add(th);
            }
            this.f384i.onError(th);
            this.f365a.countDown();
        } catch (Throwable th2) {
            this.f365a.countDown();
            throw th2;
        }
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (!this.f370f) {
            this.f370f = true;
            if (this.f385j.get() == null) {
                this.f367c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f369e = Thread.currentThread();
        if (this.f372h != 2) {
            this.f366b.add(obj);
            if (obj == null) {
                this.f367c.add(new NullPointerException("onNext received a null value"));
            }
            this.f384i.onNext(obj);
            return;
        }
        while (true) {
            try {
                Object objPoll = this.f386k.poll();
                if (objPoll == null) {
                    return;
                } else {
                    this.f366b.add(objPoll);
                }
            } catch (Throwable th) {
                this.f367c.add(th);
                return;
            }
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        this.f369e = Thread.currentThread();
        if (bVar == null) {
            this.f367c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!o5.c.a(this.f385j, null, bVar)) {
            bVar.dispose();
            if (this.f385j.get() != o5.d.DISPOSED) {
                this.f367c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + bVar));
                return;
            }
            return;
        }
        int i7 = this.f371g;
        if (i7 != 0 && (bVar instanceof q5.b)) {
            q5.b bVar2 = (q5.b) bVar;
            this.f386k = bVar2;
            int iA = bVar2.a(i7);
            this.f372h = iA;
            if (iA == 1) {
                this.f370f = true;
                this.f369e = Thread.currentThread();
                while (true) {
                    try {
                        Object objPoll = this.f386k.poll();
                        if (objPoll == null) {
                            this.f368d++;
                            this.f385j.lazySet(o5.d.DISPOSED);
                            return;
                        }
                        this.f366b.add(objPoll);
                    } catch (Throwable th) {
                        this.f367c.add(th);
                        return;
                    }
                }
            }
        }
        this.f384i.onSubscribe(bVar);
    }

    public f(r rVar) {
        this.f385j = new AtomicReference();
        this.f384i = rVar;
    }

    enum a implements r {
        INSTANCE;

        @Override // i5.r
        public void onComplete() {
        }

        @Override // i5.r
        public void onError(Throwable th) {
        }

        @Override // i5.r
        public void onNext(Object obj) {
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
        }
    }
}
