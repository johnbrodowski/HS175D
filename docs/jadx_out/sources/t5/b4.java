package t5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class b4 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.c f11097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final i5.p f11098c;

    static final class b extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = -312246233408980075L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.c f11102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference f11103c = new AtomicReference();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference f11104d = new AtomicReference();

        b(i5.r rVar, n5.c cVar) {
            this.f11101a = rVar;
            this.f11102b = cVar;
        }

        public void a(Throwable th) {
            o5.d.a(this.f11103c);
            this.f11101a.onError(th);
        }

        public boolean b(l5.b bVar) {
            return o5.d.f(this.f11104d, bVar);
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this.f11103c);
            o5.d.a(this.f11104d);
        }

        @Override // i5.r
        public void onComplete() {
            o5.d.a(this.f11104d);
            this.f11101a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            o5.d.a(this.f11104d);
            this.f11101a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            Object obj2 = get();
            if (obj2 != null) {
                try {
                    this.f11101a.onNext(p5.b.e(this.f11102b.apply(obj, obj2), "The combiner returned a null value"));
                } catch (Throwable th) {
                    m5.b.b(th);
                    dispose();
                    this.f11101a.onError(th);
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this.f11103c, bVar);
        }
    }

    public b4(i5.p pVar, n5.c cVar, i5.p pVar2) {
        super(pVar);
        this.f11097b = cVar;
        this.f11098c = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        b6.e eVar = new b6.e(rVar);
        b bVar = new b(eVar, this.f11097b);
        eVar.onSubscribe(bVar);
        this.f11098c.subscribe(new a(bVar));
        this.f10983a.subscribe(bVar);
    }

    final class a implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f11099a;

        a(b bVar) {
            this.f11099a = bVar;
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11099a.a(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11099a.lazySet(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11099a.b(bVar);
        }

        @Override // i5.r
        public void onComplete() {
        }
    }
}
