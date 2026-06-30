package t5;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class w3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f12067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f12068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f12069d;

    static final class a extends AtomicInteger implements i5.r, l5.b, Runnable {
        private static final long serialVersionUID = -7481782523886138128L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f12071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f12072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f12073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f12074e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        e6.d f12075f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f12076g;

        a(i5.r rVar, long j7, int i7) {
            this.f12070a = rVar;
            this.f12071b = j7;
            this.f12072c = i7;
        }

        @Override // l5.b
        public void dispose() {
            this.f12076g = true;
        }

        @Override // i5.r
        public void onComplete() {
            e6.d dVar = this.f12075f;
            if (dVar != null) {
                this.f12075f = null;
                dVar.onComplete();
            }
            this.f12070a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            e6.d dVar = this.f12075f;
            if (dVar != null) {
                this.f12075f = null;
                dVar.onError(th);
            }
            this.f12070a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            e6.d dVarG = this.f12075f;
            if (dVarG == null && !this.f12076g) {
                dVarG = e6.d.g(this.f12072c, this);
                this.f12075f = dVarG;
                this.f12070a.onNext(dVarG);
            }
            if (dVarG != null) {
                dVarG.onNext(obj);
                long j7 = this.f12073d + 1;
                this.f12073d = j7;
                if (j7 >= this.f12071b) {
                    this.f12073d = 0L;
                    this.f12075f = null;
                    dVarG.onComplete();
                    if (this.f12076g) {
                        this.f12074e.dispose();
                    }
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12074e, bVar)) {
                this.f12074e = bVar;
                this.f12070a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12076g) {
                this.f12074e.dispose();
            }
        }
    }

    static final class b extends AtomicBoolean implements i5.r, l5.b, Runnable {
        private static final long serialVersionUID = 3366976432059579510L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f12078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f12079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f12080d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f12082f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f12083g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f12084h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        l5.b f12085i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicInteger f12086j = new AtomicInteger();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final ArrayDeque f12081e = new ArrayDeque();

        b(i5.r rVar, long j7, long j8, int i7) {
            this.f12077a = rVar;
            this.f12078b = j7;
            this.f12079c = j8;
            this.f12080d = i7;
        }

        @Override // l5.b
        public void dispose() {
            this.f12083g = true;
        }

        @Override // i5.r
        public void onComplete() {
            ArrayDeque arrayDeque = this.f12081e;
            while (!arrayDeque.isEmpty()) {
                ((e6.d) arrayDeque.poll()).onComplete();
            }
            this.f12077a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            ArrayDeque arrayDeque = this.f12081e;
            while (!arrayDeque.isEmpty()) {
                ((e6.d) arrayDeque.poll()).onError(th);
            }
            this.f12077a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            ArrayDeque arrayDeque = this.f12081e;
            long j7 = this.f12082f;
            long j8 = this.f12079c;
            if (j7 % j8 == 0 && !this.f12083g) {
                this.f12086j.getAndIncrement();
                e6.d dVarG = e6.d.g(this.f12080d, this);
                arrayDeque.offer(dVarG);
                this.f12077a.onNext(dVarG);
            }
            long j9 = this.f12084h + 1;
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((e6.d) it.next()).onNext(obj);
            }
            if (j9 >= this.f12078b) {
                ((e6.d) arrayDeque.poll()).onComplete();
                if (arrayDeque.isEmpty() && this.f12083g) {
                    this.f12085i.dispose();
                    return;
                }
                this.f12084h = j9 - j8;
            } else {
                this.f12084h = j9;
            }
            this.f12082f = j7 + 1;
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12085i, bVar)) {
                this.f12085i = bVar;
                this.f12077a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12086j.decrementAndGet() == 0 && this.f12083g) {
                this.f12085i.dispose();
            }
        }
    }

    public w3(i5.p pVar, long j7, long j8, int i7) {
        super(pVar);
        this.f12067b = j7;
        this.f12068c = j8;
        this.f12069d = i7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        if (this.f12067b == this.f12068c) {
            this.f10983a.subscribe(new a(rVar, this.f12067b, this.f12069d));
        } else {
            this.f10983a.subscribe(new b(rVar, this.f12067b, this.f12068c, this.f12069d));
        }
    }
}
