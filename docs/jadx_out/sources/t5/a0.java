package t5;

import i5.s;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f10984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f10985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i5.s f10986d;

    static final class a extends AtomicReference implements Runnable, l5.b {
        private static final long serialVersionUID = 6812032969491025141L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f10987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f10988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final b f10989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f10990d = new AtomicBoolean();

        a(Object obj, long j7, b bVar) {
            this.f10987a = obj;
            this.f10988b = j7;
            this.f10989c = bVar;
        }

        public void a(l5.b bVar) {
            o5.d.c(this, bVar);
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10990d.compareAndSet(false, true)) {
                this.f10989c.a(this.f10988b, this.f10987a, this);
            }
        }
    }

    static final class b implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f10991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f10992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f10993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final s.c f10994d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f10995e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference f10996f = new AtomicReference();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile long f10997g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f10998h;

        b(i5.r rVar, long j7, TimeUnit timeUnit, s.c cVar) {
            this.f10991a = rVar;
            this.f10992b = j7;
            this.f10993c = timeUnit;
            this.f10994d = cVar;
        }

        void a(long j7, Object obj, a aVar) {
            if (j7 == this.f10997g) {
                this.f10991a.onNext(obj);
                aVar.dispose();
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f10995e.dispose();
            this.f10994d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f10998h) {
                return;
            }
            this.f10998h = true;
            l5.b bVar = (l5.b) this.f10996f.get();
            if (bVar != o5.d.DISPOSED) {
                a aVar = (a) bVar;
                if (aVar != null) {
                    aVar.run();
                }
                this.f10991a.onComplete();
                this.f10994d.dispose();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f10998h) {
                c6.a.s(th);
                return;
            }
            this.f10998h = true;
            this.f10991a.onError(th);
            this.f10994d.dispose();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f10998h) {
                return;
            }
            long j7 = this.f10997g + 1;
            this.f10997g = j7;
            l5.b bVar = (l5.b) this.f10996f.get();
            if (bVar != null) {
                bVar.dispose();
            }
            a aVar = new a(obj, j7, this);
            if (o5.c.a(this.f10996f, bVar, aVar)) {
                aVar.a(this.f10994d.c(aVar, this.f10992b, this.f10993c));
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f10995e, bVar)) {
                this.f10995e = bVar;
                this.f10991a.onSubscribe(this);
            }
        }
    }

    public a0(i5.p pVar, long j7, TimeUnit timeUnit, i5.s sVar) {
        super(pVar);
        this.f10984b = j7;
        this.f10985c = timeUnit;
        this.f10986d = sVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new b(new b6.e(rVar), this.f10984b, this.f10985c, this.f10986d.a()));
    }
}
