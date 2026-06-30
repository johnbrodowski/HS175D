package t5;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class z2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f12178b;

    static final class a extends ArrayDeque implements i5.r, l5.b {
        private static final long serialVersionUID = -3807491841935125653L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f12180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f12181c;

        a(i5.r rVar, int i7) {
            super(i7);
            this.f12179a = rVar;
            this.f12180b = i7;
        }

        @Override // l5.b
        public void dispose() {
            this.f12181c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f12179a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f12179a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12180b == size()) {
                this.f12179a.onNext(poll());
            }
            offer(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12181c, bVar)) {
                this.f12181c = bVar;
                this.f12179a.onSubscribe(this);
            }
        }
    }

    public z2(i5.p pVar, int i7) {
        super(pVar);
        this.f12178b = i7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f12178b));
    }
}
