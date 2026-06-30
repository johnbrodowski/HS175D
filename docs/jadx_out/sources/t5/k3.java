package t5;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class k3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11500b;

    final class a implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o5.a f11501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b6.e f11502b;

        a(o5.a aVar, b6.e eVar) {
            this.f11501a = aVar;
            this.f11502b = eVar;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11501a.dispose();
            this.f11502b.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11501a.dispose();
            this.f11502b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11501a.dispose();
            this.f11502b.onComplete();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11501a.a(1, bVar);
        }
    }

    static final class b extends AtomicBoolean implements i5.r {
        private static final long serialVersionUID = 3451719290311127173L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o5.a f11505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11506c;

        b(i5.r rVar, o5.a aVar) {
            this.f11504a = rVar;
            this.f11505b = aVar;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11505b.dispose();
            this.f11504a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11505b.dispose();
            this.f11504a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11504a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11506c, bVar)) {
                this.f11506c = bVar;
                this.f11505b.a(0, bVar);
            }
        }
    }

    public k3(i5.p pVar, i5.p pVar2) {
        super(pVar);
        this.f11500b = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        b6.e eVar = new b6.e(rVar);
        o5.a aVar = new o5.a(2);
        b bVar = new b(eVar, aVar);
        rVar.onSubscribe(aVar);
        this.f11500b.subscribe(new a(aVar, eVar));
        this.f10983a.subscribe(bVar);
    }
}
