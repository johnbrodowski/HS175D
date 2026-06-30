package t5;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class h3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f11365b;

    static final class a extends ArrayDeque implements i5.r, l5.b {
        private static final long serialVersionUID = 7240042530241604978L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f11369d;

        a(i5.r rVar, int i7) {
            this.f11366a = rVar;
            this.f11367b = i7;
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11369d) {
                return;
            }
            this.f11369d = true;
            this.f11368c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            i5.r rVar = this.f11366a;
            while (!this.f11369d) {
                Object objPoll = poll();
                if (objPoll == null) {
                    if (this.f11369d) {
                        return;
                    }
                    rVar.onComplete();
                    return;
                }
                rVar.onNext(objPoll);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11366a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11367b == size()) {
                poll();
            }
            offer(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11368c, bVar)) {
                this.f11368c = bVar;
                this.f11366a.onSubscribe(this);
            }
        }
    }

    public h3(i5.p pVar, int i7) {
        super(pVar);
        this.f11365b = i7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11365b));
    }
}
